package snake.ui;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;
import snake.App;
import snake.model.ScoreRecord;

import java.sql.SQLException;

/** 排行榜界面：从 ScoreStore 查询并展示成绩，按分数降序。 */
public class LeaderboardView extends BaseView {

    private final VBox root;

    public LeaderboardView(App app) {
        super(app);
        root = new VBox(12);
        root.setPadding(new Insets(20));

        Label title = new Label("排行榜 · Top 20");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TableView<ScoreRecord> table = new TableView<>();
        TableColumn<ScoreRecord, String> nick = new TableColumn<>("玩家");
        nick.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNickname()));
        nick.setPrefWidth(140);
        TableColumn<ScoreRecord, Number> score = new TableColumn<>("分数");
        score.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getScore()));
        TableColumn<ScoreRecord, String> diff = new TableColumn<>("难度");
        diff.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDifficulty()));
        TableColumn<ScoreRecord, Number> dur = new TableColumn<>("时长(秒)");
        dur.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getDurationSeconds()));
        TableColumn<ScoreRecord, String> time = new TableColumn<>("时间");
        time.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getPlayedAt()));
        time.setPrefWidth(180);
        table.getColumns().addAll(nick, score, diff, dur, time);

        try {
            table.getItems().addAll(app.getScoreStore().topScores(20));
        } catch (SQLException e) {
            table.setPlaceholder(new Label("排行榜读取失败：" + e.getMessage()));
        }

        Button back = new Button("返回菜单");
        back.setOnAction(e -> app.showStart());
        root.getChildren().addAll(title, table, back);
    }

    @Override
    public Parent getRoot() { return root; }

    @Override
    public String getTitle() { return "SnakeGame · 排行榜"; }
}
