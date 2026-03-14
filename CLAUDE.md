# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Ailebo (爱乐博) is an enterprise-level full-stack application for robot device management and AI agent configuration. Based on ruoyi-vue-pro framework.

**Tech Stack:**
- **Backend**: Java 8, Spring Boot 2.7.18, MyBatis-Plus, Spring Security
- **Frontend Admin**: Vue 3, Vite 5, Element Plus, TypeScript, pnpm
- **Frontend User**: Vue 3, Vite 5, Element Plus, TypeScript, pnpm
- **Database**: MySQL (with multi-datasource support for PostgreSQL, Oracle, DM8, Kingbase)
- **Cache**: Redis + Redisson
- **MQ**: RocketMQ / RabbitMQ / Kafka

## Build & Run Commands

### Backend (ailebo-server)

```bash
# Build all modules
cd ailebo-server
mvn clean install -DskipTests

# Run tests
mvn test

# Run single test class
mvn test -Dtest=ClassName

# Run single test method
mvn test -Dtest=ClassName#methodName

# Start application (default port: 8080)
# Run YudaoServerApplication.java via IDE, or:
mvn spring-boot:run -pl yudao-server
```

### Frontend Admin UI (ailebo-admin-ui)

```bash
cd ailebo-admin-ui
pnpm install           # Install dependencies
pnpm dev               # Development server (local env)
pnpm dev-server        # Development server (dev env)
pnpm ts:check          # TypeScript type check
pnpm build:local       # Build for local
pnpm build:prod        # Build for production
pnpm lint:eslint       # Lint and fix
pnpm lint:format       # Format with Prettier
```

### Frontend User UI (ailebo-user-ui)

```bash
cd ailebo-user-ui
pnpm install           # Install dependencies
pnpm dev               # Development server
pnpm build:prod        # Build for production
pnpm type-check        # TypeScript type check
```

## Architecture

### Backend Module Structure

```
ailebo-server/
├── yudao-dependencies/       # BOM - dependency version management
├── yudao-framework/          # Core framework starters
│   ├── yudao-common/         # Shared utilities, pojo, enums
│   ├── yudao-spring-boot-starter-mybatis/    # MyBatis-Plus + multi-datasource
│   ├── yudao-spring-boot-starter-redis/      # Redis + Redisson
│   ├── yudao-spring-boot-starter-security/   # Spring Security + JWT
│   ├── yudao-spring-boot-starter-web/        # Web MVC + exception handling
│   ├── yudao-spring-boot-starter-websocket/  # WebSocket support
│   ├── yudao-spring-boot-starter-excel/      # EasyExcel integration
│   ├── yudao-spring-boot-starter-job/        # Quartz scheduler
│   ├── yudao-spring-boot-starter-mq/         # Message queue abstraction
│   ├── yudao-spring-boot-starter-biz-tenant/ # Multi-tenant support
│   └── ...
├── yudao-server/             # Main application entry point
├── yudao-module-system/      # User, role, menu, department, permission
├── yudao-module-infra/       # Codegen, file, job, logger, cache
├── yudao-module-member/      # Member level, points, check-in
└── yudao-module-ailebo/      # Business: firmware, robot, agent
```

### Layered Architecture (per module)

Each business module follows standard three-layer pattern:
- **Controller** (`controller/admin/`, `controller/app/`) - REST API endpoints
  - `admin/` - Admin backend APIs (requires admin auth)
  - `app/` - User-facing APIs (requires user auth)
- **Service** (`service/`) - Business logic
- **DAL** (`dal/mysql/`, `dal/dataobject/`) - Data access layer
  - `*Mapper.java` - MyBatis mappers extending `BaseMapperX`
  - `*DO.java` - Data objects with `@TableName`

### API Conventions

- Response wrapper: `CommonResult<T>` with `code`, `data`, `msg`
- Pagination: `PageParam` for request, `PageResult<T>` for response
- Permission: `@PreAuthorize("@ss.hasPermission('xxx')")`
- Admin APIs: `/admin-api/` prefix
- App APIs: `/app-api/` prefix

### Key Framework Utilities

- `BaseMapperX` - Enhanced mapper with pagination, batch insert
- `LambdaQueryWrapperX` - Extended query wrapper with time range support
- `ServiceExceptionUtil` - Throw business exceptions with error codes
- `@DictFormat` - Dictionary translation for Excel/VO

### Frontend Structure (ailebo-admin-ui)

```
src/
├── api/              # API request modules (per business domain)
├── views/            # Vue page components
├── components/       # Shared components
├── hooks/            # Composables
├── store/            # Pinia stores
├── router/           # Vue Router config
├── utils/            # Utilities
└── types/            # TypeScript types
```

## Configuration

- Main config: `yudao-server/src/main/resources/application.yaml`
- Environment profiles: `application-local.yaml`, `application-dev.yaml`, `application-prod.yaml`
- Active profile: `spring.profiles.active` (default: local)
- Base package: `cn.iocoder.yudao`

## API Documentation

- Swagger UI: `http://localhost:8080/swagger-ui`
- API Docs: `http://localhost:8080/v3/api-docs`
