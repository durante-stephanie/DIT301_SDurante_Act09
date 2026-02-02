
# Firebase-Based Chat Application

## About the Project

This mobile application is a simple chat system developed as part of a laboratory activity for mobile development. The main goal of this project is to demonstrate how modern mobile apps can use cloud services instead of building custom servers from scratch. By using a "Backend-as-a-Service" approach, this app focuses on creating a smooth user interface while relying on cloud tools to handle the heavy lifting behind the scenes.

## Key Features

The application features a clean and user-friendly interface designed for easy communication. It starts with a **Login Screen** where users can enter their email and password to access the system. The design is simple and centered to ensure a good user experience.

Once logged in, users are taken to the **Chat Interface**. This screen includes a scrollable message area that displays the conversation history and a bottom input section where users can type and send new messages. The app is designed to handle messages instantly, showing timestamps for every message sent to keep track of the conversation flow.

## Firebase Integration

This project uses **Firebase**, a platform by Google, to handle the backend requirements. Instead of managing a physical server, the app connects to Firebase to manage data and security.

* **Firebase Authentication** is used to manage user access. This ensures that users can securely sign in using their credentials before they can read or send messages.
* **Cloud Firestore** is used as the database. This is a cloud-based system that stores the chat messages. It allows the app to sync data in real-time, meaning that when one user sends a message, it instantly appears on other devices without needing to refresh the screen.
