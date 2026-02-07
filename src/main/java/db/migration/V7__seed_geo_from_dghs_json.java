package db.migration;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.flywaydb.core.api.migration.BaseJavaMigration;
import org.flywaydb.core.api.migration.Context;

import java.io.InputStream;
import java.sql.*;
import java.util.*;

public class V7__seed_geo_from_dghs_json extends BaseJavaMigration {

    private static final String INSERT_SQL = """
        INSERT INTO geo_locations (code, type, name_en, name_bn, parent_id, path, is_active)
        VALUES (?, ?, ?, ?, ?, ?, TRUE)
        ON CONFLICT (code) DO NOTHING
        """;

    @Override
    public void migrate(Context context) throws Exception {
        Connection conn = context.getConnection();

        ObjectMapper mapper = new ObjectMapper();
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("seed/bd-geocodes.json")) {
            if (in == null) throw new IllegalStateException("seed/bd-geocodes.json not found in classpath");

            JsonNode root = mapper.readTree(in);
            JsonNode concepts = root.get("concept");
            if (concepts == null || !concepts.isArray())
                throw new IllegalStateException("Invalid DGHS geocode JSON: concept[] not found");

            if (concepts.size() == 0)
                throw new IllegalStateException("DGHS JSON concept[] is empty");

            record Item(String code, String display) {}
            List<Item> items = new ArrayList<>();
            for (JsonNode c : concepts) {
                items.add(new Item(c.get("code").asText(), c.get("display").asText()));
            }

            // Sort by code length so parents are inserted first (2 -> 4 -> 6 -> 8)
            items.sort(Comparator.comparingInt(i -> i.code().length()));

            Map<String, Long> idCache = new HashMap<>();
            Map<String, String> pathCache = new HashMap<>();

            int totalInserted = 0;

            try (PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {

                for (Item it : items) {
                    String type = inferType(it.code());
                    String parentCode = inferParentCode(it.code(), type);

                    Long parentId = null;
                    String parentPath = null;

                    if (parentCode != null) {
                        parentId = idCache.get(parentCode);
                        parentPath = pathCache.get(parentCode);

                        if (parentId == null) {
                            parentId = findId(conn, parentCode);
                            if (parentId != null) idCache.put(parentCode, parentId);
                        }
                        if (parentPath == null) {
                            parentPath = findPath(conn, parentCode);
                            if (parentPath != null) pathCache.put(parentCode, parentPath);
                        }

                        // If parent still missing, skip this child (it will appear later in sorted order usually)
                        if (parentId == null) continue;
                    }

                    String path = (parentPath == null ? "" : parentPath) + "/" + it.code();
                    if (path.isEmpty()) path = "/" + it.code();

                    ps.setString(1, it.code());
                    ps.setString(2, type);
                    ps.setString(3, it.display());
                    ps.setString(4, null);
                    if (parentId == null) ps.setNull(5, Types.BIGINT); else ps.setLong(5, parentId);
                    ps.setString(6, path);

                    int inserted = ps.executeUpdate();
                    totalInserted += inserted;

                    if (inserted > 0) {
                        Long newId = findId(conn, it.code());
                        if (newId != null) idCache.put(it.code(), newId);
                        pathCache.put(it.code(), path);
                    }
                }
            }

            try (Statement st = conn.createStatement()) {
                st.execute("UPDATE geo_locations SET updated_at = now()");
            }

            System.out.println("[Flyway] Seeded geo_locations rows inserted: " + totalInserted);
        }
    }

    private static String inferType(String code) {
        if (code.length() == 2) return "DIVISION";
        if (code.length() == 4) return "DISTRICT";
        if (code.length() == 6) return "CITY_CORPORATION";
        if (code.length() == 8) return "UPAZILA_OR_THANA";
        return "UNKNOWN";
    }

    private static String inferParentCode(String code, String type) {
        return switch (type) {
            case "DISTRICT" -> code.substring(0, 2);
            case "CITY_CORPORATION", "UPAZILA_OR_THANA" -> code.substring(0, 4);
            default -> null;
        };
    }

    private static Long findId(Connection c, String code) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement("SELECT id FROM geo_locations WHERE code = ?")) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : null;
            }
        }
    }

    private static String findPath(Connection c, String code) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement("SELECT path FROM geo_locations WHERE code = ?")) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString(1) : null;
            }
        }
    }
}
