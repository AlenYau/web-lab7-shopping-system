# 简单图书购物系统

本项目基于实验四的 Session 购物车思路，使用 Java Servlet、JSP、DAO/VO 和 MySQL 实现实验七：查看图书、选择数量、加入购物车、查看小计与总计、删除商品。购物车存储在当前浏览器会话中，关闭会话或服务器重启后可能清空；这是教学示例，不包含支付或订单持久化。

## 环境

- JDK 8 或更高版本；Apache Tomcat 9（使用 javax.servlet API）。
- MySQL 8；MySQL Connector/J 驱动（放到 `web/WEB-INF/lib/`，不提交到 Git）。
- Git；IDEA 可选。路径名和上下文可自行调整。

## 初始化数据库

1. 启动 MySQL，执行 `mysql -u root -p < sql/schema.sql`。脚本创建 `shopping_lab` 数据库、`books` 表并写入三条样例记录；再次运行将更新这三条示例记录。
2. 使用具备 `shopping_lab` 查询权限的数据库账号。启动 Tomcat 前设置环境变量 `SHOP_DB_URL`、`SHOP_DB_USER` 和 `SHOP_DB_PASSWORD`。默认地址为 `jdbc:mysql://localhost:3306/shopping_lab?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai`，默认用户名为 root、密码为空。切勿把实际密码提交到仓库。

macOS/Linux 终端示例（请替换为本机账号密码）：

```sh
export SHOP_DB_URL='jdbc:mysql://localhost:3306/shopping_lab?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai'
export SHOP_DB_USER='root'
export SHOP_DB_PASSWORD='你的数据库密码'
```

## 编译与部署

将 MySQL Connector/J 的 jar 复制到 `web/WEB-INF/lib/`。在项目根目录运行以下命令，将 `TOMCAT_HOME` 替换为 Tomcat 9 安装目录：

```sh
export TOMCAT_HOME=/path/to/apache-tomcat-9
mkdir -p web/WEB-INF/classes web/WEB-INF/lib
javac -encoding UTF-8 -cp "$TOMCAT_HOME/lib/servlet-api.jar" -d web/WEB-INF/classes $(find src -name '*.java')
cp -R web "$TOMCAT_HOME/webapps/shopping"
"$TOMCAT_HOME/bin/startup.sh"
```

Windows 可在 IDEA 配置 Web Application 和 Tomcat 9，将 `web` 指定为 Web 资源目录、`src` 指定为源码目录，添加 Tomcat 的 servlet-api 和 Connector/J，部署 exploded WAR，设置上下文 `/shopping`。在服务器运行配置中设置相同的数据库环境变量。以上环境变量须由启动 Tomcat 的进程继承。

打开 `http://localhost:8080/shopping/`，若 Tomcat 使用不同端口则调整地址。

## 操作说明

1. 访问首页，自动转到图书列表；每行显示编号、书名、作者和单价。
2. 点击“购买”，在购买页面输入 1～99 的整数，点击“加入购物车”。
3. 购物车显示图书、数量、单价和小计，并计算所有商品的总金额。相同图书再次加入时数量累加，上限 99。
4. 点击对应行的“删除”移除商品；点击“继续选购”返回列表。空购物车会显示提示。
5. 测试示例：Java Web程序设计单价 49.80，加入 2 本后小计及合计应为 99.60；删除后合计为 0。

## 结构与工作流程

`src/vo` 保存图书和购物项模型，`src/dao` 使用 JDBC 查询数据库，`src/servlet` 处理请求和会话，`web/WEB-INF` 内为 JSP 视图；`sql/schema.sql` 初始化样例数据。Servlet 通过 request 转发数据到 JSP，购物车保存在 session，POST 后重定向防止刷新重复提交。

使用 `git log --oneline` 查看开发提交；修改后使用 `git status`、`git add`、`git commit -m "说明"` 管理版本。设置远程后通过 `git push -u origin main` 推送。导入项目时无需提交构建输出或数据库密码。

## 常见问题

- 页面报数据库连接错误：检查 MySQL 服务、端口、数据库名、环境变量、账号权限及驱动是否放在部署后的 `WEB-INF/lib`。
- 404：检查 Tomcat 9 已启动、部署目录及上下文路径，访问 `/shopping/`。
- 编译找不到 `javax.servlet`：检查 Tomcat 9 的 `servlet-api.jar` 路径；Tomcat 10 使用不同命名空间，不适用于本项目。
