# GoBuddy / Ailebo API 说明书

本文档基于本地运行实例 `http://localhost:18080/v3/api-docs`（抓取时间：2026-03-14）整理。

## 1. 基本信息

1. 服务名：`GoBuddy管理平台`
2. 版本：`1.0.0`
3. 服务地址：`http://localhost:18080`
4. Swagger UI：`http://localhost:18080/swagger-ui/index.html#/`
5. OpenAPI JSON：`http://localhost:18080/v3/api-docs`
6. 统计（当前快照）：
   - 路径数量（paths）：`419`
   - 操作数量（operations）：`427`
   - `admin-api`：`371`
   - `app-api`：`47`

---

## 2. 鉴权与通用规范

## 2.1 鉴权方式

OpenAPI 安全定义：

- 类型：`apiKey`
- Header 名：`Authorization`
- 位置：`header`

前端实际发送格式（admin/user 两端一致）：

```http
Authorization: Bearer <accessToken>
```

## 2.2 路由前缀

1. 管理后台接口：`/admin-api/**`
2. 用户端接口：`/app-api/**`

## 2.3 通用响应结构

绝大多数接口遵循：

```json
{
  "code": 200,
  "data": {},
  "msg": "操作成功"
}
```

常见约定：

1. `code = 200`：成功
2. `code = 401`：未认证或 token 失效
3. 业务失败：`code != 200`，`msg` 提供错误原因

实际示例（登录失败）：

```json
{"code":1004003000,"data":null,"msg":"登录失败，账号密码不正确"}
```

---

## 3. 关键 API 分组

以下是项目中最常用、最需要先掌握的分组。

## 3.1 认证相关

### 管理后台认证（`管理后台 - 认证`）

1. `POST /admin-api/system/auth/login`
2. `POST /admin-api/system/auth/logout`
3. `POST /admin-api/system/auth/refresh-token`
4. `GET /admin-api/system/auth/get-permission-info`
5. `POST /admin-api/system/auth/register`
6. `POST /admin-api/system/auth/reset-password`
7. `POST /admin-api/system/auth/send-sms-code`
8. `POST /admin-api/system/auth/sms-login`
9. `POST /admin-api/system/auth/social-login`
10. `GET /admin-api/system/auth/social-auth-redirect`

### 用户端认证（`用户 APP - 认证`）

1. `POST /app-api/member/auth/name-login`
2. `POST /app-api/member/auth/logout`
3. `POST /app-api/member/auth/refresh-token`

说明：

1. 当前用户端是“姓名 + 密码”登录（`name-login`）。
2. 手机号登录接口在代码中已注释，不是当前启用路径。

## 3.2 会员相关

### 管理端会员（`管理后台 - 会员用户`）

1. `GET /admin-api/member/user/page`
2. `GET /admin-api/member/user/get`
3. `POST /admin-api/member/user/create`
4. `PUT /admin-api/member/user/update`
5. `PUT /admin-api/member/user/update-level`
6. `PUT /admin-api/member/user/update-point`
7. `POST /admin-api/member/user/import`
8. `GET /admin-api/member/user/get-import-template`

## 3.3 Ailebo 业务域（机器人 / 智能体）

### 用户端机器人（`用户 App - 机器人`）

1. `GET /app-api/ailebo/robot/info`
2. `POST /app-api/ailebo/robot/bind`
3. `POST /app-api/ailebo/robot/unbind`
4. `POST /app-api/ailebo/robot/get-info-by-device-id`

### 用户端智能体（`用户 App - 智能体`）

1. `GET /app-api/ailebo/agent/page`
2. `GET /app-api/ailebo/agent/get`
3. `GET /app-api/ailebo/agent/get-tutorial`
4. `POST /app-api/ailebo/agent/create`
5. `POST /app-api/ailebo/agent/duplicate`
6. `PUT /app-api/ailebo/agent/update`
7. `PUT /app-api/ailebo/agent/enable`
8. `DELETE /app-api/ailebo/agent/delete`
9. `POST /app-api/ailebo/agent/get-agent-by-device-id`

### 管理端机器人（`管理后台 - 机器人`）

1. `GET /admin-api/ailebo/robot/page`
2. `GET /admin-api/ailebo/robot/get`
3. `POST /admin-api/ailebo/robot/create`
4. `PUT /admin-api/ailebo/robot/update`
5. `DELETE /admin-api/ailebo/robot/delete`
6. `DELETE /admin-api/ailebo/robot/delete-list`
7. `GET /admin-api/ailebo/robot/export-excel`
8. `POST /admin-api/ailebo/robot/import`

### 管理端智能体（`管理后台 - 智能体`）

1. `GET /admin-api/ailebo/agent/page`
2. `GET /admin-api/ailebo/agent/get`
3. `POST /admin-api/ailebo/agent/create`
4. `PUT /admin-api/ailebo/agent/update`
5. `DELETE /admin-api/ailebo/agent/delete`
6. `DELETE /admin-api/ailebo/agent/delete-list`
7. `GET /admin-api/ailebo/agent/export-excel`

---

## 4. 调用示例

## 4.1 用户端登录（name-login）

```bash
curl -X POST "http://localhost:18080/app-api/member/auth/name-login" \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Evan\",\"password\":\"你的密码\"}"
```

## 4.2 使用 Token 访问受保护接口

```bash
curl -X GET "http://localhost:18080/app-api/ailebo/agent/page?pageNo=1&pageSize=10" \
  -H "Authorization: Bearer <accessToken>"
```

## 4.3 刷新 Token（用户端）

```bash
curl -X POST "http://localhost:18080/app-api/member/auth/refresh-token?refreshToken=<refreshToken>"
```

---

## 5. 前端对接约定（本项目）

1. 管理端：`VITE_API_URL=/admin-api`
2. 用户端：`VITE_API_URL=/app-api`
3. Base URL 由 `VITE_BASE_URL` 决定（本地建议指向当前后端端口）
4. axios 自动注入 `Authorization: Bearer <token>`

---

## 6. 文档维护方式

当后端接口有变更，建议按下面步骤更新本说明书：

1. 启动后端服务
2. 拉取最新 OpenAPI：

```powershell
Invoke-WebRequest -UseBasicParsing http://localhost:18080/v3/api-docs -OutFile .\openapi.json
```

3. 在 Swagger UI 中按 Tag 对照检查新增/删除接口
4. 更新本文件中的“关键 API 分组”和示例

---

## 7. 补充说明

1. 本文档是“项目 API 说明书（学习与联调用）”，不是逐字段穷尽手册。
2. 字段级定义（请求体 schema、枚举、示例）以 Swagger 为准。
3. 如果要做对外开放文档，建议在此文件基础上再拆成：
   - 管理端 API 文档
   - 用户端 API 文档
   - Ailebo 业务域 API 文档

