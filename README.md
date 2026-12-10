# Franchise API

API REST reactiva para administrar franquicias, sucursales y productos, con persistencia en PostgreSQL.

## Stack tecnológico

- Java 21 y Gradle Wrapper.
- Spring Boot 4.2.0 con Spring WebFlux.
- Spring Data R2DBC para acceso reactivo a PostgreSQL.
- Flyway para migraciones.
- PostgreSQL 16 en el entorno local.
- Docker multi-stage y Docker Compose.
- Terraform con el provider comunitario `kislerdm/neon` para aprovisionar recursos en Neon.


## Arquitectura

El código bajo `src/main/java/com/devpfan/franchise` aplica una separación de responsabilidades inspirada en Arquitectura Limpia / Hexagonal:

- `domain`: modelos, excepciones y puertos de entrada y salida.
- `application/usecase`: casos de uso que coordinan las reglas de negocio.
- `infrastructure`: controladores WebFlux y DTOs, configuración, y adaptadores R2DBC con entidades, repositorios y mappers.

Los controladores y casos de uso usan `Mono` y `Flux`; el flujo de aplicación no bloquea la ejecución reactiva. PostgreSQL aplica unicidad global para el nombre de franquicia y unicidad compuesta para sucursales dentro de una franquicia y productos dentro de una sucursal.

La consulta de máximo stock devuelve un producto por sucursal. Si varios productos empatan, elige el de menor `productId`, y ordena los resultados por sucursal. La respuesta identifica el producto y la sucursal a la que pertenece.

El manejador global traduce errores de validación a `400 Bad Request`, recursos inexistentes a `404 Not Found` y conflictos de unicidad/integridad a `409 Conflict`.

## Despliegue en la nube

Base URL de producción: <https://franchise-api-ym15.onrender.com>.

En el plan gratuito de Render, después de un período de inactividad la primera petición puede tardar aproximadamente **30–50 segundos** mientras la aplicación vuelve a iniciar.

## Ejecución local

Requisitos:

- Docker con Docker Compose.
- JDK 21 para ejecutar las pruebas desde el host.

Desde la raíz del proyecto:

```bash
cp .env.example .env
# Ajustar .env si se necesitan otros valores locales.
docker compose up -d --build
```

Compose construye la API, inicia PostgreSQL 16 con un volumen persistente y espera a que el healthcheck de PostgreSQL esté listo antes de arrancar la aplicación. Flyway aplica la migración inicial al iniciar. La API queda disponible en `http://localhost:8080`.

La plantilla `.env.example` contiene valores de desarrollo local. Compose configura el contenedor de la API para conectarse al servicio `postgres` por el puerto interno `5432`; no se debe cambiar ese host a `localhost` dentro del contenedor.

Para ejecutar las pruebas:

```bash
./gradlew test
```

## Infraestructura como código con Terraform

La configuración está en `terraform/` y usa el provider comunitario `kislerdm/neon`. Antes de aplicarla, configura las variables requeridas desde ese directorio:

```bash
cd terraform
export TF_VAR_neon_api_key="<NEON_API_KEY>"
export TF_VAR_org_id="<NEON_ORG_ID>"
export TF_VAR_region_id="aws-us-east-1"
terraform init
terraform plan
terraform apply
```

`TF_VAR_neon_api_key` y `TF_VAR_org_id` son requeridas. `region_id` tiene actualmente un valor predeterminado de `aws-us-east-1`, aunque el ejemplo la establece explícitamente. La configuración crea el proyecto `franchise-api`, su rama principal, la base de datos `franchise_db` y el rol `franchise_user` en PostgreSQL 16.

Terraform muestra como outputs los IDs del proyecto y la rama, además del host, nombre de la base y usuario. No se imprime la contraseña como output. El state local puede contener datos sensibles: no lo subas al repositorio y guárdalo de forma segura. Si ya existe un despliegue, conserva y reutiliza su state antes de ejecutar `terraform apply` desde otra máquina.

## API y ejemplos cURL

Los ejemplos usan `BASE_URL` para alternar entre local y producción. Los IDs deben reemplazarse por los devueltos en las respuestas de creación o por IDs existentes:

```bash
# Local:
BASE_URL="http://localhost:8080"

# Para producción, usar en su lugar:
# BASE_URL="https://franchise-api-ym15.onrender.com"

FRANCHISE_ID=1
BRANCH_ID=1
PRODUCT_ID=1
```

Los nombres son únicos en sus ámbitos respectivos. Si vuelves a ejecutar una creación con un nombre existente, la API responde `409 Conflict`.

### Endpoints principales

#### Crear franquicia

`POST /api/v1/franchises` — `201 Created`

```bash
curl -i -X POST "$BASE_URL/api/v1/franchises" \
  -H 'Content-Type: application/json' \
  -d '{"name":"Franquicia Demo"}'
```

#### Agregar una sucursal a una franquicia

`POST /api/v1/franchises/{franchiseId}/branches` — `201 Created`

```bash
curl -i -X POST "$BASE_URL/api/v1/franchises/$FRANCHISE_ID/branches" \
  -H 'Content-Type: application/json' \
  -d '{"name":"Sucursal Centro"}'
```

#### Agregar un producto a una sucursal

`POST /api/v1/branches/{branchId}/products` — `201 Created`

```bash
curl -i -X POST "$BASE_URL/api/v1/branches/$BRANCH_ID/products" \
  -H 'Content-Type: application/json' \
  -d '{"name":"Producto Demo","stock":25}'
```

#### Modificar el stock de un producto

`PATCH /api/v1/products/{productId}/stock` — `200 OK`

```bash
curl -i -X PATCH "$BASE_URL/api/v1/products/$PRODUCT_ID/stock" \
  -H 'Content-Type: application/json' \
  -d '{"stock":40}'
```

#### Consultar el producto con mayor stock por sucursal

`GET /api/v1/franchises/{franchiseId}/max-stock-products` — `200 OK`

```bash
curl -i "$BASE_URL/api/v1/franchises/$FRANCHISE_ID/max-stock-products"
```

Cada elemento de la respuesta incluye `productId`, `productName`, `stock`, `branchId` y `branchName`. Una sucursal sin productos no aparece en el listado.

#### Eliminar un producto de una sucursal

`DELETE /api/v1/branches/{branchId}/products/{productId}` — `204 No Content`

```bash
curl -i -X DELETE "$BASE_URL/api/v1/branches/$BRANCH_ID/products/$PRODUCT_ID"
```

### Endpoints adicionales: actualización de nombres

#### Actualizar el nombre de una franquicia

`PATCH /api/v1/franchises/{franchiseId}/name` — `200 OK`

```bash
curl -i -X PATCH "$BASE_URL/api/v1/franchises/$FRANCHISE_ID/name" \
  -H 'Content-Type: application/json' \
  -d '{"name":"Franquicia Actualizada"}'
```

#### Actualizar el nombre de una sucursal

`PATCH /api/v1/branches/{branchId}/name` — `200 OK`

```bash
curl -i -X PATCH "$BASE_URL/api/v1/branches/$BRANCH_ID/name" \
  -H 'Content-Type: application/json' \
  -d '{"name":"Sucursal Actualizada"}'
```

#### Actualizar el nombre de un producto

`PATCH /api/v1/products/{productId}/name` — `200 OK`

```bash
curl -i -X PATCH "$BASE_URL/api/v1/products/$PRODUCT_ID/name" \
  -H 'Content-Type: application/json' \
  -d '{"name":"Producto Actualizado"}'
```
