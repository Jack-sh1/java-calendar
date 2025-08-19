# Java Calendar Application

一个基于 Spring Boot 的日历应用，提供农历信息、运势查询和历史事件展示功能。

## 🚀 快速开始

### 在线预览
- **GitHub 仓库**: [点击查看源码](https://github.com/your-username/java-calendar)
- **在线演示**: [点击体验应用](https://your-app.herokuapp.com)

### 本地运行
```bash
# 克隆项目
git clone https://github.com/your-username/java-calendar.git
cd java-calendar

# 运行应用
mvn spring-boot:run

# 访问应用
open http://localhost:8080
```

## 📋 技术栈

- **Spring Boot 3.2.0** - 主框架
- **Thymeleaf** - 模板引擎
- **Maven** - 构建工具
- **Tailwind CSS** - 样式框架
- **Java 17** - 编程语言

## 📁 项目结构

```
src/
├── main/
│   ├── java/com/example/calendar/
│   │   ├── CalendarApplication.java      # 主应用类
│   │   ├── controller/
│   │   │   └── CalendarController.java   # 控制器
│   │   ├── service/
│   │   │   └── CalendarService.java      # 服务层
│   │   └── model/                        # 数据模型
│   │       ├── CalendarData.java
│   │       ├── FortuneInfo.java
│   │       ├── HistoryEvent.java
│   │       └── LunarInfo.java
│   └── resources/
│       ├── templates/
│       │   └── calendar.html             # Thymeleaf 模板
│       └── application.yml               # 配置文件
```

## ✨ 功能特性

- 📅 **日期显示** - 显示当前日期和星期
- 🌙 **农历信息** - 显示农历年月日
- 🔮 **运势查询** - 提供每日运势信息
- 📚 **历史事件** - 展示历史上的今天
- 📱 **响应式设计** - 适配移动端显示

## 🛠 部署指南

### GitHub 上传步骤

1. **创建 GitHub 仓库**
   ```bash
   # 在 GitHub 上创建新仓库 java-calendar
   ```

2. **推送代码**
   ```bash
   git remote add origin https://github.com/your-username/java-calendar.git
   git branch -M main
   git push -u origin main
   ```

### Heroku 部署

1. **安装 Heroku CLI**
   ```bash
   brew install heroku/brew/heroku
   ```

2. **创建 Heroku 应用**
   ```bash
   heroku create your-app-name
   ```

3. **部署应用**
   ```bash
   git push heroku main
   ```

### Docker 部署

1. **创建 Dockerfile**
   ```dockerfile
   FROM openjdk:17-jdk-slim
   COPY target/*.jar app.jar
   EXPOSE 8080
   ENTRYPOINT ["java","-jar","/app.jar"]
   ```

2. **构建和运行**
   ```bash
   mvn clean package
   docker build -t java-calendar .
   docker run -p 8080:8080 java-calendar
   ```

## 🔧 开发环境

### 前提条件
- Java 17 或更高版本
- Maven 3.6 或更高版本

### 启动应用
```bash
mvn spring-boot:run
```

应用将在 `http://localhost:8080` 启动

## 📡 API 端点

- `GET /` - 显示当前日期的日历信息
- `GET /calendar?date=yyyy-MM-dd` - 显示指定日期的日历信息

## 🏗 架构说明

### CalendarController
处理 HTTP 请求，调用服务层获取数据并返回视图。

### CalendarService  
业务逻辑层，负责获取日历数据、农历信息、运势和历史事件。

### 数据模型
- **CalendarData** - 日历数据聚合类
- **LunarInfo** - 农历信息
- **FortuneInfo** - 运势信息  
- **HistoryEvent** - 历史事件

## 📄 许可证

MIT License - 详见 [LICENSE](LICENSE) 文件

## 🤝 贡献

欢迎提交 Issue 和 Pull Request！

## 📞 联系方式

- 作者：Your Name
- 邮箱：your.email@example.com
- GitHub：[@your-username](https://github.com/your-username)