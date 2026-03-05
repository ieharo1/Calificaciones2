# Stack LEMP Profesional con Nginx, PHP-FPM y MariaDB

Despliegue clásico de servidores Linux para aplicaciones web dinámicas, separando capa web, runtime PHP y motor de base de datos.

## Descripción

Esta arquitectura implementa el patrón LEMP completo en contenedores, ideal para portafolio de administración de servidores.

## ¿Qué hace este proyecto?

- Nginx recibe tráfico HTTP y enruta al runtime PHP-FPM.
- PHP ejecuta lógica backend y consulta base de datos.
- MariaDB persiste información de aplicación.
- Docker Compose orquesta toda la topología.

## Características Principales

| Característica | Descripción |
|---|---|
| Arquitectura LEMP | Nginx + PHP-FPM + MariaDB |
| Separación por capas | Web, app y datos desacoplados |
| Conectividad interna | Red de servicios por nombre (`db`, `php-fpm`) |
| Persistencia | Volumen dedicado para MariaDB |

## Stack Tecnológico

- Nginx 1.27
- PHP 8.3 FPM
- MariaDB 11.4
- Docker / Docker Compose

## Instalación y Uso

### Levantar entorno

```bash
docker compose up -d --build
```

### Probar

- Aplicación: `http://localhost:8090`
- Respuesta esperada: estado del servicio + estado de conexión a base de datos.

## Variables de Entorno

| Variable | Descripción |
|---|---|
| `NGINX_PORT` | Puerto público del servidor web |
| `DB_NAME` | Nombre de base de datos de la app |
| `DB_USER` | Usuario no-root para la aplicación |
| `DB_PASSWORD` | Clave del usuario de aplicación |
| `DB_ROOT_PASSWORD` | Clave root de MariaDB |

## Flujo de Funcionamiento

1. Cliente entra por Nginx (`:8090`).
2. Nginx delega scripts PHP a `php-fpm:9000`.
3. PHP establece conexión PDO contra `db`.
4. MariaDB responde y la app devuelve JSON.

## Estructura del Proyecto

```text
.
├── Dockerfile
├── docker-compose.yml
├── .env
├── php/
│   ├── index.php
│   └── www.conf
└── nginx/
    └── default.conf
```

## Casos de Uso

- Portales PHP empresariales en Linux.
- Migración de apps legacy a contenedores.
- Base para hardening posterior (TLS, WAF, backups, failover).

---

## ‍ Desarrollado por Isaac Esteban Haro Torres

**Ingeniero en Sistemas · Full Stack · Automatización · Data**

-  Email: zackharo1@gmail.com
-  WhatsApp: 098805517
-  GitHub: https://github.com/ieharo1
-  Portafolio: https://ieharo1.github.io/portafolio-isaac.haro/

---

##  Licencia

© 2026 Isaac Esteban Haro Torres - Todos los derechos reservados.
