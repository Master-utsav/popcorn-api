CREATE
DATABASE IF NOT EXISTS dac_movie;
USE
dac_movie;

CREATE TABLE IF NOT EXISTS users
(
    id
    INT
    UNSIGNED
    AUTO_INCREMENT
    PRIMARY
    KEY,
    username
    VARCHAR
(
    50
) NOT NULL UNIQUE,
    password VARCHAR
(
    255
) NOT NULL,
    email VARCHAR
(
    100
) NOT NULL UNIQUE,
    role ENUM
(
    'USER',
    'ADMIN'
) NOT NULL DEFAULT 'USER',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
    );

CREATE TABLE IF NOT EXISTS movies
(
    id
    INT
    UNSIGNED
    AUTO_INCREMENT
    PRIMARY
    KEY,
    movie_name
    VARCHAR
(
    150
) NOT NULL,
    title VARCHAR
(
    200
) NOT NULL,
    description TEXT,
    genre SET
(
    'ACTION',
    'COMEDY',
    'DRAMA',
    'HORROR',
    'SCI_FI',
    'THRILLER',
    'ROMANCE',
    'ANIMATION',
    'DOCUMENTARY'
) NOT NULL,
    image_url VARCHAR
(
    500
),
    released_date DATE,
    rating DECIMAL
(
    3,
    1
) CHECK
(
    rating
    >=
    0.0
    AND
    rating
    <=
    10.0
),
    created_by INT UNSIGNED NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_movie_created_by
    FOREIGN KEY
(
    created_by
) REFERENCES users
(
    id
)
    ON DELETE RESTRICT
    ON UPDATE CASCADE
    );

CREATE TABLE IF NOT EXISTS movie_genre
(
    movie_id
    BIGINT
    NOT
    NULL,
    genre
    VARCHAR
(
    50
) NOT NULL,
    CONSTRAINT fk_movie_genre_movie FOREIGN KEY
(
    movie_id
) REFERENCES movies
(
    id
) ON DELETE CASCADE
    );