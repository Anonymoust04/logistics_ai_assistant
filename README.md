# Logistics AI Assistant (Work In Progress)

## Methods to Setup the Application 
- Local environment
- Docker container

## Local Setup (Bash)
```bash
./mvmw spring-boot-run
```

## Docker Setup Guidelines
```bash 
./mvmw package 
docker build -t logistics_ai_assistant . 
docker run -p 8080:8080 logistics_ai_assistant
```