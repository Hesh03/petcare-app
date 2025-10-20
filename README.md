# 🐾 PetCare App

A simple **Pet Care Shop mobile app UI** built with **Kotlin and XML** for the **SLIIT IT2010 – Mobile Application Development Lab**.

---

## 💡 App Concept

**App Name:** PetCare Shop  
**Purpose:** To help pet owners easily access grooming, vet, and shopping services in one app.  
**Target Audience:** Pet owners and animal lovers.  
**Problem Solved:** Simplifies the process of finding and booking pet-related services from a single mobile platform.

---

## ✨ Features

- 🐶 **Login & Signup Screens** – simple, user-friendly authentication interface  
- 🏠 **Home Screen** – dashboard to navigate through services  
- 🩺 **Services Page** – categories for Pet Food, Accessories, Grooming, and Vet Services  
- 👤 **Profile Page** – displays user details with edit/logout options  
- 🎨 **Color Theme (60-30-10 rule):**  
  - Primary: White (`#FFFFFF`)  
  - Secondary: Brown (`#795548`)  
  - Accent: Orange (`#FF9800`)  
- 🔗 **Screen Navigation using Intents**  
- 📱 **Layouts Used:** LinearLayout, ConstraintLayout, ScrollView, FrameLayout  

---

## 🧩 Tech Stack

- **Language:** Kotlin  
- **UI Design:** Android XML  
- **IDE:** Android Studio  
- **Framework:** Native Android SDK  

---

## 🖼️ Screens Overview

| Screen | Description |
|--------|--------------|
| Login | User login interface with navigation to Home |
| Signup | Register new users with basic details |
| Home | Main dashboard displaying app sections |
| Services | Show pet care categories (Food, Grooming, Vet, Accessories) |
| Profile | View and manage user profile |

---

## 📂 Project Structure
PetCareApp/
├── app/
│ ├── src/main/java/com/example/petcare/
│ │ ├── LoginActivity.kt
│ │ ├── SignupActivity.kt
│ │ ├── HomeActivity.kt
│ │ ├── ServicesActivity.kt
│ │ └── ProfileActivity.kt
│ ├── res/layout/
│ │ ├── activity_login.xml
│ │ ├── activity_signup.xml
│ │ ├── activity_home.xml
│ │ ├── activity_services.xml
│ │ └── activity_profile.xml
│ ├── res/values/
│ │ ├── colors.xml
│ │ ├── strings.xml
│ │ └── themes.xml
│ └── AndroidManifest.xml
├── build.gradle
└── README.md
