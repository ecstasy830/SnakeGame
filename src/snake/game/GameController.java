package snake.game;

import snake.data.ScoreStore;

import java.sql.SQLException;

/**
 * 游戏控制器：承载全部业务规则（状态、计分、暂停、结束、保存成绩）。
 * 不持有任何 JavaFX 控件，界面层只读取它暴露的状态来绘制。
 */
public class GameController {

    /** 每吃到一个食物的分数 */
    public static final int SCORE_PER_FOOD = 10;

    private final int cols;
    private final int rows;
    private final String nickname;
    private final String difficulty;
    private final ScoreStore scoreStore;

    private Snake snake;
    private Food food;
    private GameState state;
    private int score;
    private long startTimeMs;
    private int durationSeconds;
    private boolean saved;

    public GameController(int cols, int rows, String nickname,
                          String difficulty, ScoreStore scoreStore) {
        this.cols = cols;
        this.rows = rows;
        this.nickname = nickname;
        this.difficulty = difficulty;
        this.scoreStore = scoreStore;
        reset();
    }

    /** 重开一局：所有状态回到初始值 */
    public final void reset() {
        this.snake = new Snake(cols / 3, rows / 2);
        this.food = new Food();
        this.food.spawn(cols, rows, snake);
        this.state = GameState.RUNNING;
        this.score = 0;
        this.startTimeMs = System.currentTimeMillis();
        this.durationSeconds = 0;
        this.saved = false;
    }

    /** 难度决定移动间隔（纳秒），界面层的 AnimationTimer 用它节流 */
    public long getMoveIntervalNs() {
        long ms = switch (difficulty) {
            case "简单" -> 220L;
            case "困难" -> 90L;
            default -> 150L;
        };
        return ms * 1_000_000L;
    }

    public void changeDirection(Direction d) {
        if (state == GameState.RUNNING) {
            snake.setDirection(d);
        }
    }

    /** 暂停 / 继续 */
    public void togglePause() {
        if (state == GameState.RUNNING) {
            state = GameState.PAUSED;
        } else if (state == GameState.PAUSED) {
            state = GameState.RUNNING;
        }
    }

    /** 推进一帧：先判断是否吃到食物，再移动，最后判定碰撞并结算 */
    public void update() {
        if (state != GameState.RUNNING) {
            return;
        }
        boolean grow = food.isAt(snake.nextHead());
        snake.move(grow);

        if (grow) {
            score += SCORE_PER_FOOD;
            food.spawn(cols, rows, snake);
        }
        if (snake.hitsWall(cols, rows) || snake.hitsSelf()) {
            finish();
        }
    }

    /** 游戏结束：只保存一次成绩，数据库异常降级为提示而不让程序崩溃 */
    private void finish() {
        state = GameState.OVER;
        durationSeconds = (int) ((System.currentTimeMillis() - startTimeMs) / 1000);
        if (saved) return;
        saved = true;
        try {
            scoreStore.save(nickname, score, difficulty, durationSeconds);
        } catch (SQLException e) {
            System.err.println("成绩保存失败：" + e.getMessage());
        }
    }

    public Snake getSnake() { return snake; }
    public Food getFood() { return food; }
    public GameState getState() { return state; }
    public int getScore() { return score; }
    public String getNickname() { return nickname; }
    public String getDifficulty() { return difficulty; }
    public int getDurationSeconds() { return durationSeconds; }
}
