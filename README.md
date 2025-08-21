# UPI Payment Application

A full-stack web application simulating a UPI (Unified Payments Interface) payment system with various functionalities.

## Features

*   **Payment Processing:** Simulate UPI payments with recipient ID, amount, and remarks.
*   **Transaction History:** View a list of all past transactions with details like transaction ID, status, amount, and timestamp.
*   **User Authentication:** Simple login/logout functionality to protect application routes.
*   **Balance Check:** Simulate checking a user's account balance.
*   **QR Code Generation:** Generate UPI-compatible QR codes for easy payments.
*   **Enhanced Validation:** Frontend and backend validation for payment details.

## Technologies Used

### Backend
*   **Language:** Java 17
*   **Framework:** Spring Boot 3
*   **Build Tool:** Maven
*   **API Type:** RESTful API

### Frontend
*   **Framework:** Angular
*   **Language:** TypeScript
*   **Styling:** Bootstrap 5
*   **QR Code Library:** `angularx-qrcode`

## Prerequisites

Before running the application, ensure you have the following installed:

*   **Java Development Kit (JDK) 17 or later**
*   **Node.js (LTS version recommended)**
*   **npm (Node Package Manager)** - usually comes with Node.js
*   **Maven** - for the Spring Boot backend
*   **Angular CLI** - `npm install -g @angular/cli`

## Getting Started

Follow these steps to set up and run the application locally.

### 1. Clone the Repository (if applicable)

If this project were in a repository, you would clone it:
```bash
# git clone <repository_url>
# cd upi-payment-app
```
Since it's a local project, navigate to the `upi-payment-app` directory.

### 2. Run the Backend (Spring Boot)

Open a terminal and navigate to the `upi-payment-app/backend` directory.

```bash
cd upi-payment-app/backend
```

Build and run the Spring Boot application:

```bash
./mvnw spring-boot:run
# On Windows Command Prompt, use: mvnw spring-boot:run
```
The backend will start on `http://localhost:8080`.

### 3. Run the Frontend (Angular)

Open a **new** terminal and navigate to the `upi-payment-app/frontend` directory.

```bash
cd upi-payment-app/frontend
```

Install the frontend dependencies (if you haven't already):

```bash
npm install
```

Then, start the Angular development server:

```bash
ng serve
```
The frontend will typically serve on `http://localhost:4200`.

## Usage

1.  **Access the Application:** Open your web browser and navigate to `http://localhost:4200`.
2.  **Login:** You will be redirected to the login page. Enter any username and password (e.g., `user`/`password`) and click "Login". (Note: This is a simulated login for prototype purposes).
3.  **Make a Payment:**
    *   Enter the recipient's UPI ID (e.g., `test@upi`).
    *   Enter the amount.
    *   Add any remarks.
    *   A QR code will be generated based on the UPI ID and amount.
    *   Click "Pay Now" to simulate the transaction.
    *   The transaction result (Success/Failure) will be displayed.
4.  **View Transaction History:** Click on the "History" link in the navigation bar to see a list of all simulated transactions.
5.  **Check Balance:** Your current simulated balance will be displayed on the payment page.

## Project Structure

```
upi-payment-app/
├── backend/                 # Spring Boot Backend Application
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/example/upibackend/
│   │   │   │       ├── controller/      # REST Controllers
│   │   │   │       ├── dto/             # Data Transfer Objects (PaymentRequest, PaymentResponse, Transaction)
│   │   │   │       └── UpiBackendApplication.java # Main Spring Boot Application
│   │   │   └── resources/   # Application properties, etc.
│   │   └── test/
│   ├── pom.xml              # Maven Project Object Model
│   └── mvnw                 # Maven Wrapper (for easy execution)
├── frontend/                # Angular Frontend Application
│   ├── src/
│   │   ├── app/             # Angular application components, services, modules
│   │   │   ├── app.component.ts       # Root component
│   │   │   ├── app.module.ts          # Main Angular module
│   │   │   ├── app.routes.ts          # Application routes
│   │   │   ├── auth.guard.ts          # Authentication guard
│   │   │   ├── login/                 # Login component
│   │   │   ├── payment.component.ts   # Payment component
│   │   │   ├── services/              # Angular services (auth, payment)
│   │   │   └── transaction-history/   # Transaction history component
│   │   ├── assets/          # Static assets
│   │   ├── environments/    # Environment configurations
│   │   ├── favicon.ico
│   │   ├── index.html       # Main HTML file
│   │   ├── main.ts          # Main TypeScript entry point
│   │   ├── polyfills.ts     # Polyfills for browser compatibility
│   │   ├── styles.css       # Global styles
│   │   └── test.ts          # Test setup
│   ├── angular.json         # Angular CLI configuration
│   ├── package.json         # Frontend dependencies and scripts
│   ├── tsconfig.json        # TypeScript configuration
│   └── ... (other Angular CLI generated files)
└── README.md                # This file
