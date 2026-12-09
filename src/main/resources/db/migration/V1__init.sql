CREATE TABLE franchises (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    CONSTRAINT uk_franchises_name UNIQUE (name)
);

CREATE TABLE branches (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    franchise_id BIGINT NOT NULL,
    CONSTRAINT fk_branches_franchise FOREIGN KEY (franchise_id) REFERENCES franchises (id) ON DELETE CASCADE,
    CONSTRAINT uk_branches_franchise_name UNIQUE (franchise_id, name)
);

CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    stock INTEGER NOT NULL,
    branch_id BIGINT NOT NULL,
    CONSTRAINT chk_products_stock_non_negative CHECK (stock >= 0),
    CONSTRAINT fk_products_branch FOREIGN KEY (branch_id) REFERENCES branches (id) ON DELETE CASCADE,
    CONSTRAINT uk_products_branch_name UNIQUE (branch_id, name)
);

CREATE INDEX idx_branches_franchise_id ON branches (franchise_id);
CREATE INDEX idx_products_branch_id_stock ON products (branch_id, stock DESC);

