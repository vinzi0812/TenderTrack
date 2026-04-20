# TenderTrack Backend - Supabase Setup Guide

## Supabase Connection Setup

### 1. Get Supabase Connection Details

1. Go to [Supabase Dashboard](https://supabase.com/dashboard)
2. Select your project
3. Click **Settings** → **Database**
4. Under "Connection String", select **URI** (PostgreSQL)
5. Copy the connection string

The format will be:
```
postgresql://[user]:[password]@[host]:[port]/[database]
```

### 2. Environment Variables for Production

Create a `.env` file in the project root or set these environment variables:

```bash
# Database Configuration (Supabase)
export DB_URL="postgresql://postgres.[project-id]:[password]@aws-0-[region].pooler.supabase.com:6543/postgres"
export DB_USER="postgres"
export DB_PASSWORD="your_supabase_password"

# JWT Configuration
export JWT_SECRET="your_super_secret_jwt_key_change_in_production"

# CORS Configuration
export CORS_ALLOWED_ORIGINS="https://yourdomain.com,https://www.yourdomain.com"
```

### 3. Replace Supabase Credentials

Edit your connection string carefully:
- **[user]**: Usually `postgres.[project-id]`
- **[password]**: Your Supabase database password
- **[host]**: `aws-0-[region].pooler.supabase.com` (use pooler for better connection management)
- **[port]**: `6543` (for connection pooler) or `5432` (direct connection)
- **[database]**: `postgres` (default)

### 4. Enable SSL Connection (Recommended)

Add to the connection string:
```
?sslmode=require
```

Full URL example:
```
postgresql://postgres.abc123:password@aws-0-us-east-1.pooler.supabase.com:6543/postgres?sslmode=require
```

## Liquibase Database Migrations

### How It Works

Liquibase tracks all database changes in YAML files under `db/changelog/changes/`. Each changeset is versioned and tracked in the `databasechangelog` table.

### Files Structure

```
src/main/resources/db/changelog/
├── db.changelog-master.yaml          # Main changelog (includes all changes)
└── changes/
    ├── 001-initial-schema.yaml       # Initial schema creation
    ├── 002-add-column-xyz.yaml       # Future migrations
    └── ...
```

### Creating New Migrations

1. Create a new YAML file: `db/changelog/changes/002-your-change.yaml`
2. Add your changeset:

```yaml
databaseChangeLog:
  - changeSet:
      id: 2-add-user-table
      author: YourName
      changes:
        - createTable:
            tableName: users
            columns:
              - column:
                  name: id
                  type: BIGSERIAL
                  constraints:
                    primaryKey: true
              - column:
                  name: email
                  type: VARCHAR(255)
                  constraints:
                    nullable: false
                    unique: true
```

3. Restart the application - Liquibase will automatically run new changesets

### Running Migrations on Startup

The application automatically runs Liquibase migrations on startup:
```properties
spring.liquibase.enabled=true
spring.liquibase.change-log=classpath:db/changelog/db.changelog-master.yaml
```

### View Migration History

Run this SQL query on Supabase:
```sql
SELECT * FROM databasechangelog ORDER BY orderexecuted DESC;
```

## Running Backend with Supabase

### Development (H2 Database)
```bash
cd backend
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
export PATH="$JAVA_HOME/bin:$PATH"
mvn spring-boot:run
# Uses application.properties (H2 in-memory)
# Swagger UI: http://localhost:8081/api/swagger-ui.html
```

### Production (Supabase)
```bash
cd backend
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
export PATH="$JAVA_HOME/bin:$PATH"
export DB_URL="postgresql://postgres.xxx:[password]@aws-0-us-east-1.pooler.supabase.com:6543/postgres?sslmode=require"
export DB_USER="postgres"
export DB_PASSWORD="your_password"
export JWT_SECRET="your_jwt_secret"
export CORS_ALLOWED_ORIGINS="https://yourdomain.com"

mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=prod"
```

## Connection Pooling Notes

- **Pooler (Port 6543)**: Recommended for serverless/microservices. Better for many short-lived connections.
- **Direct (Port 5432)**: Better for applications with persistent connections.

For most applications, use the **pooler** to avoid connection exhaustion.

## Security Best Practices

1. ✅ Never commit `.env` files or passwords to git
2. ✅ Use environment variables for sensitive data
3. ✅ Enable SSL/TLS connections (`?sslmode=require`)
4. ✅ Regularly rotate database passwords
5. ✅ Use Supabase Row Level Security (RLS) for additional security
6. ✅ Disable Swagger UI in production (`springdoc.swagger-ui.enabled=false`)

## Troubleshooting

### Connection Refused
- Check Supabase project is active
- Verify IP allowlist (Supabase Settings → Database → IP Allowlist)
- Ensure correct port: 6543 (pooler) vs 5432 (direct)

### Liquibase Lock Table Issue
If migrations get stuck, clear the lock:
```sql
DELETE FROM databasechangeloglock;
```

### SSL Certificate Errors
Add to connection string:
```
?sslmode=require&sslcert=/path/to/cert
```


