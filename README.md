🏠 Room Expense Tracker Web Application

A backend-driven Room Expense Tracker system designed to manage fixed and variable expenses among roommates efficiently.
This project implements clean business logic separation between fixed and variable expenses, ensuring accurate settlement calculations.

🚀 Project Overview

Managing shared room expenses manually often leads to confusion and disputes.
This system provides:

Equal distribution of fixed expenses

Participant-based distribution of variable expenses

Accurate balance calculation

Clean RESTful APIs

Scalable architecture design

🎯 Core Business Logic
1️⃣ Fixed Expenses

Examples:

Rent

WiFi

Electricity

✔ Divided equally among all room members
❌ No day-based logic
❌ No stay-duration logic

Fixed Share = Total Fixed Expense / Total Room Members

2️⃣ Variable Expenses

Examples:

Groceries

Vegetables

Food Orders

Shared outings

✔ Divided only among participants
✔ If a member did not consume → they pay ₹0

Variable Share = Expense Amount / Number of Participants


This ensures fairness and realistic room expense tracking.

🏗 Architecture
User Service
   ↓
Expense Service
   ↓
Settlement / Balance Calculation

Services:

User Service

Add / Remove Members

Track active room members

Expense Service

Add Expense

Update Expense

Delete Expense

Fetch Monthly Expenses

Settlement Logic

Calculates total owed

Calculates total paid

Generates final balance per member

🧠 Design Principles

Separation of Fixed and Variable logic

Participant-based splitting for variable expenses

Clean service-layer architecture

Extensible for future features (Splitwise-style settlements)

Follows REST API best practices

🛠 Tech Stack

Java

Spring Boot

REST APIs

JPA / Hibernate

MySQL (or H2 for testing)

Maven

📂 Project Structure
com.roomexpensetracker
│
├── controller
├── service
├── repository
├── model
├── dto
└── config

📌 Sample API Endpoints
➕ Add Expense
POST /api/expenses

📄 Get All Expenses
GET /api/expenses

👥 Add Member
POST /api/members

📊 Get Balance Summary
GET /api/settlement/summary

🧩 Example Scenario
Members:

Person A

Person B

Expenses:

Rent = ₹6000 (Fixed)

Groceries = ₹2000 (Variable, only Person B participated)

Result:
Member	Fixed Share	Variable Share	Total
A	3000	0	3000
B	3000	2000	5000
🔥 Future Enhancements

Monthly reports

Expense categories

JWT authentication

Frontend integration (React)

Splitwise-style settlement optimization

Notification system

🎓 Interview Discussion Points

This project demonstrates:

Real-world business logic implementation

REST API design

Backend architecture planning

Data modeling

Edge-case handling (non-participant variable expense)

Clean separation of responsibilities

🧑‍💻 Author

Mitheel Edke
Java Backend Developer | Spring Boot Enthusiast
