# 第三方依赖

本目录的两个 jar 必须随仓库提交，也要打进 FTP 的代码压缩包，否则老师那边运行会报 `No suitable driver`：

- `sqlite-jdbc-3.45.3.0.jar` — SQLite JDBC 驱动（内含各平台 native 库）
- `slf4j-api-1.7.36.jar` — sqlite-jdbc 依赖的日志接口（运行时会打印一条 SLF4J NOP 警告，属正常现象）

GitHub 的 Java `.gitignore` 模板默认忽略 `*.jar`，项目已在 `.gitignore` 末尾用 `!lib/*.jar` 例外放行。若组员 clone 后报 `No suitable driver`，先确认这两个 jar 存在、且 IntelliJ 的 Libraries 已引用。
