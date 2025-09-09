# 🐶 PerfDog API Testing

This project automates the testing of the [Swagger Petstore API](https://petstore.swagger.io) using **Java 21**, **Maven**, **TestNG**, and **Rest Assured**.  
It covers the main user flows required by the fictional pet store "PerfDog".

---

## 📌 Requirements

- Java 8+ (project tested with Java 21)
- Maven 3.6+
- Internet connection (tests hit the public Swagger Petstore API)

---

## ✅ Test Scenarios

The following functionalities are automated:

1. **Create a user** → `POST /user` and verify with `GET /user/{username}`
2. **Login with a newly created user** → `GET /user/login`
3. **List pets with status `available`** → `GET /pet/findByStatus?status=available`
4. **Get data of a specific pet** → `GET /pet/{id}`
5. **Create an order for a pet** → `POST /store/order`
6. **Logout** → `GET /user/logout`

Each test:
- Is **independent** (does not rely on others)
- Uses **unique test data** when required
- Includes **validations** for status codes and response body fields

---

## ▶️ Running the Tests

To run **all tests**:

```bash
mvn clean test
```
To run a **specific test class**:

```bash
mvn -Dtest=UserTests test
```

To run a **specific test method**:

```bash
mvn -Dtest=UserTests#createUserTest test
```


## 👨‍💻 Author

### Developed by Jhon Olivares as part a QA Automation practice for API testing with Rest Assured.