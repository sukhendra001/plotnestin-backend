
CREATE TABLE favorites (
                           id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           user_id    BIGINT      NOT NULL,
                           project_id BIGINT      NOT NULL REFERENCES projects (id) ON DELETE CASCADE,
                           created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
                           CONSTRAINT uq_favorites_user_project UNIQUE (user_id, project_id)
);

-- user_id par foreign key nahi, kyunki users auth-service ke database mein hain

CREATE INDEX idx_favorites_user ON favorites (user_id);
