# QuickBite

QuickBite is an Android-based food ordering application developed as a Mobile Application Development project. The application allows users to create an account, log in, place food orders, and manage their orders through a simple and user-friendly interface.

## Features

- **User Registration:** Allows new users to create an account using email and password.
- **User Login:** Authenticates registered users using Firebase Authentication.
- **Food Ordering:** Provides a form for customers to enter their name, select a food menu, choose a portion size, add extra cheese, enter order notes, and set the order quantity.
- **My Orders:** Displays the list of submitted food orders.
- **Edit Order:** Allows users to update an existing order.
- **Delete Order:** Allows users to remove an order.
- **Cloud Database:** Stores order information in Firebase Cloud Firestore.

## Application Flow

1. Login
2. Register (for new users)
3. Return to Login
4. Food Ordering
5. My Orders
6. Edit or Delete Orders

## Technology Stack

- **Programming Language:** Java
- **User Interface:** XML
- **Development Environment:** Android Studio
- **Authentication:** Firebase Authentication
- **Database:** Firebase Cloud Firestore
- **Navigation:** Android Activities and Intents

## Android Components

The application uses several Android components:

- **EditText:** For entering customer information and order notes.
- **Spinner:** For selecting food menus.
- **RadioButton:** For choosing portion sizes.
- **CheckBox:** For selecting extra cheese.
- **SeekBar:** For adjusting order quantity.
- **Button:** For submitting, updating, and deleting orders.
- **RecyclerView:** For displaying the order list.
- **AlertDialog:** For confirming order deletion.
- **Intent:** For navigating between activities and passing order data.

## Firebase Integration

QuickBite uses Firebase services for its backend functionality:

- Firebase Authentication handles user registration and login.
- Cloud Firestore stores and retrieves food order data.
- Firestore snapshot listeners allow the order list to receive real-time updates.

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/christalonibala-debug/quickbite.git
   ```

2. Open the project using Android Studio.
3. Make sure the Firebase configuration file (`google-services.json`) is available in the `app` directory.
4. Sync the Gradle files.
5. Connect an Android device or start an emulator.
6. Run the application from Android Studio.

## Repository

GitHub: https://github.com/christalonibala-debug/quickbite

**Final project branch:** `develop`

