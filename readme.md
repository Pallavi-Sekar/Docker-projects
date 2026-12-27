# 🐳 Docker Projects

A hands-on collection of projects exploring Docker and containerization, built from scratch to understand how Docker works internally and how it is used in real-world applications.

Each project focuses on a specific Docker concept, progressing from basic containerization to production-level deployments.

## 📚 Projects

| #   | Project                                                     | Concepts Covered                                    | Status       |
| --- | ----------------------------------------------------------- | --------------------------------------------------- | ------------ |
| 01  | [Hello World HTML with Nginx](./01-hello-world-html-nginx/) | Dockerfile, Images, Containers, Nginx, Port Mapping | ✅ Completed |

## 📁 Repository Structure

```text
docker-projects/
│
├── 01-hello-world-html-nginx/
│   ├── index.html
│   └── Dockerfile
│
└── README.md
```

## 🚀 Project 01: Hello World HTML with Nginx

**Objective:** Build a simple HTML webpage and serve it using Nginx inside a Docker container.

**Technologies:** HTML5, Docker, Nginx, Alpine Linux.

### Run the Project

```bash
cd 01-hello-world-html-nginx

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

## 🎯 Learning Roadmap

- [x] First HTML application inside Docker
- [ ] Docker architecture and internals
- [ ] Docker networking
- [ ] Docker volumes and persistent storage
- [ ] Docker Compose
- [ ] Containerizing Java applications
- [ ] Containerizing Python applications
- [ ] Full-stack application containerization
- [ ] Multi-stage builds
- [ ] Docker security and optimization
- [ ] Production-ready deployments

## 💡 Goal

Understand Docker beyond commands by building practical projects, experimenting with configurations, debugging issues, and learning what happens behind the scenes.

**Learn → Build → Break → Debug → Understand.**

## 👩‍💻 Author

**Pallavi Sekar**

Building practical projects to strengthen my software engineering and DevOps skills.
