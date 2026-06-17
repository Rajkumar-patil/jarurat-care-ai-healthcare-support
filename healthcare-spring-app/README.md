# Jarurat Care AI Healthcare Support Web App

A colorful and attractive **Spring Boot mini healthcare support web app** created for the **Full Stack Developer (AI-Enabled) Internship Assignment**.

## Project Overview
This app helps a healthcare NGO collect patient support requests, volunteer registrations and donor details. It includes an AI-style rule-based assistant that suggests how the NGO should route the case based on role, support category, urgency and message keywords.

## Tech Stack
- Java 17
- Spring Boot
- Spring MVC
- Thymeleaf
- Spring Data JPA
- H2 Database
- HTML, CSS, JavaScript

## Main Features
- Attractive responsive landing page
- Patient / volunteer / donor registration form
- Support category selection
- Urgency level selection
- Form validation
- Auto-response after submission
- AI-style support routing suggestion
- Interactive FAQ chatbot demo
- Admin dashboard to view all submitted requests
- H2 in-memory database

## AI / Automation Feature
The app includes a rule-based AI support assistant that analyzes user input and routes requests into categories such as:
- Cancer care support
- Blood support
- Medicine help
- Appointment guidance
- Emergency support
- Volunteer onboarding

This helps an NGO prioritize cases faster and reduce manual work.

## NGO Use Case
Jarurat Care or any healthcare NGO can use this app to:
- Collect healthcare support requests in one place
- Register volunteers and donors
- Identify urgent/emergency cases
- Route requests to the correct support team
- Improve response time using automation

## How to Run Locally

```bash
mvn spring-boot:run
```

Open:

```text
http://localhost:8080
```

Admin dashboard:

```text
http://localhost:8080/admin
```

H2 Database Console:

```text
http://localhost:8080/h2-console
```

JDBC URL:

```text
jdbc:h2:mem:healthcaredb
```

Username:

```text
sa
```

Password: leave blank.

## Deployment
This Spring Boot project can be deployed on Render, Railway, Koyeb or any Java hosting platform.

## Assignment Submission
- GitHub Repository Link: Add your GitHub repo link here
- Live Hosted Link: Add your deployed Render/Railway link here
