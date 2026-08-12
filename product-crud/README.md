# Product CRUD

A simple Product CRUD JSP application.

## Technology

- Java 8
- Java EE 8
- JSP 2.3
- Servlet 4.0
- JSTL 1.2
- Open Liberty 18.0.0.x
- Gradle 4.1
- WAR
- In-memory storage

## Product fields

- ID
- Name
- Description
- Price

## Build

Make sure Java 8 is being used.

Check:

    java -version

You should see version 1.8.

Build:

    gradlew.bat clean build

WAR:

    build\libs\product-crud-1.0.0.war

## Deploy

Copy the WAR to:

    <LIBERTY_HOME>\wlp\usr\servers\productServer\dropins\

Start the Liberty server.

Application:

    http://localhost:9080/product-crud/

## CRUD

List:

    /products

Create:

    /products?action=new

Edit:

    /products?action=edit&id=1

Delete:

    /products?action=delete&id=1

## Storage

Products are stored in memory.

All products are lost when the application/server restarts.

## Java EE namespace

This application intentionally uses:

    javax.servlet.*

and Java EE 8 APIs.

It does NOT use:

    jakarta.servlet.*

This is intentional for Open Liberty 18.0.0.x / Java EE 8 compatibility.