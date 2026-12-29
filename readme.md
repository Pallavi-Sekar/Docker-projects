# 🐳 Docker Projects

A hands-on collection of projects exploring Docker and containerization, built from scratch to understand how Docker works internally and how it is used in real-world applications.

Each project focuses on a specific Docker concept, progressing from basic containerization to production-level deployments.

## 📚 Projects

| #  | Project                                                  | Concepts Covered                                    | Status      |
| -- | -------------------------------------------------------- | --------------------------------------------------- | ----------- |
| 01 | [Hello World HTML with Nginx](./docker-hello-world/)     | Dockerfile, Images, Containers, Nginx, Port Mapping | ✅ Completed |
| 02 | [Weather App with Java and Nginx](./docker-weather-app/) | Docker Compose, Networking, Java, Reverse Proxy     | ✅ Completed |

## 📁 Repository Structure

```text
docker-projects/
│
├── docker-hello-world/
│   ├── index.html
│   └── Dockerfile
│
├── docker-weather-app/
│   ├── frontend/
│   │   ├── index.html
│   │   ├── style.css
│   │   ├── nginx.conf
│   │   └── Dockerfile
│   ├── backend/
│   │   ├── WeatherServer.java
│   │   └── Dockerfile
│   ├── docker-compose.yml
│   └── README.md
│
└── README.md
```

## 🚀 Project 01: Hello World HTML with Nginx

**Objective:** Build a simple HTML webpage and serve it using Nginx inside a Docker container.

**Technologies:** HTML5, Docker, Nginx, Alpine Linux.

### Run the Project

```bash
cd docker-hello-world

# Build Docker image
docker build -t hello-pallavi .

# Run Docker container
docker run -d -p 8080:80 --name hello-pallavi hello-pallavi
```

Open your browser:

http://localhost:8080

Expected output:

**Hi This is Pallavi Welcome!**

### Docker Concepts Learned

- Writing a Dockerfile
- Pulling a base image from Docker Hub
- Copying application files into an image
- Building a Docker image
- Creating and running a container
- Mapping container ports to host ports
- Serving static HTML using Nginx

## 🌦️ Project 02: Weather App with Java and Nginx

**Objective:** Build a full-stack weather application with separate frontend and backend containers, and run them together using Docker Compose.

**Technologies:** HTML5, CSS, JavaScript, Java 17, Nginx, Docker, Docker Compose, Alpine Linux, Open-Meteo API.

### How It Works

1. The `weather-frontend` container serves the webpage using Nginx.
2. When you search for a city, Nginx forwards the `/api/` request to the `weather-backend` container using its Compose service name, `backend`.
3. The Java backend looks up the city's coordinates and fetches the current weather from the Open-Meteo API.
4. The backend returns the result as JSON, and the frontend displays it.

### Run the Project

Both projects use port 8080, so stop the Project 01 container first if it is still running:

```bash
docker stop hello-pallavi
```

Then start the weather app:

```bash
cd docker-weather-app

# Build images and start both containers
docker compose up -d --build

# Check running containers
docker ps

# View container logs
docker compose logs -f

# Stop and remove the containers
docker compose down
```

Open your browser:

http://localhost:8080

Enter a city such as **Halifax** and click **Get Weather**.

Expected output:

**The city and country, current temperature, feels-like temperature, humidity, wind speed, and weather code.**

You can also test the backend directly:

http://localhost:3000/api/weather?city=Halifax

### Docker Concepts Learned

- Containerizing a Java application
- Compiling Java code inside a Docker image with `RUN`
- Starting an application with `CMD`
- Defining multiple services in `docker-compose.yml`
- Building and running multiple containers with one command
- Communication between containers over the default Docker Compose network
- Using service names for container-to-container communication
- Controlling startup order with `depends_on`
- Using Nginx as a reverse proxy
- Viewing logs and stopping services with Docker Compose

## 🎯 Learning Roadmap

- [x] First HTML application inside Docker
- [ ] Docker architecture and internals
- [x] Docker networking
- [ ] Docker volumes and persistent storage
- [x] Docker Compose
- [x] Containerizing Java applications
- [ ] Containerizing Python applications
- [x] Full-stack application containerization
- [ ] Multi-stage builds
- [ ] Docker security and optimization
- [ ] Production-ready deployments

## 💡 Goal

Understand Docker beyond commands by building practical projects, experimenting with configurations, debugging issues, and learning what happens behind the scenes.

**Learn → Build → Break → Debug → Understand.**

## 👩‍💻 Author

**Pallavi Sekar**

Building practical projects to strengthen my software engineering and DevOps skills.
