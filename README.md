# 志愿服务平台

基于 Spring Boot、MyBatis-Plus、Vue 2 和 MySQL 的志愿服务管理项目，包含志愿者门户、管理后台与后端接口。支持志愿活动浏览、报名、签到、反馈，以及积分徽章与兑换记录管理。

原始仓库：<https://github.com/Psychezz/Springboot_VolunteerServicePlatform>

## 功能模块

| 模块 | 功能 |
| --- | --- |
| 用户管理 | 志愿者注册、登录、个人资料与审核；管理员登录 |
| 志愿活动 | 活动分类、活动发布与审核、详情、评论与点赞 |
| 活动报名 | 报名记录、审核接口、数量与统计接口 |
| 活动签到 | 签到记录管理、数量与统计接口 |
| 反馈建议 | 活动反馈与建议管理 |
| 积分体系 | 积分徽章展示、兑换入口与兑换记录管理 |
| 内容管理 | 公告资讯、资讯分类、轮播图、关于我们 |
| 通用能力 | 收藏、文件上传下载、系统日志及通用查询统计 |

角色与菜单配置位于 `src/main/resources/admin/admin/src/utils/menu.js`。管理员使用管理后台，志愿者通过门户注册和登录；具体可用按钮以当前角色菜单和接口实现为准。

## 技术栈

以下版本来自仓库配置；前端使用版本范围声明，实际安装版本以依赖解析结果为准。

| 类别 | 技术 |
| --- | --- |
| Java | JDK 8，源码与编译目标为 Java 1.8 |
| 后端 | Spring Boot `2.2.2.RELEASE`、Spring MVC、Spring AOP |
| 数据访问 | MyBatis Starter `2.1.1`、MyBatis-Plus `2.3` |
| 数据库 | MySQL；初始化脚本由 MySQL `5.7.31` 导出 |
| 前端 | Vue `2.6.x`、Vue Router `3.x`、Vuex `3.x` |
| UI 与图表 | Element UI `2.x`、ECharts `5.x`（管理端） |
| 构建 | Maven、Vue CLI `4.x`、node-sass `^4.13.1` |

后端通过自定义拦截器读取请求头 `Token`，使用 `TokenService` 校验登录状态；标记 `@IgnoreAuth` 的接口跳过该校验。不要将其描述为 JWT 认证。

## 项目结构

```text
.
├── pom.xml                              # 后端依赖与构建配置
├── db/
│   └── springboot76xoigpg.sql            # 表结构与演示数据
├── src/main/java/com/
│   ├── SpringbootSchemaApplication.java # 后端启动类
│   ├── annotation/                      # 登录、日志等注解
│   ├── aspect/                          # 日志切面
│   ├── config/                          # MVC、MyBatis-Plus 配置
│   ├── controller/                      # HTTP 接口
│   ├── dao/                             # 数据访问
│   ├── entity/                          # 实体与视图对象
│   ├── interceptor/                     # Token 校验
│   ├── service/                         # 业务服务
│   └── utils/                           # 公共工具
├── src/main/resources/
│   ├── application.yml                  # 端口、数据库配置
│   ├── mapper/                          # MyBatis XML
│   ├── admin/admin/                     # 管理后台 Vue 源码及 dist
│   ├── front/front/                     # 门户 Vue 源码及 dist
│   └── static/upload/                   # 图片及上传资源
└── src/test/java/com/                   # Spring Boot 测试
```

仓库还包含 `target/` 等已有构建输出。开发时以 `src/` 为准，修改源码后重新构建。

## 本地启动

### 1. 准备环境

- JDK 8。
- Maven 3.x。
- MySQL，优先使用与脚本来源一致的 5.7 环境；其他版本需自行验证导入兼容性。
- 仅修改前端时需要 Node.js 和 npm。两套前端均依赖旧版 node-sass，建议在隔离的开发环境中先使用 Node.js 14 验证，现代 Node.js 版本可能存在原生模块兼容问题。

### 2. 导入数据库

在项目根目录执行：

```bash
mysql -u YOUR_DB_USER -p < db/springboot76xoigpg.sql
```

密码由交互提示输入。脚本自行创建并使用 `springboot76xoigpg` 数据库，包含演示数据。

> 注意：脚本包含 `DROP DATABASE IF EXISTS springboot76xoigpg` 和表重建语句。请仅导入到独立的本地测试实例，已有同名数据库须先备份。

### 3. 配置后端

默认配置在 `src/main/resources/application.yml`：

| 配置项 | 默认值 |
| --- | --- |
| HTTP 端口 | `8080` |
| 上下文路径 | `/springboot76xoigpg` |
| 数据库地址 | `127.0.0.1:3306` |
| 数据库名 | `springboot76xoigpg` |
| 单文件 / 单请求上传上限 | `100MB` / `100MB` |

将数据库用户名、密码和连接地址替换为本地配置。也可通过 Spring Boot 环境变量覆盖：

