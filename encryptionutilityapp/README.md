# JOSE utility

This document explains how the database is set up, how the Oracle user is created, and how Liquibase is configured to manage schema and seed data.

Database: Oracle 
Connection Type: Oracle running inside a container
Schema Management Tool: Liquibase
Migration Style: Liquibase formatted SQL

The Oracle database is running inside a container.

*To access it:*
``podman exec -it oracle bash``

*Then connect to Oracle using SQL*Plus as a SYSDBA user:*
``sqlplus sys/Oracle123@localhost:1521/XEPDB1 as sysdba``



**Creating Application Database User**

The application does NOT use SYS.
A separate user is created for Liquibase and the application.

1 Create User
``CREATE USER jose_user IDENTIFIED BY jose123;``

*jose_user → Application database user
jose123 → Password*

2 Grant Required Permissions
``GRANT CONNECT, RESOURCE TO jose_user;``

*CONNECT → Allows the user to connect to the database
RESOURCE → Allows creating tables, indexes, constraints, etc.*

``ALTER USER jose_user QUOTA UNLIMITED ON USERS;``
*Allows the user to create tables without space restrictions.*



**Liquibase**

Liquibase reads a master changelog which includes individual SQL files.

databaseChangeLog.yml
databaseChangeLog:
- include:
  file: db/changelog/001-initial-migration.sql
- include:
  file: db/changelog/004-initial-seed-data.sql

Migrations

*001-initial-migration.sql*

Creates core tables:

USERS
APPLICATIONS
ENVIRONMENTS
USER_KEYS


*004-initial-seed-data.sql*

Inserts basic test data
Helps with local development and testing