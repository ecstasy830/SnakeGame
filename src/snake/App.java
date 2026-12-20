package snake;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import snake.data.DatabaseManager;
import snake.data.MemoryScoreStore;
import snake.data.ScoreStore;
import snake.data.SqliteScoreStore;
import snake.ui.BaseView;
import snake.ui.GameView;
import snake.ui.LeaderboardView;
import snake.ui.StartView;

import java.sql.SQLException;

/**
 * SnakeGame 启动类：只负责界面导航与依赖装配，不含任何游戏业务规则。
 *
 * 运行方式见 README.md（主类 snake.App，需要 JavaFX 的 VM options）。
 */
public class App extends Application {

    private Stage stage;
    private BaseView currentView;
    private ScoreStore scoreStore;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        try {
            DatabaseManager.init();                 // 首次启动自动建表
            scoreStore = new SqliteScoreStore();     // 正常路径：SQLite 持久化
        } catch (SQLException e) {
            // 异常降级：数据库不可用时改用内存排行榜，游戏仍可运行（不崩溃）
            scoreStore = new MemoryScoreStore();
            new Alert(Alert.AlertType.WARNING,
                    "SQLite 不可用，已切换为内存排行榜：" + e.getMessage()).showAndWait();
        }
        showStart();
        stage.setResizable(false);
        stage.show();
    }

    /** 切换到开始界面 */
    public void showStart() {
        switchTo(new StartView(this));
    }

    /** 切换到游戏界面 */
    public void showGame(String nickname, String difficulty) {
        switchTo(new GameView(this, nickname, difficulty));
    }

    /** 切换到排行榜界面 */
    public void showLeaderboard() {
        switchTo(new LeaderboardView(this));
    }

    /** 多态：只依赖 BaseView 抽象，不关心具体是哪个界面 */
    private void switchTo(BaseView view) {
        if (currentView != null) {
            currentView.onLeave();
        }
        currentView = view;
        Scene scene = new Scene(view.getRoot());
        stage.setTitle(view.getTitle());
        stage.setScene(scene);
        view.onSceneReady(scene);
    }

    public ScoreStore getScoreStore() {
        return scoreStore;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
