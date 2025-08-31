#!/bin/bash

# Start PostgreSQL in background
docker-entrypoint.sh postgres &

# Wait for PostgreSQL to be ready
echo "Waiting for PostgreSQL to start..."
until pg_isready -h localhost -p 5432 -U postgres; do
  sleep 2
done

echo "PostgreSQL is ready!"

# Update Spring Boot config for localhost
export SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/cervision"

# Start Spring Boot application
echo "Starting Spring Boot application..."
java -jar /app/app.jar
