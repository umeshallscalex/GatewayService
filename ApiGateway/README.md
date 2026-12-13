# API Gateway

Spring Cloud Gateway routes requests to the two backend applications:

| Gateway path | Backend |
| --- | --- |
| `/api/orders/**` | OrderService at `http://localhost:8087/orders/**` |
| `/api/employees/**` | EmployeeService at `http://localhost:8086/EmployeeService/**` |

Start OrderService, EmployeeService, then run `mvn spring-boot:run` from this
directory. The gateway listens on port 8084. For example, the employee service's
`/getEmpDetails` endpoint is available through
`http://localhost:8084/EmployeeService/getEmpDetails`.

Set `ORDER_SERVICE_URL`, `EMPLOYEE_SERVICE_URL`, or `SERVER_PORT` to override
the default backend addresses or gateway port. The employee service's existing
port and `/EmployeeService` context path are used by default.

To build and run the gateway with both backend services using Docker Compose,
run `docker compose up --build` from this directory. The gateway is available at
`http://localhost:8084`; stop the services with `docker compose down`. The
OrderService loads its AWS settings from `../OrderService/.env`. Compose also
starts PostgreSQL for EmployeeService and waits for it to be ready before
starting that service. The database password defaults to `postgres` for local
development; set `EMPLOYEE_DB_PASSWORD` in the environment before starting
Compose to use a different password.
