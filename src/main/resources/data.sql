INSERT INTO users (id, github_id, name, avatar_url, created_at, updated_at)
VALUES
    (
        1,
        100001,
        'alice-dev',
        'https://avatars.githubusercontent.com/u/100001?v=4',
        TIMESTAMP '2026-12-01 09:00:00',
        TIMESTAMP '2026-12-10 18:30:00'
    ),
    (
        2,
        100002,
        'bob-eng',
        NULL,
        TIMESTAMP '2026-12-05 12:15:00',
        TIMESTAMP '2026-12-05 12:15:00'
    )
ON CONFLICT DO NOTHING;

INSERT INTO short_urls (id, user_id, slug, original_url, count_to_click, created_at)
VALUES
    (
        1,
        1,
        'docs',
        'https://docs.spring.io/spring-boot/index.html',
        12,
        TIMESTAMP '2026-12-02 10:00:00'
    ),
    (
        2,
        1,
        'react-ref',
        'https://react.dev/reference/react/useState?utm_source=urlshortcutter&utm_medium=demo',
        3,
        TIMESTAMP '2026-12-08 14:20:00'
    ),
    (
        3,
        1,
        'x7k9p2',
        'https://www.postgresql.org/docs/current/ddl-constraints.html',
        0,
        TIMESTAMP '2026-12-12 20:45:00'
    ),
    (
        4,
        2,
        'docs',
        'https://docs.github.com/en/apps/oauth-apps',
        5,
        TIMESTAMP '2026-12-06 11:10:00'
    )
ON CONFLICT DO NOTHING;

SELECT setval(
    pg_get_serial_sequence('users', 'id'),
    COALESCE((SELECT MAX(id) FROM users), 1),
    (SELECT MAX(id) IS NOT NULL FROM users)
);

SELECT setval(
    pg_get_serial_sequence('short_urls', 'id'),
    COALESCE((SELECT MAX(id) FROM short_urls), 1),
    (SELECT MAX(id) IS NOT NULL FROM short_urls)
);