```bash
export SPRING_DATASOURCE_USERNAME=YOUR_DB_USER
read -r -s -p 'Database password: ' SPRING_DATASOURCE_PASSWORD
export SPRING_DATASOURCE_PASSWORD
```

配置文件中的演示密码不应沿用到正式环境，也不要将真实凭证提交到仓库。

### 4. 启动后端

在项目根目录执行：

```bash
mvn spring-boot:run
```

也可在 IDE 中运行 `com.SpringbootSchemaApplication`。

打包与运行：

```bash
mvn clean package
java -jar target/springboot76xoigpg-0.0.1-SNAPSHOT.jar
```

### 5. 访问仓库自带页面

仓库已包含两套前端的 `dist`。`InterceptorConfig` 将 `classpath:/admin/` 和 `classpath:/front/` 注册为静态资源目录，按当前目录结构可访问：

| 入口 | 地址 |
| --- | --- |
| 志愿者门户 | `http://localhost:8080/springboot76xoigpg/front/dist/index.html` |
| 管理后台 | `http://localhost:8080/springboot76xoigpg/admin/dist/index.html` |
| 后端接口根路径 | `http://localhost:8080/springboot76xoigpg` |

以上地址根据静态资源映射推导，尚未进行运行验证。管理员账号请在本地初始化数据的 `users` 表中确认，志愿者可从门户注册。

### 6. 前端开发（可选）

从项目根目录打开两个独立终端。

管理后台：

```bash
cd src/main/resources/admin/admin
npm install
npm run serve
```

门户：

```bash
cd src/main/resources/front/front
npm install
npm run serve
```

| 服务 | 开发地址 |
| --- | --- |
| 管理后台 | `http://localhost:8081` |
| 志愿者门户 | `http://localhost:8082` |

两套 `vue.config.js` 均将 `/springboot76xoigpg` 代理到本地 `8080` 后端。门户的 `src/config/config.js` 还包含绝对地址 `http://localhost:8080/springboot76xoigpg/`；管理端地址配置可查看 `src/utils/base.js` 与 `src/utils/http.js`。远程访问或修改后端地址时，应同步核对这些配置，浏览器中的 `localhost` 指向浏览器所在机器。

修改前端后，在对应目录执行：

```bash
npm run build
```

产物输出到各自的 `dist/`。若使用后端 JAR 提供页面，需要在前端构建后重新执行后端打包。

## 接口约定

接口路径统一带 `/springboot76xoigpg` 前缀，主要资源如下：

| 资源路径 | 说明 |
| --- | --- |
| `/users` | 管理员登录及用户管理 |
| `/zhiyuanzhe` | 志愿者登录、注册及资料 |
| `/zhiyuanzhehuodong` | 志愿活动 |
| `/huodongfenlei` | 活动分类 |
| `/huodongbaoming` | 报名记录 |
| `/huodongqiandao` | 签到记录 |
| `/fankuijianyi` | 反馈建议 |
| `/jifenhuizhang` | 积分徽章 |
| `/jifenduihuan` | 积分兑换 |
| `/news`、`/newstype` | 公告资讯及分类 |
| `/storeup` | 收藏 |
| `/file/upload`、`/file/download` | 文件上传、下载 |

多数业务控制器提供 `/page`、`/list`、`/info/{id}`、`/detail/{id}`、`/save`、`/add`、`/update`、`/delete` 等路径，各模块实际支持的接口与参数请以控制器源码为准。受保护接口需在请求头中传入登录接口返回的 `Token`。

## 已知限制与排查

- **数据库连接失败**：检查 MySQL 是否启动、数据库是否导入，以及账号、地址和端口是否正确。
- **上传路径依赖 Windows 环境**：`FileController.upload` 中存在未注释的 `FileUtils.copyFile`，目标硬编码为 `D:\bishe\springboot76xoigpg\src\main\resources\static\upload`。在其他机器运行前应调整此路径；Linux 下可能产生非预期目录或上传异常。
- **JAR 模式上传需要额外验证**：上传实现使用 `ResourceUtils.getURL("classpath:static")` 定位目录，JAR 内部资源并非普通可写目录。正式使用时应将上传存储改为可配置的外部目录，并验证重启后的文件保留与访问。
- **前端依赖安装失败**：优先检查 Node.js 与 node-sass 兼容性，以及依赖下载和本地原生编译条件。当前仓库未提供 Node.js 版本约束。
- **测试默认跳过**：`pom.xml` 的 Surefire 配置设置了 `skipTests=true`，`mvn clean package` 成功不代表测试已执行。需要运行现有测试时，可使用 `mvn test -DskipTests=false`，并先准备测试所需数据库环境。

## 验证状态

本 README 根据 `pom.xml`、前端 `package.json`、运行配置、控制器、菜单与数据库脚本整理。尚未完成依赖安装、数据库导入、构建及端到端运行验证。

## 许可证

当前仓库未发现独立的 `LICENSE` 文件；使用、分发或商业用途前请向原作者确认授权范围。
