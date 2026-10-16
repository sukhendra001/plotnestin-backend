
CREATE TABLE projects (
                          id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          name            VARCHAR(150) NOT NULL,
                          slug            VARCHAR(160) NOT NULL,
                          status          VARCHAR(20)  NOT NULL,
                          price_per_sq_yd INTEGER      NOT NULL,
                          area            VARCHAR(100),
                          location        VARCHAR(255),
                          category        VARCHAR(20),
                          badge           VARCHAR(40),
                          featured        BOOLEAN      NOT NULL DEFAULT FALSE,
                          tagline         VARCHAR(255),
                          description     TEXT,
                          hero_image      VARCHAR(255),
                          security_info   VARCHAR(255),
                          title_info      VARCHAR(255),
                          is_active       BOOLEAN      NOT NULL DEFAULT TRUE,
                          created_at      TIMESTAMPTZ  NOT NULL DEFAULT now(),
                          updated_at      TIMESTAMPTZ  NOT NULL DEFAULT now(),
                          CONSTRAINT uq_projects_slug UNIQUE (slug),
                          CONSTRAINT chk_projects_status CHECK (status IN ('ONGOING', 'COMPLETED')),
                          CONSTRAINT chk_projects_category CHECK (
                              category IS NULL OR category IN ('AFFORDABLE', 'PREMIUM', 'ESTABLISHED', 'INVESTMENT')
                              ),
                          CONSTRAINT chk_projects_price CHECK (price_per_sq_yd > 0)
);

CREATE INDEX idx_projects_status ON projects (status);

CREATE TABLE project_images (
                                id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                project_id BIGINT       NOT NULL REFERENCES projects (id) ON DELETE CASCADE,
                                image_key  VARCHAR(255) NOT NULL,
                                sort_order INTEGER      NOT NULL DEFAULT 0
);

CREATE INDEX idx_project_images_project ON project_images (project_id);

CREATE TABLE testimonials (
                              id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                              name       VARCHAR(100) NOT NULL,
                              location   VARCHAR(100),
                              text       TEXT         NOT NULL,
                              is_active  BOOLEAN      NOT NULL DEFAULT TRUE,
                              created_at TIMESTAMPTZ  NOT NULL DEFAULT now()
);
