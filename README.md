# Secure CI/CD Pipeline with Jenkins + SonarQube + Trivy

## Tech Stack

- Java 17
- Spring Boot
- Maven
- Docker
- Jenkins
- SonarQube
- Trivy

---

## Build

```bash
cd app

mvn clean package
```

---

## Run

```bash
java -jar target/demo-1.0.jar
```

---

## Docker Build

```bash
docker build -t secure-devsecops-demo .
```

---

## Run Container

```bash
docker run -d -p 8080:8080 secure-devsecops-demo
```

---

## Test

```
http://localhost:8080
```

Response

```
Secure CI/CD DevSecOps Pipeline
```

Health

```
http://localhost:8080/health
```

Response

```
Application is Healthy
```
