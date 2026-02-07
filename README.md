# BANK Girokonto Recreation

This project is a recreation of the BANK Girokonto page using **Apache Wicket 9**. It aims to faithfully reproduce the user interface and logic of the original BANK application process.

## Features

- Built with Apache Wicket 9.
- Responsive design following BANK's aesthetic.
- Includes several steps of the application process:
    - `HomePage`: Starting point of the application.
    - `PersonalDataPage`: Form for entering personal information.
    - `BasePage`: Shared layout and components.

## Prerequisites

- **Java 17** or higher.
- **Maven 3.6** or higher.

## How to Run

To run the application locally, use the following command:

```bash
mvn jetty:run
```

Once the server has started, you can access the application at:
[http://localhost:8080/](http://localhost:8080/)

## Project Structure

- `src/main/java`: Contains the Wicket components and application logic.
- `src/main/webapp`: Contains static resources and configuration files.
- `pom.xml`: Project configuration and dependencies.
