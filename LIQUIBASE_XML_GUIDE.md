# Liquibase XML Changelog Guide

## Adding New Migrations (XML Format)

### Directory Structure
```
src/main/resources/db/changelog/
├── db.changelog-master.xml          # Master file (includes all changes)
└── changes/
    ├── 001-initial-schema.xml       # Initial schema
    ├── 002-add-users-table.xml      # Your new migration
    └── ...
```

### Step 1: Create New XML Changelog File

Create `db/changelog/changes/002-add-users-table.xml`:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<databaseChangeLog
        xmlns="http://www.liquibase.org/xml/ns/dbchangelog"
        xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
        xsi:schemaLocation="http://www.liquibase.org/xml/ns/dbchangelog
        http://www.liquibase.org/xml/ns/dbchangelog/dbchangelog-4.24.xsd">

    <changeSet id="2-add-users-table" author="YourName">
        <createTable tableName="users">
            <column name="id" type="BIGSERIAL">
                <constraints primaryKey="true"/>
            </column>
            <column name="email" type="VARCHAR(255)">
                <constraints nullable="false" unique="true"/>
            </column>
            <column name="password" type="VARCHAR(255)">
                <constraints nullable="false"/>
            </column>
            <column name="created_at" type="TIMESTAMP" defaultValueComputed="CURRENT_TIMESTAMP"/>
        </createTable>
    </changeSet>

</databaseChangeLog>
```

### Step 2: Add to Master Changelog

Add this line to `db/changelog/db.changelog-master.xml`:

```xml
<include file="db/changelog/changes/002-add-users-table.xml" relativeToChangelogFile="true"/>
```

### Step 3: Restart Backend

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
export PATH="$JAVA_HOME/bin:$PATH"
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=prod"
```

Liquibase will automatically run the new changeset.

## Common XML Operations

### Create Table
```xml
<createTable tableName="users">
    <column name="id" type="BIGSERIAL">
        <constraints primaryKey="true"/>
    </column>
    <column name="email" type="VARCHAR(255)">
        <constraints nullable="false" unique="true"/>
    </column>
</createTable>
```

### Add Column
```xml
<addColumn tableName="users">
    <column name="phone" type="VARCHAR(20)"/>
</addColumn>
```

### Add Index
```xml
<createIndex indexName="idx_user_email" tableName="users">
    <column name="email"/>
</createIndex>
```

### Drop Table
```xml
<dropTable tableName="users"/>
```

### Add Foreign Key
```xml
<addForeignKeyConstraint
        baseColumnNames="user_id"
        baseTableName="orders"
        constraintName="fk_orders_users"
        referencedColumnNames="id"
        referencedTableName="users"
        onDelete="CASCADE"/>
```

### Modify Column
```xml
<modifyDataType 
        columnName="amount" 
        newDataType="NUMERIC(12,2)" 
        tableName="orders"/>
```

### Drop Column
```xml
<dropColumn 
        columnName="old_field" 
        tableName="users"/>
```

### Rename Column
```xml
<renameColumn 
        columnName="old_name" 
        newColumnName="new_name" 
        tableName="users"/>
```

## Rollback (if needed)

Mark a changeset as rollback:
```xml
<changeSet id="1-create-users" author="YourName">
    <createTable tableName="users">
        ...
    </createTable>
    <rollback>
        <dropTable tableName="users"/>
    </rollback>
</changeSet>
```

## View Migration History on Supabase

```sql
SELECT id, author, dateexecuted, orderexecuted, exectype, description 
FROM databasechangelog 
ORDER BY orderexecuted DESC;
```

## Best Practices

✅ **DO:**
- One logical change per changeset
- Descriptive IDs: `001-create-users`, `002-add-email-unique`
- Include rollback definitions
- Test migrations on dev before prod
- Use consistent author names

❌ **DON'T:**
- Modify old changesets (they've already run)
- Include multiple unrelated changes
- Use vague IDs like `001-change`
- Change changeset IDs after they've run

## Your Current Changesets

1. **001-initial-schema.xml** - Creates tender and tender_item tables with indexes and constraints

