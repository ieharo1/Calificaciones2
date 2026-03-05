FROM php:8.3-fpm-alpine
WORKDIR /var/www/html
COPY php/index.php /var/www/html/index.php
COPY php/www.conf /usr/local/etc/php-fpm.d/www.conf
EXPOSE 9000
CMD ["php-fpm", "-F"]
