# Solution: Employee Management REST API

## API Endpoints

### 1. Get All Employees
```
GET /api/v1/employee
Returns: List<Employee> (JSON array of all employees)
```

### 2. Get Employee by UUID
```
GET /api/v1/employee/{uuid}
Path Variable: uuid (Employee's unique identifier)
Returns: Employee (JSON object) or 404 Not Found
```

### 3. Create New Employee
```
POST /api/v1/employee
Request Body: EmployeeRequest JSON object with fields:
  - firstName: String
  - lastName: String
  - email: String
  - age: Integer
  - salary: Integer
  - jobTitle: String
  - contractHireDate: Instant (ISO-8601 format)
Returns: Employee (JSON object with generated UUID)
```

## Running the Application

```bash
# Clean build and compile
./gradlew clean build

# Start the Spring Boot application
./gradlew :api:bootRun

# Application runs on http://localhost:8080
```

## Testing the API

### Using a Browser
```
http://localhost:8080/api/v1/employee
```

### Using cURL
```bash
# Get all employees
curl http://localhost:8080/api/v1/employee

# Get specific employee by UUID
curl http://localhost:8080/api/v1/employee/{uuid}

# Create new employee
curl -X POST http://localhost:8080/api/v1/employee \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Alice","lastName":"Johnson","email":"alice.johnson@example.com","age":30,"salary":80000,"jobTitle":"Senior Developer","contractHireDate":"2023-01-01T00:00:00Z"}'
```
