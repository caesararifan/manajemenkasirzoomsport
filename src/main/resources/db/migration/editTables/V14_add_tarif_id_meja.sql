ALTER TABLE meja
ADD COLUMN tarif_id BIGINT NULL;

ALTER TABLE meja
ADD CONSTRAINT fk_meja_tarif
    FOREIGN KEY (tarif_id) REFERENCES tarif(id);