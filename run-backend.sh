#!/bin/bash

# TenderTrack Backend - Run with Supabase

set -a
source .env 2>/dev/null || echo "⚠️  .env file not found. Set environment variables manually."
set +a

# Support Supabase URI format: postgresql://user:pass@host:port/db
# Spring is configured with DB_USER/DB_PASSWORD separately and expects DB_URL without embedded credentials.
if [[ "${DB_URL:-}" =~ ^postgresql://([^:/@]+):([^@]+)@(.+)$ ]]; then
    if [ -z "${DB_USER:-}" ]; then
        export DB_USER="${BASH_REMATCH[1]}"
    fi
    if [ -z "${DB_PASSWORD:-}" ]; then
        export DB_PASSWORD="${BASH_REMATCH[2]}"
    fi
    export DB_URL="postgresql://${BASH_REMATCH[3]}"
fi

export JAVA_HOME=$(/usr/libexec/java_home -v 21)
export PATH="$JAVA_HOME/bin:$PATH"

echo "🚀 Starting TenderTrack Backend"
echo "📊 Profile: ${SPRING_PROFILES_ACTIVE:-dev}"
echo "🔗 Database: ${DB_URL:0:50}..."
echo ""

cd "$(dirname "$0")/backend"

if [ "$SPRING_PROFILES_ACTIVE" = "prod" ]; then
    echo "🔒 Running in PRODUCTION mode with Supabase"
    mvn spring-boot:run \
        -Dspring-boot.run.arguments="--spring.profiles.active=prod"
else
    echo "🧪 Running in DEVELOPMENT mode with H2"
    mvn spring-boot:run
fi

