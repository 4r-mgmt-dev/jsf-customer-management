# Customer-Management

## Overview

A small **practise-project** using basic *Jakarta Faces* and *JavaScript* to generate a **login system** and
some xhtml-pages with forms to generate **customers** and bind them to an H2-database table.
Edit, delete and search functions are included.

## (Java)-Structure

- **Customer.java** Uses JPA to create a table called customers and bind them to this class. Defines the attributes and constraints.
- **CustomerBean.java** Manages the current customer (with a request-scope) and a list of all customers using Jakarta Faces. Can also redirect the user and save the current id to the session.
- **CustomerDAO.java** A stateless EJB that manages how the table gets accessed and edited. Ensures persistence and rollbacks.
- **CustomerLogin.java** A (session-scoped) bean to handle the login and logout logic. Saves the current user and contains a user-map for authentication (for simplicity).
- **LoginEndpoint.java** A REST-endpoint using JAX-RS. It receives the http-request for the login and sends a response.


## Web-Components

- **index.xhtml** Starting page with an empty div for the login.
- **LoginJS.js** Attaches to a div and creates the login fields. Sends the login-data (JSON) to the REST-endpoint and receives the http-response using fetch-API. Redirects the user on successful login.
- **customer-page.xhtml** Contains a form to add a customer, a search-function and a list of all customers with edit and delete buttons.
- **customer-form.xhtml** Access directly to create a new customer or use the edit button on **customer-page** to be redirected here to edit an existing customer.
- **layout.xhtml** Attaches login-details, navigation and a logout button for users who are logged in.

## Quick-Start

This project should be build for local development for WildFly application server with MAVEN as '.war' file:<br/>
*(developed using WildFly 27.0.1)*<br/>
 
- run MAVEN commands in the root folder of the Java project,<br/><br/>
``mvn install -DskipTests``<br/>
- run the project in your WildFly
- open your browser and navigate to: [index.xhtml](http://localhost:8080/customer-management/index.xhtml)
- for this login the example user is: **Name: 'user', Password: 'password'**
