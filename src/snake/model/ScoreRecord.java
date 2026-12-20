package snake.model;

/** 一条成绩记录，同时用于排行榜展示。private 属性 + getter/setter 体现封装。 */
public class ScoreRecord {
    private int id;
    private int playerId;
    private String nickname;
    private int score;
    private String difficulty;
    private int durationSeconds;
    private String playedAt;

    public ScoreRecord() { }

    public ScoreRecord(String nickname, int score, String difficulty,
                       int durationSeconds, String playedAt) {
        this.nickname = nickname;
        this.score = score;
        this.difficulty = difficulty;
        this.durationSeconds = durationSeconds;
        this.playedAt = playedAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getPlayerId() { return playerId; }
    public void setPlayerId(int playerId) { this.playerId = playerId; }
    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public int getDurationSeconds() { return durationSeconds; }
    public void setDurationSeconds(int durationSeconds) { this.durationSeconds = durationSeconds; }
    public String getPlayedAt() { return playedAt; }
    public void setPlayedAt(String playedAt) { this.playedAt = playedAt; }
}
