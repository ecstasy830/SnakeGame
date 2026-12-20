package snake.data;

import snake.model.ScoreRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** 成绩表读写：插入一局成绩、按分数降序查询排行榜。 */
public class ScoreDao {

    public void save(int playerId, int score, String difficulty,
                     int durationSeconds) throws SQLException {
        String sql = """
                INSERT INTO score_record(player_id, score, difficulty, duration_seconds, played_at)
                VALUES(?, ?, ?, ?, datetime('now','localtime'))
                """;
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, playerId);
            ps.setInt(2, score);
            ps.setString(3, difficulty);
            ps.setInt(4, durationSeconds);
            ps.executeUpdate();
        }
    }

    /** JOIN 出昵称，ORDER BY 分数降序，LIMIT 控制条数 */
    public List<ScoreRecord> top(int limit) throws SQLException {
        String sql = """
                SELECT r.id, r.player_id, p.nickname, r.score, r.difficulty,
                       r.duration_seconds, r.played_at
                FROM score_record r JOIN player p ON r.player_id = p.id
                ORDER BY r.score DESC, r.played_at DESC
                LIMIT ?
                """;
        List<ScoreRecord> list = new ArrayList<>();
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ScoreRecord rec = new ScoreRecord();
                    rec.setId(rs.getInt("id"));
                    rec.setPlayerId(rs.getInt("player_id"));
                    rec.setNickname(rs.getString("nickname"));
                    rec.setScore(rs.getInt("score"));
                    rec.setDifficulty(rs.getString("difficulty"));
                    rec.setDurationSeconds(rs.getInt("duration_seconds"));
                    rec.setPlayedAt(rs.getString("played_at"));
                    list.add(rec);
                }
            }
        }
        return list;
    }
}
