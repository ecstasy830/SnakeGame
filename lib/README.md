# 第三方依赖

把 `sqlite-jdbc` 的 jar（例如 `sqlite-jdbc-3.x.x.jar`）放在本目录并**提交到仓库**。

GitHub 的 Java `.gitignore` 模板默认忽略 `*.jar`，项目已在 `.gitignore` 末尾用 `!lib/*.jar` 例外放行。若组员 clone 后运行时报 `No suitable driver`，先检查本目录是否有 jar、以及 IntelliJ 的 Libraries 是否引用了它。

FTP 提交代码压缩包时，也要确保这个 jar 被打进压缩包，否则老师那边跑不起来。
