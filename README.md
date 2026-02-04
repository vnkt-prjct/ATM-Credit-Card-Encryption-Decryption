# Credit Card Security Service – PAN Encryption & Tokenization

## Project Overview
This project is a Java Spring Boot backend application that demonstrates how sensitive credit card information (PAN – Primary Account Number) can be handled securely. Instead of storing real card numbers, the system uses encryption, tokenization, and masking techniques to protect data.

The main idea is:
- The card number is encrypted
- A random token is generated for reference
- Only the token and encrypted data are stored
- The original card number can be retrieved only using the token

This project is built for educational and cybersecurity demonstration purposes.

---

## Features
- Encrypts credit card PAN using AES encryption
- Generates a unique token for every request
- Masks the PAN for safe display (first 4 and last 4 digits only)
- Never stores raw PAN in the database
- Provides REST APIs for encryption and decryption
- Uses H2 in-memory database for lightweight storage
- Built using Maven and Spring Boot

---

## System Architecture
Client (CMD / Postman / Hoppscotch)
        |
        v
Spring Boot REST API
        |
        |-- Encryption Service
        |-- Token Service
        |-- Masking Service
        |-- JPA Repository
        |
        v
H2 Database (Stores Token + Encrypted PAN only)

---

## Technologies Used
- Java 8
- Spring Boot
- Maven
- H2 Database
- REST API
- AES Encryption

---

## Project Structure
credit-card-security-service
├── pom.xml
├── README.md
└── src
    └── main
        ├── java
        │   └── com/security/card
        │       ├── controller
        │       ├── service
        │       ├── model
        │       └── repository
        └── resources
            └── application.properties

---

## How to Run the Project

### Step 1: Prerequisites
Make sure the following are installed on your system:
- Java 8 or higher
- Maven
- Command Prompt or Terminal

Check by running:
java -version
mvn -version

---

### Step 2: Open Project Folder
Open Command Prompt inside the project folder:
credit-card-security-service

---

### Step 3: Start the Server
Run this command:
mvn spring-boot:run

If you see this message:
Started CreditCardApplication
Tomcat started on port 8080

Your server is running successfully.

---

## How to Use the APIs

### Encrypt PAN
This API encrypts the card number, generates a token, and returns a masked PAN.

URL:
POST http://localhost:8080/api/card/encrypt

Headers:
Content-Type: application/json

Body:
{
  "pan": "4532123456789876"
}

Response:
{
  "token": "TKN_ab12cd34",
  "maskedPan": "4532 **** **** 9876"
}

---

### Decrypt PAN
This API returns the original PAN using the token.

URL:
POST http://localhost:8080/api/card/decrypt

Body:
{
  "token": "TKN_ab12cd34"
}

Response:
{
  "pan": "4532123456789876"
}

---

## View Database (Optional)
Open this in your browser:
http://localhost:8080/h2-console

Login details:
JDBC URL: jdbc:h2:mem:testdb
Username: sa
Password: (leave blank)

Run this query:
SELECT * FROM CARD_DATA;

You will see:
- Token
- Encrypted PAN
- Masked PAN
No raw PAN is stored.

---

## Security Highlights
- Raw credit card numbers are never stored
- Tokens are randomly generated for every request
- Encrypted data is stored instead of plain text
- Masked PAN is used for safe display

---

## Educational Note
All testing is done using dummy/test card numbers. No real financial or personal data is used in this project.

---

## Author
Name: B V Durga Prasad  
Course: M.Tech Cybersecurity  
Project Type: Academic for Educatio purposes.

---

## License
This project is created for educational and demonstration purposes only.

