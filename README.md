# QuickBite

QuickBite is an Android application built for ordering canteen food easily without waiting in line. Users can register an account, log in, customize meal orders, and manage their order list in real time using Firebase.

## Features

* **User Authentication:** Register new accounts and log in securely with Firebase Authentication.
* **Place Order Form:** Includes customer name input, meal selection (`Spinner`), portion size (`RadioButton`), extra toppings (`CheckBox`), and quantity selector (`SeekBar`).
* **Order Management (CRUD):** View, edit, and delete orders stored in Cloud Firestore.
* **Clean UI & Navigation:** Structured multi-activity workflow (`MainActivity` → `RegisterActivity` → `OrderActivity` → `ListActivity`) connected via Android `Intent`.

## Tech Stack

* **Language:** Java
* **UI Layout:** XML
* **Backend & Database:** Firebase Authentication & Cloud Firestore (`quickbite1906`)
* **IDE:** Android Studio

## Team Members

* Christal Onibala
* Angliena Liska
* Naisya Dheni

## How to Run

1. Clone this repository:
   ```bash
   git clone [https://github.com/christalonibala-debug/quickbite.git](https://github.com/christalonibala-debug/quickbite.git)
