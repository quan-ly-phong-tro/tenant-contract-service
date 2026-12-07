CREATE TABLE tenant_profiles (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    owner_account_id UUID NOT NULL,
    tenant_account_id UUID NOT NULL,
    full_name VARCHAR(120) NOT NULL,
    phone VARCHAR(16),
    cccd VARCHAR(12),
    temporary_residence_address VARCHAR(255),
    temporary_residence_starts_on DATE,
    temporary_residence_ends_on DATE,
    CONSTRAINT tenant_profiles_owner_tenant_key UNIQUE (owner_account_id, tenant_account_id),
    CONSTRAINT tenant_profiles_distinct_accounts CHECK (owner_account_id <> tenant_account_id),
    CONSTRAINT tenant_profiles_phone_format CHECK (phone ~ '^[+]?[0-9]{9,15}$'),
    CONSTRAINT tenant_profiles_cccd_format CHECK (cccd ~ '^[0-9]{12}$'),
    CONSTRAINT tenant_profiles_temporary_residence_dates CHECK (
        (temporary_residence_address IS NULL AND temporary_residence_starts_on IS NULL
            AND temporary_residence_ends_on IS NULL)
        OR (temporary_residence_address IS NOT NULL AND temporary_residence_starts_on IS NOT NULL
            AND (temporary_residence_ends_on IS NULL OR temporary_residence_ends_on >= temporary_residence_starts_on))
    )
);

LOCK TABLE rental_contracts IN SHARE ROW EXCLUSIVE MODE;

INSERT INTO tenant_profiles (owner_account_id, tenant_account_id, full_name)
SELECT DISTINCT ON (owner_account_id, tenant_account_id) owner_account_id, tenant_account_id, tenant_name
FROM rental_contracts
WHERE owner_account_id IS NOT NULL AND tenant_account_id IS NOT NULL
ORDER BY owner_account_id, tenant_account_id, starts_on DESC, id;

ALTER TABLE rental_contracts
    ADD CONSTRAINT rental_contracts_tenant_profile_fk
    FOREIGN KEY (owner_account_id, tenant_account_id)
    REFERENCES tenant_profiles (owner_account_id, tenant_account_id);

CREATE INDEX rental_contracts_tenant_profile_idx ON rental_contracts (owner_account_id, tenant_account_id);
