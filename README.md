# Calificaciones2 - LEMP (Nginx + PHP-FPM + MariaDB)

Configuracion clasica Linux de aplicaciones web en stack LEMP.

## Arquitectura

- `nginx`: servidor web y enrutamiento.
- `php-fpm`: ejecucion de backend PHP.
- `db`: MariaDB para persistencia.

## Levantar

```bash
docker compose up -d --build
```

Abrir: `http://localhost:8090`

## Variables

- `NGINX_PORT`
- `DB_NAME`
- `DB_USER`
- `DB_PASSWORD`
- `DB_ROOT_PASSWORD`

## Valor para perfil

- Dominio de stack LEMP de servidor Linux.
- Separacion limpia web/runtime/database en contenedores.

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
