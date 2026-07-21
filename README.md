# 🏦 Bank Management System

A complete desktop application for managing bank accounts using JavaFX and SQLite.

---

## ✨ Features

### Clients

- Registration with full information (first name, last name, national code, phone number, password)
- Login with national code and password
- View account balance
- Deposit money
- Withdraw money
- Transfer money to other accounts
- View complete transaction history

### Management

- View all client information
- View all system transactions
- Safe exit from application

---

## 🛠️ Technologies Used

- **Java 17** - Programming language
- **JavaFX 21** - User interface
- **SQLite** - Local database
- **Maven** - Dependency management

---

## 🚀 How to Run

### Prerequisites

- JDK 17 or higher
- Maven

### Steps

```bash
git clone https://github.com/yazdan552/bank-management-system.git
cd bank-management-system
mvn clean javafx:run
```

---

## 🔐 Login Information

### Manager Account (Default)

- **Username:** admin
- **Password:** admin123

### Client Account

- Created through registration in the application

---

## 📊 Database Structure

### clients Table

| Field          | Type    | Description                  |
| -------------- | ------- | ---------------------------- |
| id             | INTEGER | Primary key (auto-increment) |
| firstname      | TEXT    | First name                   |
| lastname       | TEXT    | Last name                    |
| national_code  | TEXT    | National code (unique)       |
| phone_number   | TEXT    | Phone number                 |
| password       | TEXT    | Password                     |
| balance        | REAL    | Account balance              |
| account_number | TEXT    | Account number (unique)      |

### transactions Table

| Field        | Type    | Description                  |
| ------------ | ------- | ---------------------------- |
| id           | INTEGER | Primary key (auto-increment) |
| from_account | TEXT    | Source account               |
| to_account   | TEXT    | Destination account          |
| amount       | REAL    | Transaction amount           |
| type         | TEXT    | Transaction type             |
| date         | TEXT    | Transaction date             |

---

## 📁 Project Structure

```
bank-management-system/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/bank/
│       │       ├── Main.java
│       │       ├── Launcher.java
│       │       ├── Database.java
│       │       ├── Person.java
│       │       ├── Transaction.java
│       │       ├── LoginPage.java
│       │       ├── Registration.java
│       │       ├── Transactions.java
│       │       └── ManagerPage.java
│       └── resources/
│           └── com/example/bank/
│               ├── LoginPage.fxml
│               ├── RegistrationPage.fxml
│               ├── Main-Transactions.fxml
│               └── ManagerPage.fxml
├── pom.xml
├── README.md
└── .gitignore
```

---

## 🔒 Security

- Full input validation in all forms
- PreparedStatement usage to prevent SQL Injection
- System errors are not displayed to users
- National code stored as unique identifier

---

## 📝 Future Improvements

- [ ] Password hashing with BCrypt
- [ ] Email confirmation for transactions
- [ ] Daily transaction limit
- [ ] PDF report generation
- [ ] Database backup
- [ ] Advanced client search

---

## 🤝 Contributing

1. Fork the project
2. Create a new branch
3. Commit your changes
4. Push the branch
5. Open a Pull Request

---

## 📜 License

This project is licensed under the **MIT** License.

---

## 👨‍💻 Developer

**Yazdan**  
[Email: mahdi.samimi.doost@gmail.com](mailto:mahdi.samimi.doost@gmail.com)  
[GitHub: yazdan552](https://github.com/yazdan552)

---

## ⭐ Support

If you like this project, please give it a star ⭐!

---

**Made with JavaFX**
