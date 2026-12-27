# KekeeVueMicroServices

![Java](https://img.shields.io/badge/Java-17-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.16-6DB33F) ![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2025.0.3-6DB33F) ![Gradle](https://img.shields.io/badge/Gradle-8.14.9-02303A)

> A SpringCloud project
基于SpringCloud的求职招聘系统的设计与实现

## 技术栈（2026-12-28 升级）

- 后端：Java 17 + Spring Boot 3.5.16 + Spring Cloud 2025.0.3（Eureka / Config / Gateway / OpenFeign + Resilience4j）+ MyBatis-Plus 3.5.19 + MySQL 8（mysql-connector-j）+ Gradle 8.14.9
- 已移除：Netflix Zuul（→ Spring Cloud Gateway）、Hystrix（→ Resilience4j）、Ribbon（→ Spring Cloud LoadBalancer）
- 前端 `vue-front` 仍是 Vue 2 / webpack 3，Vue 3 迁移为下一批；后端构建暂不包含该模块（见 settings.gradle）
- 凭据全部走环境变量：`DB_URL` / `DB_USERNAME` / `DB_PASSWORD` / `ADMIN_USERNAME` / `ADMIN_PASSWORD` / `DRUID_USERNAME` / `DRUID_PASSWORD`，无默认值

## 构建

```bash
./gradlew :main-server-provider:compileJava :admin-client-custom:compileJava \
  :spring-cloud-eureka-server:compileJava :spring-cloud-config-server:compileJava \
  :spring-cloud-eureka-zuul:compileJava
```



用户: 用户名,登录密码,姓名,性别,出生日期,学生照片,学历,联系电话,邮箱,家庭地址,简历文件,实名认证资料,审核状态,注册时间



企业: 企业用户名,登录密码,信用级别,企业名称,工商注册号,营业执照,公司性质,公司规模,公司行业,联系人,联系电话,公司介绍,公司地址,审核状态



职位类别: 职位类型id,职位类别名称,职位类别描述



职位: 职位id,职位类别,职位名称,职位描述,工作薪酬,招聘人数,学历要求,有效期限,工作区域,工作地址,浏览次数,发布企业,发布时间



简历投递: 投递id,应聘职位,应聘人,投递时间,处理时间,处理状态,通知信息,工作评价



兼职记录: 记录id,标题,内容,记录人,记录时间



留言: 留言id,留言标题,留言内容,留言人,留言时间,管理回复,回复时间



新闻公告: 公告id,标题,公告内容,发布时间



友情链接: 记录id,网站名称,网站Logo,网站地址
