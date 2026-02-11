INSERT INTO roles(name, description)
VALUES
    ('ROLE_SUPER_ADMIN','Full access'),
    ('ROLE_ADMIN','Admin access'),
    ('ROLE_EDITOR','Editor')
    ON CONFLICT (name) DO NOTHING;

INSERT INTO permissions(code, module, description)
VALUES
    ('MOSQUE_READ','MOSQUES','Read mosques'),
    ('MOSQUE_CREATE','MOSQUES','Create mosques'),
    ('MOSQUE_UPDATE','MOSQUES','Update mosques'),
    ('MOSQUE_DELETE','MOSQUES','Delete mosques'),
    ('USER_MANAGE','USERS','Manage admin users and roles')
    ON CONFLICT (code) DO NOTHING;

-- super-admin gets all permissions
INSERT INTO role_permissions(role_id, permission_id)
SELECT r.id, p.id
FROM roles r CROSS JOIN permissions p
WHERE r.name='ROLE_SUPER_ADMIN'
    ON CONFLICT DO NOTHING;
