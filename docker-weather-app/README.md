# Weather App

Two Docker containers:

- Frontend: HTML, CSS, JavaScript, and Nginx on http://localhost:8080
- Backend: Java on http://localhost:3000

Enter a city and click **Get Weather**. The frontend calls the Java backend. The backend looks up the city with Open-Meteo, fetches the current weather, and returns the result.

## Run

```bash
docker compose up --build
```

Open http://localhost:8080 and search for Halifax.

Backend only:

```bash
http://localhost:3000/api/weather?city=Halifax
```

## Useful commands

```bash
docker ps
docker compose logs -f
docker compose down
```
