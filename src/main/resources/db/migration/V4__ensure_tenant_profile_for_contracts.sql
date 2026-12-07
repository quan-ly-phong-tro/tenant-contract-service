CREATE FUNCTION ensure_rental_contract_tenant_profile()
RETURNS TRIGGER
LANGUAGE plpgsql
SET search_path FROM CURRENT
AS $$
BEGIN
    INSERT INTO tenant_profiles (owner_account_id, tenant_account_id, full_name)
    VALUES (NEW.owner_account_id, NEW.tenant_account_id, NEW.tenant_name)
    ON CONFLICT (owner_account_id, tenant_account_id) DO NOTHING;
    RETURN NEW;
END;
$$;

-- Older service images can still create contracts if a deployment is rolled back.
CREATE TRIGGER rental_contracts_ensure_tenant_profile
BEFORE INSERT OR UPDATE OF owner_account_id, tenant_account_id ON rental_contracts
FOR EACH ROW
WHEN (NEW.owner_account_id IS NOT NULL AND NEW.tenant_account_id IS NOT NULL)
EXECUTE FUNCTION ensure_rental_contract_tenant_profile();
