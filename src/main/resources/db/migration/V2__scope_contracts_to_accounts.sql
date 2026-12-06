ALTER TABLE rental_contracts
    ADD COLUMN owner_account_id UUID,
    ADD COLUMN tenant_account_id UUID,
    ADD COLUMN monthly_rent NUMERIC(15, 0),
    ADD COLUMN electricity_unit_price NUMERIC(15, 0),
    ADD COLUMN water_unit_price NUMERIC(15, 0);

-- Existing records are kept and remain outside the authenticated API until assigned.
ALTER TABLE rental_contracts ADD CONSTRAINT contracts_accounts_and_rates_required CHECK (
    owner_account_id IS NOT NULL AND tenant_account_id IS NOT NULL
    AND owner_account_id <> tenant_account_id
    AND monthly_rent IS NOT NULL AND monthly_rent >= 0
    AND electricity_unit_price IS NOT NULL AND electricity_unit_price >= 0
    AND water_unit_price IS NOT NULL AND water_unit_price >= 0
) NOT VALID;

CREATE INDEX rental_contracts_owner_idx ON rental_contracts (owner_account_id, starts_on DESC, id);
CREATE INDEX rental_contracts_tenant_idx ON rental_contracts (tenant_account_id, starts_on DESC, id);
