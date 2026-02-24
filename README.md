# 农产品仓储管理系统

## 项目结构

```
agri-warehouse/
├── Frontend/           # 前端项目
├── Backend/            # 后端项目
└── README.md           # 项目说明文档
```

## 技术栈

### 后端
- Java 17
- Spring Boot 3.2.2
- MyBatis Plus 3.5.5
- MySQL 8.0
- Lombok 1.18.30

### 前端
- Vue 3.2.13
- Vue Router 4.0.3
- Axios 1.6.7
- Element Plus 2.4.4
- ECharts 5.5.0

## 开发环境设置

### 前端开发
1. **使用 VS Code 打开前端项目**：
   - 打开 VS Code
   - 点击「文件」→「打开文件夹」
   - 选择 `Frontend` 目录
   - 点击「选择文件夹」

2. **安装依赖**：
   ```bash
   npm install
   ```

3. **启动开发服务器**：
   ```bash
   npm run serve
   ```

### 后端开发
1. **使用 IntelliJ IDEA 打开后端项目**：
   - 打开 IntelliJ IDEA
   - 点击「文件」→「打开」
   - 选择 `Backend` 目录
   - 点击「确定」
   - 在弹出的「导入项目」对话框中，选择「Maven」
   - 点击「下一步」，然后点击「完成」

2. **配置数据库**：
   - 确保 MySQL 8.0 已安装并运行
   - 创建名为 `warehouse_db` 的数据库
   - 执行 `Backend/src/main/resources/sql/init.sql` 脚本初始化数据库表结构

3. **修改数据库配置**：
   - 打开 `Backend/src/main/resources/application.properties` 文件
   - 修改数据库连接信息（如果需要）

4. **启动后端服务**：
   - 在 IDEA 中，找到 `Backend/src/main/java/com/nongchanpin/warehouse/WarehouseApplication.java` 文件
   - 右键点击该文件，选择「运行 'WarehouseApplication'」

## 部署说明

### 后端部署
1. **构建项目**：
   ```bash
   cd Backend
   mvn clean package
   ```

2. **运行打包后的 JAR 文件**：
   ```bash
   java -jar target/warehouse-management-0.0.1-SNAPSHOT.jar
   ```

### 前端部署
1. **构建项目**：
   ```bash
   cd Frontend
   npm run build
   ```

2. **部署构建产物**：
   - 将 `Frontend/dist` 目录中的文件复制到 Nginx 或其他 Web 服务器的根目录

### 服务器配置

#### Nginx 配置示例

```nginx
server {
    listen 80;
    server_name example.com;

    # 前端静态文件
    location / {
        root /path/to/frontend/dist;
        index index.html;
        try_files $uri $uri/ /index.html;
    }

    # 后端 API 代理
    location /api/ {
        proxy_pass http://localhost:8080/;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
    }
}
```

## 系统功能

- 用户管理
- 产品管理
- 仓库管理
- 供应商管理
- 入库管理
- 出库管理
- 库存管理
- 损耗管理
- 报表管理

## 测试账号

- 用户名：admin
- 密码：123456
