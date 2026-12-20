package snake.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** 玩家表的读写：先查再插，返回 player.id 供成绩表做外键。 */
public class PlayerDao {

    public int findOrCreate(String nickname) throws SQLException {
        String select = "SELECT id FROM player WHERE nickname = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(select)) {
            ps.setString(1, nickname);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }

        String insert = "INSERT INTO player(nickname, created_at) VALUES(?, datetime('now','localtime'))";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(insert)) {
            ps.setString(1, nickname);
            ps.executeUpdate();
        }
        // 插入后再查一次拿到自增 id，逻辑简单、便于讲解
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(select)) {
            ps.setString(1, nickname);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("id");
            }
        }
        throw new SQLException("玩家创建失败：" + nickname);
    }
}
