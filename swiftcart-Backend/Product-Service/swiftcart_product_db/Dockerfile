# Use official PostgreSQL image
FROM postgres:15

# Environment variables for DB
ENV POSTGRES_DB=swiftcart-product-db
ENV POSTGRES_USER=postgres
ENV POSTGRES_PASSWORD=password

# Copy initialization SQL file
COPY init.sql /docker-entrypoint-initdb.d/

# Expose default PostgreSQL port
EXPOSE 5432

# Enable pgcrypto for UUID generation
# This will run after the database is created
RUN echo "CREATE EXTENSION IF NOT EXISTS pgcrypto;" > /docker-entrypoint-initdb.d/enable_pgcrypto.sql
