# recruitment-springcloud-vue

![Java](https://img.shields.io/badge/Java-17-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-6DB33F) ![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2026.0.1-6DB33F) ![Gradle](https://img.shields.io/badge/Gradle-8.14.9-02303A)

> A SpringCloud project
> 基于 SpringCloud 的求职招聘系统的设计与实现

仓库现名 `recruitment-springcloud-vue`（原名 `KekeeVueMicroServices`，2027-01-02 更名；本地目录名未改不影响构建）。

## 技术栈（2027-01-02 升级）

| 组件 | 版本 | 说明 |
| --- | --- | --- |
| Java | 17 | Boot 4.2 最低要求 |
| Spring Boot | 4.2.1 | 由 3.5.16 升级 |
| Spring Cloud | 2026.0.1（Paddington） | 对应 Boot 4.2.x，由 2025.0.3 升级；各模块 5.1.1 |
| MyBatis-Plus | 3.5.19（`mybatis-plus-spring-boot4-starter`） | Boot 4 对应 starter，原为 boot3 starter |
| MyBatis / PageHelper / Druid | mybatis-spring-boot-starter 4.1.0 / pagehelper-spring-boot-starter 4.1.1 / druid-spring-boot-4-starter 1.2.28 | 均换 Boot 4 线 |
| Gradle | 8.14.9 | 本仓是 Gradle 工程，不是 Maven |
| MySQL | 8（mysql-connector-j） | 仅 `main-server-provider` 真实 DB 调用需要 |

Boot 4 迁移要点：`spring-boot-starter-web` → `spring-boot-starter-webmvc`；Gateway starter `spring-cloud-starter-gateway` → `spring-cloud-starter-gateway-server-webflux`，配置前缀 `spring.cloud.gateway.*` → `spring.cloud.gateway.server.webflux.*`；无 JDBC starter 的模块不再 exclude `DataSourceAutoConfiguration`（Boot 4 模块化后该类不在 classpath）；JUnit 4 测试迁 JUnit 5；日志目录改 `${LOG_DIR:-./logs/springboot-logback}`（原硬编码绝对路径在 Boot 4 下直接启动失败）。

已移除（更早批次）：Netflix Zuul（→ Spring Cloud Gateway，模块目录名 `spring-cloud-eureka-zuul` 保留未改）、Hystrix（→ Resilience4j）、Ribbon（→ Spring Cloud LoadBalancer）。Eureka Server/Client、Config Server、OpenFeign 在 Spring Cloud 2026.0.1 仍提供（5.1.1），本次全部升级保留，未删模块。

前端 `vue-front` 仍是 Vue 2 / webpack 3，**待迁移 Vue 3**（下一批），本次不迁；后端构建不包含该模块（见 settings.gradle）。`wechat-client` 是微信小程序端，不参与 Gradle 构建。

凭据全部走环境变量：`DB_URL` / `DB_USERNAME` / `DB_PASSWORD` / `ADMIN_USERNAME` / `ADMIN_PASSWORD` / `DRUID_USERNAME` / `DRUID_PASSWORD`，无真实默认值。

## 模块与端口

| 模块 | 端口 | 说明 |
| --- | --- | --- |
| spring-cloud-eureka-server | 723 | 服务注册中心 |
| spring-cloud-config-server | 8888 | 配置中心（Git 后端） |
| spring-cloud-eureka-zuul | 8088 | Spring Cloud Gateway（WebFlux），路由 `/admin/**` → `lb://SPRING-BOOT-SERVER` |
| main-server-provider | 8848 | 招聘业务主服务（MyBatis-Plus + Druid + MySQL） |
| admin-client-custom | 2333 | 管理端（Thymeleaf + Security + OpenFeign） |
| vue-front | - | Vue 2 前端，待迁移，未纳入构建 |
| wechat-client | - | 微信小程序端，未纳入构建 |

## 构建与运行

需要 JDK 17。macOS Homebrew 示例：`export JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home`

```bash
# 编译（含测试代码编译）+ 打包 5 个后端模块
./gradlew compileTestJava bootJar -x test

# 按顺序启动（先 Eureka，其余注册到 http://localhost:723/eureka/）
java -jar spring-cloud-eureka-server/build/libs/spring-cloud-eureka-server-0.0.1-SNAPSHOT.jar
java -jar spring-cloud-config-server/build/libs/spring-cloud-config-server-0.0.1-SNAPSHOT.jar
java -jar spring-cloud-eureka-zuul/build/libs/spring-cloud-eureka-zuul-0.0.1-SNAPSHOT.jar
DB_USERNAME=<user> DB_PASSWORD=<password> java -jar main-server-provider/build/libs/main-server-provider-0.0.1-SNAPSHOT.jar
ADMIN_USERNAME=<user> ADMIN_PASSWORD=<password> java -jar admin-client-custom/build/libs/admin-client-custom-0.0.1-SNAPSHOT.jar
```

冒烟边界（2027-01-02 实测）：Eureka `GET /` 200、`/eureka/apps` 200（3 个实例 UP）；Gateway `GET /` 200；Config 启动成功（根路径 404 为预期）；Admin 启动成功（未登录 401）；main 启动成功（Tomcat 8848，Druid 懒连接），但真实 DB 接口需可用 MySQL 8 与 `springboot-vue` 库，未在无库环境验证。集成测试（`@SpringBootTest` contextLoads / Mapper 测试）同样需 MySQL/Eureka，未纳入本次绿灯范围，仅验证测试代码可编译。

## 分支说明

| 分支 | 说明 |
| --- | --- |
| master | 主分支；2027-01-02 前为 Java 17 / Boot 3.5.16 / Cloud 2025.0.3 |
| feat/upgrade-boot42 | Boot 4.2.1 / Cloud 2026.0.1 升级分支，验证后合并回 master |

## 最近维护记录

- 2027-01-02：Boot 3.5.16 → 4.2.1、Spring Cloud 2025.0.3 → 2026.0.1、MyBatis-Plus 换 boot4 starter 3.5.19、Gateway starter 与配置前缀改名、JUnit 4 → 5、日志路径去硬编码；5 模块 compileTestJava + bootJar 绿，Eureka/Gateway/Config/Admin/main 均启动冒烟（main 真实 DB 调用待 MySQL 环境）。Vue 2 前端待迁移。
- 2026-12-28：Java 17 / Boot 3.5.16 / Cloud 2025.0.3，移除 Zuul/Hystrix/Ribbon，凭据改环境变量。

## 数据模型（原始设计）

用户: 用户名,登录密码,姓名,性别,出生日期,学生照片,学历,联系电话,邮箱,家庭地址,简历文件,实名认证资料,审核状态,注册时间



企业: 企业用户名,登录密码,信用级别,企业名称,工商注册号,营业执照,公司性质,公司规模,公司行业,联系人,联系电话,公司介绍,公司地址,审核状态



职位类别: 职位类型id,职位类别名称,职位类别描述



职位: 职位id,职位类别,职位名称,职位描述,工作薪酬,招聘人数,学历要求,有效期限,工作区域,工作地址,浏览次数,发布企业,发布时间



简历投递: 投递id,应聘职位,应聘人,投递时间,处理时间,处理状态,通知信息,工作评价



兼职记录: 记录id,标题,内容,记录人,记录时间



留言: 留言id,留言标题,留言内容,留言人,留言时间,管理回复,回复时间



新闻公告: 公告id,标题,公告内容,发布时间



友情链接: 记录id,网站名称,网站Logo,网站地址
