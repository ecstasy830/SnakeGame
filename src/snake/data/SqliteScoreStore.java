package snake.data;

import snake.model.ScoreRecord;

import java.sql.SQLException;
import java.util.List;

/** ScoreStore 的 SQLite 实现：把玩家与成绩两个 DAO 组合起来。 */
public class SqliteScoreStore implements ScoreStore {

    private final PlayerDao playerDao = new PlayerDao();
    private final ScoreDao scoreDao = new ScoreDao();

    @Override
    public void save(String nickname, int score, String difficulty,
                     int durationSeconds) throws SQLException {
        int playerId = playerDao.findOrCreate(nickname);
        scoreDao.save(playerId, score, difficulty, durationSeconds);
    }

    @Override
    public List<ScoreRecord> topScores(int limit) throws SQLException {
        return scoreDao.top(limit);
    }
}
