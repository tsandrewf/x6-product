ALTER TABLE x6_product.product DROP CONSTRAINT product_price_check;
ALTER TABLE x6_product.product ALTER COLUMN price TYPE NUMERIC(15,2);
