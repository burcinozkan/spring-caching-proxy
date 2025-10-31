# Caching Proxy Server

A lightweight **Spring Boot + Redis** project that acts as a caching proxy layer between clients and public APIs.

##  Features
- Fetches data from public APIs and caches responses
- Uses **Redis** for in-memory caching with TTL (time-to-live)
- Returns `X-Cache: HIT` / `MISS` headers
- Built with **Spring Boot 3**, **RestTemplate**, and **Lettuce Redis client**

##  Tech Stack
- Java 17  
- Spring Boot 3  
- Redis  
- Docker  
- Maven

##  Architecture
**Client → ProxyController → ProxyService → CacheService (Redis) → DummyJSON API**

##  Run Locally
```bash
docker run -d --name redis-cache -p 6379:6379 redis
```

# Start Spring Boot app
```bash
mvn spring-boot:run
```
## Then visit:
```bash
http://localhost:8080/products
```

## Response headers:
```bash
X-Cache: MISS → fetched from API
X-Cache: HIT → served from Redis
```
