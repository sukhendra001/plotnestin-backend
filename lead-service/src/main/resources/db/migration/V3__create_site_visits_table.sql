
CREATE TABLE site_visits (
                             id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                             user_id      BIGINT       NOT NULL,
                             project_id   BIGINT       NOT NULL,
                             project_name VARCHAR(150) NOT NULL,
                             project_slug VARCHAR(160) NOT NULL,
                             visit_date   DATE         NOT NULL,
                             visit_time   TIME         NOT NULL,
                             note         VARCHAR(500),
                             status       VARCHAR(20)  NOT NULL DEFAULT 'PENDING',
                             created_at   TIMESTAMPTZ  NOT NULL DEFAULT now(),
                             CONSTRAINT chk_site_visits_status CHECK (status IN ('PENDING', 'CONFIRMED', 'CANCELLED'))
);

-- user_id aur project_id par foreign key nahi, kyunki wo doosri services ke database mein hain

CREATE INDEX idx_site_visits_user ON site_visits (user_id);
CREATE INDEX idx_site_visits_project ON site_visits (project_id);
