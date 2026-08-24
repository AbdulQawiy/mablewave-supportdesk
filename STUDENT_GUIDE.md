# Mablewave SupportDesk — Student Guide

## Live application

Open: https://mablewave-api-production.up.railway.app

Use **Presentation accounts** on the login page to select a role and automatically fill its credentials.

| Role | Email | Password | Main responsibilities |
|---|---|---|---|
| Customer | `customer@mablewave.demo` | `Customer@2026` | Create tickets, view Acme Finance tickets, reply, and confirm resolutions |
| Support Agent | `agent@mablewave.demo` | `Agent@2026` | Review the queue, assign tickets, start work, reply, and resolve tickets |
| Support Manager | `manager@mablewave.demo` | `Manager@2026` | Manage tickets and clients, inspect the team, and export reports |
| Administrator | `admin@mablewave.demo` | `Admin@2026` | Manage tickets, clients, users, configuration, and audit records |

## How the system works

1. A user signs in with one of the role-specific demonstration accounts.
2. The navigation and protected pages change according to the selected role.
3. A customer or staff member creates a ticket by choosing the affected system, category, and priority and describing the problem.
4. A support agent assigns the ticket, changes it to **In progress**, communicates through public replies or internal notes, and marks it **Resolved**.
5. The customer can confirm a resolved ticket and move it to **Closed**.
6. Managers monitor team workload and service reports. Administrators manage configuration and audit information.
7. Ticket, client, assignment, status, and comment operations use the Spring Boot REST API and PostgreSQL database hosted on Railway.

## Important demonstration note

The login screen enforces four different classroom credentials and role-based frontend routes. It is a demonstration login, not production security: the project does not yet issue backend sessions or JWT tokens. Real deployment would require Spring Security, hashed passwords, authenticated API requests, and server-side authorization checks.

Selected file attachments currently demonstrate file selection and metadata only; binary file storage is not configured.
