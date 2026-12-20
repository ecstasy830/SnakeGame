package snake.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/** 数据库连接管理：集中管连接与建表，DAO 只写 SQL。 */
public final class DatabaseManager {

    /** 数据库文件放在项目根 data/ 下，运行配置的工作目录需为项目根 */
    private static final String DB_URL = "jdbc:sqlite:data/snake.db";

    private DatabaseManager() { }

    /** 每次取一个新连接，用 try-with-resources 关闭，避免连接泄漏 */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    /** 启动时建表；CREATE TABLE IF NOT EXISTS 保证可重复执行（幂等） */
    public static void init() throws SQLException {
        String createPlayer = """
                CREATE TABLE IF NOT EXISTS player (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nickname TEXT UNIQUE NOT NULL,
                    created_at TEXT NOT NULL
                )
                """;
        String createScore = """
                CREATE TABLE IF NOT EXISTS score_record (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    player_id INTEGER NOT NULL,
                    score INTEGER NOT NULL,
                    difficulty TEXT,
                    duration_seconds INTEGER,
                    played_at TEXT NOT NULL,
                    FOREIGN KEY(player_id) REFERENCES player(id)
                )
                """;
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(createPlayer);
            stmt.executeUpdate(createScore);
        }
    }
}
