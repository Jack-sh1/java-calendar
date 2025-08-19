# Java 日历应用

这是一个基于 Spring Boot 的日历应用，将原来的 Vue.js + TypeScript 项目转换为 Java Web 应用。

## 技术栈

- **Spring Boot 3.2.0** - Java Web 框架
- **Thymeleaf** - 模板引擎
- **Maven** - 依赖管理
- **Tailwind CSS** - CSS 框架
- **Java 17** - 编程语言

## 项目结构

```
java-calendar/
├── pom.xml                                    # Maven 配置文件
├── src/main/java/com/example/calendar/
│   ├── CalendarApplication.java               # 主应用程序类
│   ├── controller/
│   │   └── CalendarController.java            # 控制器
│   ├── service/
│   │   └── CalendarService.java               # 服务层
│   └── model/
│       ├── CalendarData.java                  # 日历数据模型
│       ├── HistoryEvent.java                  # 历史事件模型
│       ├── LunarInfo.java                     # 农历信息模型
│       └── FortuneInfo.java                   # 运势信息模型
├── src/main/resources/
│   ├── application.yml                        # 应用配置
│   └── templates/
│       └── calendar.html                      # Thymeleaf 模板
└── README.md                                  # 说明文档
```

## 功能特性

1. **日历显示** - 显示当前日期、星期和农历信息
2. **运势信息** - 包含彭祖百忌、冲煞、吉神凶神、宜忌等信息
3. **历史事件** - 展示历史上的这一天发生的重要事件
4. **响应式设计** - 适配手机端显示
5. **RESTful API** - 支持通过参数查询特定日期

## 运行方式

### 前提条件
- Java 17 或更高版本
- Maven 3.6 或更高版本

### 运行步骤

1. **进入项目目录**
   ```bash
   cd java-calendar
   ```

2. **编译项目**
   ```bash
   mvn clean compile
   ```

3. **运行应用**
   ```bash
   mvn spring-boot:run
   ```

4. **访问应用**
   打开浏览器访问：http://localhost:8080

### 其他运行方式

**打包运行**
```bash
mvn clean package
java -jar target/calendar-app-1.0.0.jar
```

**IDE 运行**
- 导入项目到 IntelliJ IDEA 或 Eclipse
- 运行 `CalendarApplication.java` 主类

## API 接口

- `GET /` - 显示当前日期的日历
- `GET /calendar` - 显示当前日期的日历
- `GET /calendar?date=2025-08-19` - 显示指定日期的日历

## 主要类说明

### CalendarController
处理 HTTP 请求，负责路由和视图渲染。

### CalendarService
业务逻辑层，提供日历数据的获取和处理。

### 数据模型类
- `CalendarData` - 日历主数据模型
- `HistoryEvent` - 历史事件数据模型
- `LunarInfo` - 农历信息数据模型
- `FortuneInfo` - 运势信息数据模型

### Thymeleaf 模板
使用 Thymeleaf 模板引擎渲染 HTML，结合 Tailwind CSS 实现响应式设计。

## 开发说明

这个 Java 版本完全复制了原 Vue.js 版本的功能和 UI 设计，包括：
- 相同的视觉效果和布局
- 相同的数据结构和内容
- 相同的响应式设计
- 相同的颜色主题和动画效果

主要区别在于技术实现：
- 前端：从 Vue.js + TSX 改为 Thymeleaf + HTML
- 后端：从 Node.js 改为 Spring Boot
- 构建工具：从 Vite 改为 Maven
- 样式：从 UnoCSS 改为 Tailwind CSS CDN