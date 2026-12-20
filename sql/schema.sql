-- SnakeGame 数据库脚本（SQLite）
-- 由 DatabaseManager.init() 在首次启动时自动执行，本文件随仓库提交供答辩展示。

CREATE TABLE IF NOT EXISTS player (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nickname TEXT UNIQUE NOT NULL,
    created_at TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS score_record (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    player_id INTEGER NOT NULL,
    score INTEGER NOT NULL,
    difficulty TEXT,
    duration_seconds INTEGER,
    played_at TEXT NOT NULL,
    FOREIGN KEY(player_id) REFERENCES player(id)
);

-- 排行榜查询（对应 ScoreDao.top）
-- SELECT p.nickname, r.score, r.difficulty, r.duration_seconds, r.played_at
-- FROM score_record r JOIN player p ON r.player_id = p.id
-- ORDER BY r.score DESC, r.played_at DESC LIMIT 20;
