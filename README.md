# Halli-Santhe Digital – Hyper Local Marketplace

A simple, modern, and lightweight Android application built with Kotlin and Jetpack Compose. This app is designed as an internship-demo-ready marketplace for local artisans.

## Features
- **Splash Screen**: Modern entrance with fade animation.
- **Home Screen**: Browse products by category, search in real-time.
- **Product Discovery**: View detailed information about local handicrafts, toys, and more.
- **In-Memory Management**: Add new products temporarily during the app session.
- **Favorites**: Toggle favorite status for products.
- **Modern UI**: Built with Material 3, featuring a vibrant "Indian Market" inspired color palette (Orange, Green, Yellow).

## Tech Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Navigation**: Compose Navigation
- **Architecture**: MVVM (Model-View-ViewModel)
- **State Management**: Compose State and ViewModel
- **Local Data**: In-memory dummy data (No external database/APIs required)

## Project Structure
- `model/`: Data classes for Products and Categories.
- `ui/screens/`: Main screens (Splash, Home, Details, Add Product).
- `ui/components/`: Reusable UI elements like Product Cards.
- `navigation/`: Navigation routes and graph setup.
- `viewmodel/`: Business logic and state management.
- `ui/theme/`: Custom color palette and typography.

## How to Run
1. Open the project in Android Studio.
2. Build and run on an emulator or physical device.
3. No internet or backend setup required.

## Demo Flow
1. App opens with a **Splash Screen**.
2. **Home Screen** displays a list of local products.
3. Use the **Search Bar** or **Category Chips** to filter products.
4. Click on a product to see **Details**.
5. Click "Check Stock" to simulate a request to the artisan.
6. Use the **Floating Action Button (+)** to add your own product to the list!
