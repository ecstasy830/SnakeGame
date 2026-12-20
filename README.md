# SnakeGame

《Java 程序设计》期末大作业 · JavaFX 贪吃蛇桌面游戏

- 课程：周四班，计253，陶利民老师
- 公开仓库：https://github.com/ecstasy830/SnakeGame （无需登录即可访问代码）
- 组号：【待填】

## 一、环境要求

| 项目 | 版本 / 路径 |
|---|---|
| JDK | 21（Liberica JDK 21） |
| JavaFX SDK | 21.0.13 |
| IDE | IntelliJ IDEA 2026.2.2 |
| 数据库 | SQLite，驱动 `lib/sqlite-jdbc-3.45.3.0.jar` + `lib/slf4j-api-1.7.36.jar`（均已随仓库提交） |

注意：系统命令行 `java` 可能是 Java 8，但 IntelliJ 的 **Project SDK 必须选 21**。

## 二、运行步骤

1. IntelliJ 打开本项目，右键 `src` → **Mark Directory as → Sources Root**。
2. Project SDK 选 `LibericaJDK-21`；Project Structure → Libraries 加入：
   - `E:\Program Files\JAVA\javafx-sdk-21.0.13\lib`
   - 项目 `lib/` 下的两个 jar
3. 运行配置：主类 `snake.App`，**工作目录设为项目根**（否则 `data/snake.db` 会建到别处），VM options 填：

   ```
   --module-path "E:\Program Files\JAVA\javafx-sdk-21.0.13\lib" --add-modules javafx.controls,javafx.fxml,javafx.media
   ```

4. 首次启动由 `DatabaseManager.init()` 自动建表（`CREATE TABLE IF NOT EXISTS`），脚本见 `sql/schema.sql`。
5. 若 SQLite 不可用，程序会自动降级为内存排行榜并弹出提示，游戏仍可运行。

命令行等价写法（供验证）：

```
--module-path "E:\Program Files\JAVA\javafx-sdk-21.0.13\lib" --add-modules javafx.controls,javafx.fxml,javafx.media -cp "lib/*"
```

## 三、功能列表

开始界面（昵称输入、难度选择、开始、排行榜、帮助、退出）；方向键 / WASD 控制；食物随机生成且避开蛇身；吃到食物后蛇增长、分数 +10；撞墙或撞到自己游戏结束；空格暂停/继续、R 重新开始、ESC 返回菜单；结束后保存玩家与分数；排行榜查询展示，数据持久化到 SQLite。

## 四、目录结构

```
SnakeGame/
├── src/snake/
│   ├── App.java                    # 启动与场景导航
│   ├── ui/                         # BaseView(抽象) / StartView / GameView / LeaderboardView
│   │   ├── BaseView.java
│   │   ├── StartView.java
│   │   ├── GameView.java
│   │   └── LeaderboardView.java
│   ├── game/                       # GameController / Snake / Food / Point / Direction / GameState / Renderable
│   ├── data/                       # DatabaseManager / PlayerDao / ScoreDao / ScoreStore / SqliteScoreStore / MemoryScoreStore
│   └── model/                      # Player / ScoreRecord
├── sql/schema.sql                  # 建表脚本
├── lib/                            # sqlite-jdbc、slf4j-api 两个 jar
├── data/                           # 运行时生成 snake.db（已忽略）
├── docs/                          # 类图、架构图、ER 图
├── screenshots/                   # 运行截图与提交记录截图
├── README.md / AI_USAGE.md / TEST_CASES.md / BUG_LOG.md
```

## 五、课程核心知识点对照（报告第四部分可直接引用）

| 知识点 | 项目中的落点 |
|---|---|
| 封装 | `Player`、`ScoreRecord`、`Point`、`Snake` 属性全部 private，提供 getter/setter；`Snake.getBody()` 返回只读视图 |
| 集合框架 | `Snake` 用 `ArrayList<Point>` 存蛇身；`ScoreDao.top()` 用 `ArrayList<ScoreRecord>` 返回排行榜 |
| 继承与多态 | 三个界面继承 `BaseView`，`App.switchTo(BaseView)` 只依赖抽象；`Renderable` 由 `Snake`/`Food` 各自实现 |
| 接口与抽象类 | `Renderable`、`ScoreStore` 接口；`BaseView` 抽象类；`ScoreStore` 有 SQLite 与内存两种实现 |
| 异常处理 | `SQLException`（数据层捕获并降级）、`IllegalArgumentException`（难度/昵称边界校验），均使用 try-with-resources |
| GUI | JavaFX `Canvas` + `AnimationTimer`，未使用 Swing、未使用 `Thread.sleep` |

每个功能对应一个单独的方法：`Snake.move()` / `hitsWall()` / `hitsSelf()`、`Food.spawn()`、`GameController.update()` / `togglePause()` / `reset()`、`ScoreDao.save()` / `top()` 等。

## 六、成员分工与占比

| 成员 | GitHub | 负责层 | 主要任务 | 占比 |
|---|---|---|---|---|
| 金泽宇 | ecstasy830 | game | 组长、核心玩法、整合、打包 | 【待确认】 |
| 谢严杰 | 【待填】 | ui | JavaFX 界面、按键交互、动画、演示 | 【待确认】 |
| 余文浩 | 【待填】 | data / 文档 | 数据库、排行榜、测试、报告 | 【待确认】 |

占比请三人商定后填写，**必须与 PPT 首页、课程报告、答辩口径一致**。每人只改自己负责的层以避免冲突；但答辩采用「随机抽人主答」，所有成员都要能解释全部模块。

## 七、协作规范

- 开工先 `git pull`；每次提交走 `git status` → `git add` → `git commit -m` → `git push`。
- commit 格式：`类型(模块): 简述`，类型取 `feat` / `fix` / `docs` / `refactor` / `test` / `chore`。
- 每人多条真实提交，不由一人最后集中提交（报告需要成员提交记录截图）。

## 八、提交与答辩

四项材料（代码压缩包、课程报告、演示视频 MP4 ≤200MB 且 ≤5 分钟、答辩 PPT）于 **2026.12.25 24:00** 前按组号命名上传 FTP；**12.31** 答辩演示，采用随机抽人主答。
