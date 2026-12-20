package snake.data;

/** 成绩存储接口：界面与控制器只依赖此接口，不关心底层是 SQLite 还是内存。 */
public interface ScoreStore {

    /** 保存一局成绩 */
    void save(String nickname, int score, String difficulty,
              int durationSeconds) throws java.sql.SQLException;

    /** 查询排行榜（按分数降序） */
    java.util.List<snake.model.ScoreRecord> topScores(int limit) throws java.sql.SQLException;
}
