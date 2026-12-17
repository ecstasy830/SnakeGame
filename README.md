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
| 数据库 | SQLite + sqlite-jdbc 驱动（jar 放 `lib/`，随仓库提交） |

注意：系统命令行 `java` 可能是 Java 8，但 IntelliJ 的 **Project SDK 必须选 21**。

## 二、运行步骤

1. IntelliJ 打开本项目，Project SDK 选 `LibericaJDK-21`。
2. Project Structure → Libraries 加入 JavaFX SDK 的 `lib` 目录和 `lib/sqlite-jdbc-*.jar`。
3. 运行配置：主类 `snake.App`，VM options 填：

   ```
   --module-path "E:\Program Files\JAVA\javafx-sdk-21.0.13\lib" --add-modules javafx.controls,javafx.fxml,javafx.media
   ```

4. 首次运行由 `DatabaseManager` 依据 `sql/schema.sql` 在 `data/snake.db` 建表。

## 三、功能列表

开始界面（昵称输入、开始、排行榜、帮助、退出）；方向键 / WASD 控制；食物随机生成；吃到食物后蛇增长、分数 +10；撞墙或撞到自己游戏结束；暂停、继续、重新开始；结束后保存玩家与分数；排行榜查询展示，数据持久化到 SQLite。

## 四、目录结构

```
SnakeGame/
├── src/snake/
│   ├── App.java            # JavaFX 启动类
│   ├── ui/                 # StartView / GameView / LeaderboardView
│   ├── game/               # GameController / Snake / Food / Direction / GameState
│   ├── data/               # DatabaseManager / PlayerDao / ScoreDao
│   └── model/              # Player / ScoreRecord
├── sql/schema.sql          # 建表脚本（必须提交）
├── lib/                    # sqlite-jdbc 驱动 jar（必须提交）
├── data/                   # 运行时生成 snake.db（不提交）
├── docs/                   # 类图、架构图、ER 图
├── screenshots/            # 运行截图与提交记录截图
├── README.md
├── AI_USAGE.md             # AI 使用披露与自我评估
├── TEST_CASES.md           # 测试场景记录
└── BUG_LOG.md              # 问题与排查记录
```

## 五、成员分工与占比

| 成员 | GitHub | 负责层 | 主要任务 | 占比 |
|---|---|---|---|---|
| 金泽宇 | ecstasy830 | game | 组长、核心玩法、整合、打包 | 【待确认】 |
| 谢严杰 | 【待填】 | ui | JavaFX 界面、按键交互、动画、演示 | 【待确认】 |
| 余文浩 | 【待填】 | data / 文档 | 数据库、排行榜、测试、README、报告 | 【待确认】 |

占比请三人商定后填写，**必须与 PPT 首页、课程报告、答辩口径一致**。每人只改自己负责的层以避免冲突；但答辩采用「随机抽人主答」，所有成员都要能解释全部模块。

## 六、协作规范

- 开工先 `git pull`；每次提交走 `git status` → `git add` → `git commit -m` → `git push`。
- commit 格式：`类型(模块): 简述`，类型取 `feat` / `fix` / `docs` / `refactor` / `test` / `chore`。
- 每人多条真实提交，不由一人最后集中提交（报告需要成员提交记录截图）。
- 每个功能用一个单独的方法实现；代码注释充分、命名规范。

## 七、提交与答辩

四项材料（代码压缩包、课程报告、演示视频 MP4 ≤200MB 且 ≤5 分钟、答辩 PPT）于 **2026.12.25 24:00** 前按组号命名上传 FTP；**12.31** 答辩演示。
