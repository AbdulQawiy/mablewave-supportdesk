# Mablewave SupportDesk frontend

## Run for development

Start the Spring Boot API on port 8080, then:

```bash
npm install
npm run dev
```

Open `http://localhost:5173`. API calls are proxied to Spring Boot.

## Build for deployment

```bash
npm run build
```

The production files are written to `src/main/resources/static`, so the normal Spring Boot package contains the frontend and can be deployed as one application.

## Presentation accounts

All accounts use password `password`:

- `customer@mablewave.demo`
- `agent@mablewave.demo`
- `manager@mablewave.demo`
- `admin@mablewave.demo`

These accounts use a frontend demonstration session because the supplied backend has no authentication/token endpoint. Replace this layer with Spring Security before exposing the application publicly.
