
CREATE TABLE IF NOT EXISTS knowledge_document (
                                                  id BIGSERIAL PRIMARY KEY,
                                                  title VARCHAR(300) NOT NULL,
                                                  content TEXT NOT NULL,
                                                  created_at TIMESTAMPTZ DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS review_history (
                                              id BIGSERIAL PRIMARY KEY,
                                              language VARCHAR(30) NOT NULL,
                                              file_name VARCHAR(255),
                                              source_code TEXT NOT NULL,
                                              result_json JSONB NOT NULL,
                                              created_at TIMESTAMPTZ DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_knowledge_fts
    ON knowledge_document
        USING GIN (
                   to_tsvector('english', title || ' ' || content)
            );

INSERT INTO knowledge_document (title, content)
SELECT 'Java null safety',
       'Check nullable references before dereferencing. Define null contracts and validate required inputs.'
WHERE NOT EXISTS (
    SELECT 1 FROM knowledge_document
    WHERE title = 'Java null safety'
);

INSERT INTO knowledge_document (title, content)
SELECT 'Java resource management',
       'Use try-with-resources for AutoCloseable resources. Avoid swallowing exceptions and preserve causes.'
WHERE NOT EXISTS (
    SELECT 1 FROM knowledge_document
    WHERE title = 'Java resource management'
);

INSERT INTO knowledge_document (title, content)
SELECT 'Java performance',
       'Choose collections based on access patterns. Avoid repeated expensive work in loops and accidental quadratic algorithms.'
WHERE NOT EXISTS (
    SELECT 1 FROM knowledge_document
    WHERE title = 'Java performance'
);

INSERT INTO knowledge_document (title, content)
SELECT 'Secure Java coding',
       'Validate untrusted input, use parameterized SQL, avoid logging secrets, and enforce authorization server-side.'
WHERE NOT EXISTS (
    SELECT 1 FROM knowledge_document
    WHERE title = 'Secure Java coding'
);

INSERT INTO knowledge_document (title, content)
SELECT 'JUnit testing',
       'Test normal behavior, boundaries, invalid input and failure paths. Keep tests deterministic and isolated.'
WHERE NOT EXISTS (
    SELECT 1 FROM knowledge_document
    WHERE title = 'JUnit testing'
);
