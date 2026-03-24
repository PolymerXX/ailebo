# Ailebo 项目学习指南

这份文档面向“刚把项目跑起来，准备开始读代码”的同学。

## 1. 项目是什么

这是一个前后端分离的全栈项目，分成三块：

1. `ailebo-server`：后端（Java Spring Boot，多模块 Maven 工程）
2. `ailebo-admin-ui`：管理端前端（Vue3 + Vite）
3. `ailebo-user-ui`：用户端前端（Vue3 + Vite）

运行依赖：

1. MySQL（业务数据）
2. Redis（缓存、部分会话/验证码等）

---

## 2. 后端模块怎么读

后端目录：`ailebo-server`

建议按下面顺序理解：

1. `yudao-server`
   - 启动入口模块
   - `YudaoServerApplication` 是应用启动类
2. `yudao-framework`
   - 通用框架能力（安全、MyBatis、Redis、MQ、WebSocket 等）
3. `yudao-module-system`
   - 系统管理能力（用户、角色、菜单、权限、OAuth2）
4. `yudao-module-member`
   - 会员能力（用户端登录、会员信息）
5. `yudao-module-ailebo`
   - 项目业务域（机器人、固件、Agent 等）
6. `yudao-module-infra`
   - 基础设施（任务、文件、代码生成、日志）

### 常见后端代码层次

每个业务模块通常是这三层：

1. `controller`：接口层（接收请求）
2. `service`：业务层（核心逻辑）
3. `dal`：数据层（Mapper / DO）

---

## 3. 前端怎么读

### 3.1 管理端（`ailebo-admin-ui`）

1. `src/views`：页面
2. `src/api`：接口封装
3. `src/router`：路由
4. `src/store`：状态管理

### 3.2 用户端（`ailebo-user-ui`）

结构与 admin 类似：`views / api / router / store`

用户端主要调 `/app-api/**`，管理端主要调 `/admin-api/**`。

---

## 4. 本地启动流程（你当前环境）

## 4.1 启动依赖

```powershell
docker start ailebo-mysql ailebo-redis
```

若首次启动，需要先 `docker run` 创建容器并导入 SQL。

## 4.2 启动后端

```powershell
cd z:\Forehead\server-code\server-code\ailebo-server
conda run -n lebot mvn spring-boot:run -pl yudao-server -Dspring-boot.run.arguments=--server.port=18080
```

## 4.3 启动前端

管理端：

```powershell
cd z:\Forehead\server-code\server-code\ailebo-admin-ui
pnpm dev
```

用户端：

```powershell
cd z:\Forehead\server-code\server-code\ailebo-user-ui
pnpm dev -- --port 81
```

## 4.4 常用访问地址

1. 后端 Swagger：`http://localhost:18080/swagger-ui`
2. 管理端：`http://localhost:80`
3. 用户端：`http://localhost:81`

---

## 5. 一条请求如何走（以用户端登录为例）

1. 用户端页面：`ailebo-user-ui/src/views/Login/index.vue`
2. 调用 API 封装：`ailebo-user-ui/src/api/auth/index.ts`
3. 请求后端：`POST /app-api/member/auth/name-login`
4. 后端控制器：`AppAuthController`
5. 业务逻辑：`MemberAuthServiceImpl#nameLogin`
6. 查表：`member_user`
7. 密码校验成功后签发 token，前端存储 token 并跳转

---

## 6. 你最常改的地方

1. 新增用户端页面：`ailebo-user-ui/src/views`
2. 新增管理端页面：`ailebo-admin-ui/src/views`
3. 新增接口：后端对应模块 `controller + service + mapper`
4. 新增前端请求：`src/api/*`
5. 修改本地接口地址：`.env.local`

---

## 7. 常见问题速查

1. 登录报“系统异常”
   - 先检查前端 `.env.local` 的 `VITE_BASE_URL` 是否指向正在运行的后端端口
2. 用户端登录失败
   - 检查是会员账号，不是管理员账号
   - 检查会员状态是否启用、密码是否正确
3. 后端启动失败
   - 大概率是 MySQL/Redis 未启动或连接配置错误
4. 前端白屏/接口 404
   - 检查 `VITE_BASE_URL + VITE_API_URL` 是否正确拼接

---

## 8. 推荐学习顺序

1. 跑通登录（你已经完成）
2. 从一个页面出发，串联 `view -> api -> controller -> service -> mapper`
3. 理解 `member` 与 `ailebo` 两个业务模块
4. 最后再回头看 `framework` 公共能力

这样学习效率最高，不会一上来被框架细节淹没。

