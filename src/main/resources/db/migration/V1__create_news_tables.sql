DROP TABLE IF EXISTS flyway_schema_history CASCADE;
DROP TABLE IF EXISTS user_event CASCADE;
DROP TABLE IF EXISTS news_article_category CASCADE;
DROP TABLE IF EXISTS news_article CASCADE;

CREATE TABLE news_article (
    id VARCHAR(100) PRIMARY KEY,

    title TEXT NOT NULL,
    description TEXT,
    url TEXT,

    publication_date TIMESTAMP,
    source_name VARCHAR(500),

    relevance_score DOUBLE PRECISION,

    latitude DOUBLE PRECISION,
    longitude DOUBLE PRECISION
);

CREATE TABLE news_article_category (
    news_article_id VARCHAR(100) NOT NULL,
    category VARCHAR(255),

    CONSTRAINT fk_news_category
        FOREIGN KEY (news_article_id)
        REFERENCES news_article(id)
        ON DELETE CASCADE
);

CREATE INDEX idx_news_source
    ON news_article(source_name);

CREATE INDEX idx_news_publication_date
    ON news_article(publication_date);

CREATE INDEX idx_news_relevance
    ON news_article(relevance_score);

CREATE INDEX idx_news_location
    ON news_article(latitude, longitude);

CREATE TABLE user_event (
    id BIGSERIAL PRIMARY KEY,

    user_id VARCHAR(255),
    article_id VARCHAR(100) NOT NULL,
    event_type VARCHAR(50),

    latitude DOUBLE PRECISION,
    longitude DOUBLE PRECISION,

    event_time TIMESTAMP,

    CONSTRAINT fk_user_event_article
        FOREIGN KEY (article_id)
        REFERENCES news_article(id)
        ON DELETE CASCADE
);

CREATE INDEX idx_user_event_article
    ON user_event(article_id);

CREATE INDEX idx_user_event_time
    ON user_event(event_time);

CREATE INDEX idx_user_event_location
    ON user_event(latitude, longitude);

