# Cervision Docker Deployment Guide

## Docker Hub Configuration

### 🔑 Credentials
- **Username**: `rasul22`
- **Password**: `cervision2025!`
- **Repository**: `rasul22/cervision`

### 🐳 Available Images
- `rasul22/cervision:latest` - Latest production version
- `rasul22/cervision:v2` - Version 2 (current stable)
- `rasul22/cervision:tagname` - Previous version
- `rasul22/cervision-with-db:v1` - All-in-one with PostgreSQL

## 🚀 Deployment Options

### 1. Production Deployment
```bash
# Pull latest images
docker-compose -f docker-compose.prod.yml pull

# Start production services
docker-compose -f docker-compose.prod.yml up -d

# Check status
docker-compose -f docker-compose.prod.yml ps
```

### 2. Development Deployment
```bash
# Start development services
docker-compose -f docker-compose.dev.yml up -d

# Check logs
docker-compose -f docker-compose.dev.yml logs -f
```

### 3. Standard Deployment
```bash
# Set environment variables
export IMAGE_TAG=v2
export IMAGE=rasul22/cervision:v2

# Start services
docker-compose up -d
```

### 4. All-in-One Deployment (Single Container)
```bash
# Pull and run single container with everything
docker run -d \\
  -p 80:80 \\
  -p 443:443 \\
  -p 5432:5432 \\
  --name cervision-complete \\
  rasul22/cervision-with-db:v1
```

## 🔧 Configuration

### Environment Variables
```bash
# Required for all deployments
POSTGRES_DB=cervision
POSTGRES_USER=postgres  
POSTGRES_PASSWORD=cervisionC2025

# Spring Boot settings
SPRING_PROFILES_ACTIVE=prod
JAVA_TOOL_OPTIONS=-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0 -XX:+ExitOnOutOfMemoryError
```

### Docker Hub Login
```bash
docker login docker.io
Username: rasul22
Password: baki.yasamal
```

### Pushing New Versions
```bash
# Build new image
docker build -t rasul22/cervision:v3 .

# Push to Docker Hub
docker push rasul22/cervision:v3

# Update latest tag
docker tag rasul22/cervision:v3 rasul22/cervision:latest
docker push rasul22/cervision:latest
```

## 🌐 Service URLs

### Production
- **Main App**: https://cervision.az
- **Health Check**: https://cervision.az/actuator/health
- **Swagger UI**: https://cervision.az/swagger-ui.html
- **API Docs**: https://cervision.az/v3/api-docs

### Development
- **Main App**: http://localhost
- **Direct App**: http://localhost:8080
- **Health Check**: http://localhost/actuator/health
- **Swagger UI**: http://localhost/swagger-ui.html
- **Database Admin**: http://localhost:8081 (Adminer)
- **PostgreSQL**: localhost:5432

## 📦 Services Overview

### Production Stack (`docker-compose.prod.yml`)
- **App**: `rasul22/cervision:latest`
- **Database**: `postgres:15-alpine`
- **Reverse Proxy**: `nginx:1.27-alpine`
- **Monitoring**: `containrrr/watchtower`
- **SSL**: Let's Encrypt certificates

### Development Stack (`docker-compose.dev.yml`)
- **App**: `rasul22/cervision:v2`
- **Database**: `postgres:15-alpine`
- **Reverse Proxy**: `nginx:1.27-alpine`
- **DB Admin**: `adminer:4.8.1`
- **Debug**: Enhanced logging enabled

## 🔍 Monitoring & Logs

### View Logs
```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f app

# With timestamps
docker-compose logs -f -t app
```

### Health Checks
```bash
# Check health status
curl http://localhost/actuator/health

# Check all container health
docker ps --format "table {{.Names}}\\t{{.Status}}"
```

## 🛠️ Maintenance

### Update Images
```bash
# Pull latest images
docker-compose pull

# Recreate containers with new images
docker-compose up -d --force-recreate
```

### Database Backup
```bash
# Backup database
docker exec cervision-db-prod pg_dump -U postgres cervision > backup.sql

# Restore database
cat backup.sql | docker exec -i cervision-db-prod psql -U postgres cervision
```

### Clean Up
```bash
# Stop all services
docker-compose down

# Remove volumes (⚠️ This will delete data!)
docker-compose down -v

# Clean up unused images
docker system prune -a
```

## 🔒 Security Notes

1. **Change Default Passwords** in production
2. **Use SSL certificates** for HTTPS
3. **Firewall Configuration** - Only expose necessary ports
4. **Regular Updates** - Keep images updated
5. **Backup Database** regularly
6. **Monitor Logs** for suspicious activity

## 🐛 Troubleshooting

### Common Issues
1. **Port Already in Use**: Stop conflicting services
2. **Database Connection Failed**: Check PostgreSQL container health
3. **SSL Certificate Issues**: Verify Let's Encrypt certificates
4. **Image Pull Errors**: Check Docker Hub credentials

### Debug Commands
```bash
# Check container status
docker ps -a

# Check logs for errors
docker-compose logs app | grep ERROR

# Enter container shell
docker exec -it cervision-app-prod /bin/sh

# Test database connection
docker exec -it cervision-db-prod psql -U postgres cervision
```

## 📞 Support

For deployment issues, check:
1. Container logs: `docker-compose logs -f`
2. Health endpoints: `curl http://localhost/actuator/health`
3. Database connectivity: `docker exec -it cervision-db-prod pg_isready`
4. Nginx configuration: `docker exec cervision-nginx nginx -t`
