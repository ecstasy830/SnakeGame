package snake.ui;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.application.Platform;
import snake.App;

/** 开始界面：功能导航菜单（昵称、开始、排行榜、帮助、退出）。 */
public class StartView extends BaseView {

    private final VBox root;

    public StartView(App app) {
        super(app);
        root = new VBox(14);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(28));

        Label title = new Label("SnakeGame · 贪吃蛇");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        TextField nickname = new TextField();
        nickname.setPromptText("请输入玩家昵称");
        nickname.setMaxWidth(220);

        ComboBox<String> difficulty = new ComboBox<>(
                FXCollections.observableArrayList("简单", "普通", "困难"));
        difficulty.setValue("普通");
        difficulty.setMaxWidth(220);

        Button start = new Button("开始游戏");
        Button rank = new Button("排行榜");
        Button help = new Button("帮助");
        Button exit = new Button("退出");
        start.setMaxWidth(220);
        rank.setMaxWidth(220);
        help.setMaxWidth(220);
        exit.setMaxWidth(220);

        start.setOnAction(e -> {
            String name = nickname.getText().trim();
            if (name.isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "昵称不能为空，请先输入昵称").showAndWait();
                return;
            }
            app.showGame(name, difficulty.getValue());
        });
        rank.setOnAction(e -> app.showLeaderboard());
        help.setOnAction(e -> new Alert(Alert.AlertType.INFORMATION,
                "方向键 / WASD 移动\n空格 暂停或继续\nR 重新开始\nESC 返回菜单\n每吃到一个食物 +10 分")
                .showAndWait());
        exit.setOnAction(e -> Platform.exit());

        root.getChildren().addAll(title, nickname, difficulty, start, rank, help, exit);
    }

    @Override
    public Parent getRoot() { return root; }

    @Override
    public String getTitle() { return "SnakeGame · 开始"; }
}
