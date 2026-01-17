# Use official Postgres image as base
FROM postgres:15

# Metadata
LABEL maintainer="yourxharsh19" \
      description="PostgreSQL image for SwiftCart User Authentication Service"

# Environment variables (can be overridden from compose or CLI)
ENV POSTGRES_DB=user_auth_db
ENV POSTGRES_USER=postgres
ENV POSTGRES_PASSWORD=postgres

# Copy the initialization script into the container
COPY init.sql /docker-entrypoint-initdb.d/

# Expose Postgres default portcd
EXPOSE 5432
