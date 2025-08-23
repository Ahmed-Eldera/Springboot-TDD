FROM mariadb:latest

ENV MARIADB_DATABASE=online_store

COPY dump.sql /docker-entrypoint-initdb.d/

EXPOSE 3308
