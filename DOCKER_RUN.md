# Ejecutar el proyecto con Docker Compose

Requisitos:
- Docker y Docker Compose (v2).
- Estar en la raíz del proyecto (la carpeta que contiene `docker-compose.yml`).

1) Construir y levantar todos los servicios (postgres, back, front):

```bash
# desde la raíz del proyecto
docker compose build
docker compose up -d
```

2) Comprobar estado y logs:

```bash
# ver estado
docker compose ps

# logs en tiempo real
docker compose logs -f back
docker compose logs -f front
docker compose logs -f postgres
```

3) Parar y limpiar:

```bash
docker compose down
```

Puertos expuestos (host:container):
- Postgres: `5433:5432`
- Back: `6789:6789`
- Front: `9876:9876`

Notas:
- El servicio `back` recibe la URL de la base de datos vía la variable `SPRING_DATASOURCE_URL` configurada en `docker-compose.yml` (apunta al servicio `postgres`).
- Si prefieres correr sin Docker, puedes arrancar los tres servicios en terminales separados: 1) levantar Postgres (por Docker), 2) desde `back/` ejecutar `./mvnw spring-boot:run`, 3) desde `front/` ejecutar `./mvnw spring-boot:run`.
- Para forzar reconstrucción de imágenes:

```bash
docker compose build --no-cache
```
