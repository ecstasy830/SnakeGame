package snake.ui;

import javafx.animation.AnimationTimer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import snake.App;
import snake.game.Direction;
import snake.game.GameController;
import snake.game.GameState;

/** 游戏界面：Canvas 绘制 + 键盘事件 + AnimationTimer 驱动（不使用 Thread.sleep）。 */
public class GameView extends BaseView {

    private static final int CELL = 20;
    private static final int COLS = 30;
    private static final int ROWS = 25;

    private final VBox root;
    private final Canvas canvas;
    private final GraphicsContext g;
    private final GameController controller;
    private final Label info;
    private AnimationTimer timer;
    private long lastMoveTime;

    public GameView(App app, String nickname, String difficulty) {
        super(app);
        controller = new GameController(COLS, ROWS, nickname, difficulty, app.getScoreStore());
        canvas = new Canvas(COLS * CELL, ROWS * CELL);
        g = canvas.getGraphicsContext2D();
        info = new Label();
        info.setStyle("-fx-font-size: 14px;");
        HBox bar = new HBox(16, info, new Label("方向键/WASD 移动  空格 暂停  R 重开  ESC 返回"));
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.setPadding(new Insets(6, 10, 6, 10));
        root = new VBox(bar, canvas);

        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (now - lastMoveTime < controller.getMoveIntervalNs()) {
                    return;
                }
                lastMoveTime = now;
                controller.update();
                draw();
            }
        };
        draw();
        timer.start();
    }

    @Override
    public void onSceneReady(Scene scene) {
        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case UP, W    -> controller.changeDirection(Direction.UP);
                case DOWN, S  -> controller.changeDirection(Direction.DOWN);
                case LEFT, A  -> controller.changeDirection(Direction.LEFT);
                case RIGHT, D -> controller.changeDirection(Direction.RIGHT);
                case SPACE    -> controller.togglePause();
                case R        -> controller.reset();
                case ESCAPE   -> app.showStart();
                default -> { }
            }
            draw();
        });
    }

    @Override
    public void onLeave() {
        timer.stop();
    }

    /** 绘制一帧：清屏 → 多态调用两个 Renderable → 覆盖状态提示 */
    private void draw() {
        g.setFill(Color.web("#1e1e2e"));
        g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        controller.getFood().render(g, CELL);
        controller.getSnake().render(g, CELL);

        GameState state = controller.getState();
        info.setText("玩家：" + controller.getNickname()
                + "    分数：" + controller.getScore()
                + "    难度：" + controller.getDifficulty()
                + "    状态：" + state);

        if (state == GameState.PAUSED || state == GameState.OVER) {
            g.setFill(Color.rgb(0, 0, 0, 0.65));
            g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
            g.setFill(Color.WHITE);
            g.setFont(Font.font(26));
            g.setTextAlign(TextAlignment.CENTER);
            String msg = state == GameState.PAUSED
                    ? "已暂停 · 按空格继续"
                    : "游戏结束 · 分数 " + controller.getScore() + " · 按 R 重开 / ESC 返回";
            g.fillText(msg, canvas.getWidth() / 2, canvas.getHeight() / 2);
        }
    }

    @Override
    public Parent getRoot() { return root; }

    @Override
    public String getTitle() { return "SnakeGame · 游戏中"; }
}
