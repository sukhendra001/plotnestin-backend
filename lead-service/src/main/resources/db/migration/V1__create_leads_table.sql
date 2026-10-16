
CREATE TABLE leads (
                       id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       name       VARCHAR(100) NOT NULL,
                       mobile     VARCHAR(15)  NOT NULL,
                       email      VARCHAR(255),
                       message    TEXT,
                       project_id BIGINT,
                       user_id    BIGINT,
                       source     VARCHAR(20)  NOT NULL,
                       status     VARCHAR(20)  NOT NULL DEFAULT 'NEW',
                       created_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
                       CONSTRAINT chk_leads_source CHECK (source IN ('HOME', 'CONTACT', 'PROJECT')),
                       CONSTRAINT chk_leads_status CHECK (status IN ('NEW', 'CONTACTED', 'CLOSED'))
);

-- project_id aur user_id par foreign key nahi hai, kyunki wo tables
-- doosri services ke database mein hain (microservices ka rule)

CREATE INDEX idx_leads_status ON leads (status);
CREATE INDEX idx_leads_created_at ON leads (created_at DESC);
CREATE INDEX idx_leads_project ON leads (project_id);
CREATE INDEX idx_leads_user ON leads (user_id);
