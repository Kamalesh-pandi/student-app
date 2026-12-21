# Dockerized Java Application

## Project Overview

This project demonstrates how to build, package, and deploy a Java Spring Boot application using Maven and Docker.

The application provides REST APIs to retrieve student information. Maven is used to build the Java application into a JAR file, and Docker is used to package the application into a container for easy deployment and portability.

## Technologies Used

- Java 21
- Spring Boot
- Maven
- Docker
- Ubuntu Linux
- Docker Hub
- Git & GitHub

## Project Architecture

```text
Java Source Code
       |
       v
     Maven
       |
       v
    JAR File
       |
       v
   Dockerfile
       |
       v
   Docker Image
       |
       v
 Docker Container
       |
       v
  Running Application
       |
       v
   Browser / REST API
```

## Project Structure

```text
student-app/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/devops/studentapp/
│       │       ├── StudentAppApplication.java
│       │       └── StudentController.java
│       │
│       └── resources/
│           └── application.properties
│
├── target/
│   └── student-app-1.0.0.jar
│
├── Dockerfile
├── pom.xml
└── README.md
```

## Prerequisites

Install the following software:

- Java JDK 21
- Apache Maven
- Docker Engine or Docker Desktop
- Ubuntu Linux / WSL 2
- Git

Verify installations:

```bash
java -version
mvn -version
docker --version
git --version
```

## Step 1: Clone the Repository

```bash
git clone https://github.com/Kamalesh-pandi/student-app.git

cd student-app
```

## Step 2: Build the Application Using Maven

```bash
mvn clean package
```

This command compiles the Java source code, runs tests, and generates the JAR file inside the target directory.

## Step 3: Run the Java Application

```bash
java -jar target/student-app-1.0.0.jar
```

Access the application:

```text
http://localhost:8080/
```

## Step 4: Create Docker Image

Build the Docker image:

```bash
docker build -t student-app:v1 .
```

Check available Docker images:

```bash
docker images
```

## Step 5: Run Docker Container

```bash
docker run -d \
  -p 8080:8080 \
  --name student-container \
  student-app:v1
```

Check running containers:

```bash
docker ps
```

## Step 6: Access the Application

Open your browser:

```text
http://localhost:8080/
```

Student API:

```text
http://localhost:8080/api/students
```

## Step 7: Docker Container Management

View running containers:

```bash
docker ps
```

View container logs:

```bash
docker logs student-container
```

Stop container:

```bash
docker stop student-container
```

Start container:

```bash
docker start student-container
```

Remove container:

```bash
docker rm -f student-container
```

## Step 8: Push Docker Image to Docker Hub

Login to Docker Hub:

```bash
docker login
```

Tag the Docker image:

```bash
docker tag student-app:v1 kamaleshpandi/student-app:v1
```

Push the image:

```bash
docker push kamaleshpandi/student-app:v1
```

Pull the image:

```bash
docker pull kamaleshpandi/student-app:v1
```

Run the pulled image:

```bash
docker run -d -p 8080:8080 kamaleshpandi/student-app:v1
```

## Key DevOps Concepts Learned

- Java application packaging using Maven.
- Maven build automation.
- Dockerfile creation.
- Docker image building.
- Docker container deployment.
- Port mapping and container networking.
- Docker container management.
- Application log monitoring.
- Docker Hub image publishing.
- Linux-based application deployment.

## Future Enhancements

- Implement CI/CD using Jenkins or GitHub Actions.
- Automate Docker image builds.
- Deploy the application on AWS.
- Implement container orchestration using Kubernetes.
- Add application monitoring and logging.

## Author

Kamaleshpandi

GitHub: https://github.com/Kamalesh-pandi

## License

This project is created for educational and DevOps learning purposes.
