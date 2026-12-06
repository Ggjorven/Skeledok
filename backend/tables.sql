CREATE TYPE WEG_TYPE_ENUM AS ENUM ('hoofdweg', 'zijweg', 'fietspad', 'voetpad');
CREATE TYPE PERSOON_TYPE_ENUM AS ENUM ('bewoner', 'medewerker');

CREATE TABLE positie
(
    positie_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    x DECIMAL(10, 3) NOT NULL,
    y DECIMAL(10, 3) NOT NULL,
    z DECIMAL(10, 3) NOT NULL
);

CREATE TABLE afmeting
(
    afmeting_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    width DECIMAL(10, 3) NOT NULL,
    height DECIMAL(10, 3) NOT NULL,
    depth DECIMAL(10, 3) NOT NULL
);

CREATE TABLE bouwblok_type_m3 -- A-D
(
    bouwblok_type_m3_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    type_gebouw VARCHAR(255) NOT NULL UNIQUE,
    kosten_prijs DECIMAL(10, 3) NOT NULL,
    opbrengst DECIMAL NOT NULL,
    aantal_personen DOUBLE PRECISION NOT NULL,
    persoon_type PERSOON_TYPE_ENUM NOT NULL,
    leefbaarheids_score INT NOT NULL CHECK (leefbaarheids_score BETWEEN 1 AND 10)
);

CREATE TABLE gebouw
(
    gebouw_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    gebouw_naam VARCHAR(255) NOT NULL,
    positie_id INT NOT NULL,
    afmeting_id INT NOT NULL,
    bouwblok_type_m3_id INT NOT NULL,
    model_path VARCHAR(255) NULL,
    texture_path VARCHAR(255) NULL,
    CONSTRAINT fk_gebouw_positie FOREIGN KEY (positie_id) REFERENCES positie (positie_id),
    CONSTRAINT fk_gebouw_afmeting FOREIGN KEY (afmeting_id) REFERENCES afmeting (afmeting_id),
    CONSTRAINT fk_gebouw_type FOREIGN KEY (bouwblok_type_m3_id) REFERENCES bouwblok_type_m3 (bouwblok_type_m3_id)
);

CREATE TABLE bouwblok_type_m2 -- E-H
(
    bouwblok_type_m2_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    type_invulling VARCHAR(255) NOT NULL UNIQUE,
    kosten_prijs DECIMAL(10, 3) NOT NULL,
    opbrengst DECIMAL NOT NULL,
    leefbaarheids_score INT NOT NULL CHECK (leefbaarheids_score BETWEEN 1 AND 10)
);

CREATE TABLE vertex
(
    vertex_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    gebouw_id INT NOT NULL,
    volgnr INT NOT NULL,
    coords_lon DOUBLE PRECISION NOT NULL,
    coords_lat DOUBLE PRECISION NOT NULL,

    CONSTRAINT uq_vertex_volgnr UNIQUE (volgnr, gebouw_id),
    CONSTRAINT fk_vertex_gebouw FOREIGN KEY (gebouw_id) REFERENCES gebouw (gebouw_id) ON DELETE CASCADE
);

CREATE INDEX idx_gebouw_naam ON gebouw (gebouw_naam);

CREATE TABLE weg
(
    weg_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    weg_naam VARCHAR(255) NOT NULL,
    positie_id INT NOT NULL,
    afmeting_id INT NOT NULL,
    texture_path VARCHAR(255) NULL,
    weg_type WEG_TYPE_ENUM NOT NULL,

    CONSTRAINT fk_weg_positie FOREIGN KEY (positie_id) REFERENCES positie (positie_id),
    CONSTRAINT fk_weg_afmeting FOREIGN KEY (afmeting_id) REFERENCES afmeting (afmeting_id)
);
CREATE INDEX idx_weg_naam ON weg (weg_naam);

CREATE TABLE planten
(
    plant_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    plant_naam VARCHAR(255) NOT NULL,
    positie_id INT NOT NULL,
    afmeting_id INT NOT NULL,
    model_path VARCHAR(255) NOT NULL,
    texture_path VARCHAR(255) NULL,

    CONSTRAINT fk_plant_positie FOREIGN KEY (positie_id) REFERENCES positie (positie_id),
    CONSTRAINT fk_plant_afmeting FOREIGN KEY (afmeting_id) REFERENCES afmeting (afmeting_id)
);
CREATE INDEX idx_plant_naam ON planten (plant_naam);

CREATE TABLE andere_modellen -- kan straatlampen zijn of meer net als straatbanken, outdoor fitnessapparaten, kinderpark.
(
    model_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    model_naam VARCHAR(255) NOT NULL,
    positie_id INT NOT NULL,
    afmeting_id INT NOT NULL,
    model_path VARCHAR(255) NULL,
    texture_path VARCHAR(255) NULL,

    CONSTRAINT fk_model_positie FOREIGN KEY (positie_id) REFERENCES positie (positie_id),
    CONSTRAINT fk_model_afmeting FOREIGN KEY (afmeting_id) REFERENCES afmeting (afmeting_id)
);
CREATE INDEX idx_model_naam ON andere_modellen (model_naam);
