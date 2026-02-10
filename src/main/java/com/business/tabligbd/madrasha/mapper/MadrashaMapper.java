package com.business.tabligbd.madrasha.mapper;

import com.business.tabligbd.madrasha.domain.dto.MadrashaContactPersonDto;
import com.business.tabligbd.madrasha.domain.dto.request.MadrashaCreateRequest;
import com.business.tabligbd.madrasha.domain.dto.request.MadrashaUpdateRequest;
import com.business.tabligbd.madrasha.domain.dto.response.MadrashaResponse;
import com.business.tabligbd.madrasha.domain.entity.Madrasha;
import com.business.tabligbd.madrasha.domain.entity.MadrashaContactPerson;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public final class MadrashaMapper {
    private MadrashaMapper() {}

    public static Madrasha toEntity(MadrashaCreateRequest req) {
        Madrasha m = new Madrasha();
        m.setName(req.name());
        m.setLocation(req.location());
        m.setAddress(req.address());
        m.setTabligMemberCount(req.tabligMemberCount());
        m.setDistrictId(req.districtId());

        if (req.contactPersons() != null) {
            req.contactPersons().forEach(cpDto -> {
                MadrashaContactPerson cp = new MadrashaContactPerson();
                cp.setName(cpDto.name());
                cp.setPhone(cpDto.phone());
                cp.setEmail(cpDto.email());
                cp.setDesignation(cpDto.designation());
                m.addContactPerson(cp);
            });
        }

        return m;
    }

    public static void updateEntity(Madrasha m, MadrashaUpdateRequest req) {
        m.setName(req.name());
        m.setLocation(req.location());
        m.setAddress(req.address());
        m.setTabligMemberCount(req.tabligMemberCount());
        m.setDistrictId(req.districtId());

        // Clear existing contact persons and add new ones
        m.clearContactPersons();
        if (req.contactPersons() != null) {
            req.contactPersons().forEach(cpDto -> {
                MadrashaContactPerson cp = new MadrashaContactPerson();
                cp.setName(cpDto.name());
                cp.setPhone(cpDto.phone());
                cp.setEmail(cpDto.email());
                cp.setDesignation(cpDto.designation());
                m.addContactPerson(cp);
            });
        }
    }

    public static MadrashaResponse toResponse(Madrasha m) {
        List<MadrashaContactPersonDto> contactPersons = m.getContactPersons() != null
                ? m.getContactPersons().stream()
                    .map(cp -> new MadrashaContactPersonDto(
                            cp.getName(),
                            cp.getPhone(),
                            cp.getEmail(),
                            cp.getDesignation()
                    ))
                    .collect(Collectors.toList())
                : Collections.emptyList();

        return new MadrashaResponse(
                m.getId(),
                m.getName(),
                m.getLocation(),
                m.getAddress(),
                m.getTabligMemberCount(),
                m.getDistrictId(),
                contactPersons,
                m.getCreatedAt(),
                m.getUpdatedAt()
        );
    }
}
