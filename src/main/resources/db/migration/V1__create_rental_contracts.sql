CREATE TABLE rental_contracts (
    id UUID PRIMARY KEY,
    room_id UUID NOT NULL,
    tenant_name VARCHAR(120) NOT NULL,
    starts_on DATE NOT NULL,
    deposit NUMERIC(15, 0) NOT NULL CHECK (deposit >= 0)
);
