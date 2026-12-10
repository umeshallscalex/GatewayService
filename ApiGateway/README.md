# API Gateway

Spring Cloud Gateway routes requests to the two backend applications:

| Gateway path | Backend |
| --- | --- |
| `/api/orders/**` | OrderService at `http://localhost:8087/orders/**` |
| `/api/employees/**` | EmployeeService at `http://localhost:8086/EmployeeService/**` |

Start OrderService, EmployeeService, then run `mvn spring-boot:run` from this
directory. The gateway listens on port 8080. For example, the employee service's
`/getEmpDetails` endpoint is available through
`http://localhost:8080/api/employees/getEmpDetails`.

Set `ORDER_SERVICE_URL`, `EMPLOYEE_SERVICE_URL`, or `SERVER_PORT` to override
the default backend addresses or gateway port. The employee service's existing
port and `/EmployeeService` context path are used by default.
