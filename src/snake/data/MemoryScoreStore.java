package snake.data;

import snake.model.ScoreRecord;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * ScoreStore 的内存降级实现：数据库不可用（缺驱动 / 文件不可写）时自动切换，
 * 保证游戏仍能玩、不会崩溃。也直观体现「接口与多态」的价值。
 */
public class MemoryScoreStore implements ScoreStore {

    private final List<ScoreRecord> records = new ArrayList<>();

    @Override
    public void save(String nickname, int score, String difficulty,
                     int durationSeconds) {
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        records.add(new ScoreRecord(nickname, score, difficulty, durationSeconds, now));
    }

    @Override
    public List<ScoreRecord> topScores(int limit) {
        records.sort(Comparator.comparingInt(ScoreRecord::getScore).reversed());
        return new ArrayList<>(records.subList(0, Math.min(limit, records.size())));
    }
}
