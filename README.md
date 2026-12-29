# 🍳 MyRecipeApp

A modern, responsive Android application built with **Kotlin** and **Jetpack Compose** (Material 3) that allows users to discover delicious recipes, filter by cuisine categories, and view detailed cooking instructions and nutrition stats.

---

## 🌟 Overview & Purpose

**MyRecipeApp** is designed to provide food enthusiasts and home chefs with an intuitive, visually engaging recipe browsing experience. The app connects to the RESTful [DummyJSON Recipes API](https://dummyjson.com/recipes) to fetch real-time recipe collections, displaying them in a modern two-column grid layout with dynamic category filters, comprehensive preparation statistics, ingredient lists, and step-by-step guides.

---

## 🚀 Key Features

- **🍔 Live Recipe Catalog**: Fetches a rich collection of recipes with high-resolution images, preparation times, difficulty levels, and caloric information.
- **🏷️ Dynamic Category Filtering**: Automatically categorizes recipes by cuisine type (e.g., Italian, Asian, Mexican, American) with instant filtering logic.
- **📱 Responsive Home Grid**: Displays recipe cards equipped with image caching, title truncation, cuisine tags, and difficulty badges.
- **📖 Comprehensive Recipe Detail View**:
  - Full-width hero image header.
  - Interactive information chips (Cuisine, Difficulty, Meal Type).
  - At-a-Glance stat metrics (Prep Time, Cook Time, Servings, Calories per serving).
  - Clean bulleted list of required ingredients.
  - Numbered step-by-step cooking instructions.
- **🧭 Type-Safe Jetpack Navigation**: Uses Kotlin Serialization for type-safe navigation between screens without string-based route bugs.
- **🔄 Robust Error Handling & Retry Mechanism**: Handles network offline states and API failures gracefully with user-friendly error views and one-tap retry functionality.

---

## 🛠️ Technology Stack & Libraries

| Layer / Concern | Technology |
|---|---|
| **Language** | Kotlin 2.x |
| **UI Framework** | Jetpack Compose (Material 3) |
| **Architecture** | MVVM (Model-View-ViewModel) + Clean Architecture Principles |
| **Networking** | [Ktor Client 3.x](https://ktor.io/) (`ktor-client-android`, `ktor-client-content-negotiation`) |
| **JSON Serialization** | [Kotlinx Serialization](https://github.com/Kotlin/kotlinx.serialization) (`kotlinx-serialization-json`) |
| **Image Loading** | [Coil Compose](https://coil-kt.github.io/coil/compose/) (`coil-compose`) |
| **Navigation** | AndroidX Navigation Compose 2.10+ (Type-Safe Navigation) |
| **State Management** | Compose State (`mutableStateOf`, `getValue`, `setValue`) + `viewModelScope` |
| **Design / Icons** | Compose Material 3 & Extended Material Icons |

---

## 🏗️ Architecture & Project Structure

The project strictly follows the **MVVM** pattern coupled with **Clean Architecture** principles to ensure clear separation of concerns, testability, and maintainability.

```mermaid
graph TD
    A[Remote API: dummyjson.com] <-->|JSON Response| B[Ktor Client & RecipeApiService]
    B -->|DTO Models| C[RecipeRepositoryImpl]
    C -->|Domain Entities / DTOs| D[HomeViewModel / RecipeDetailViewModel]
    D -->|Compose States| E[Homescreen / RecipeDetailScreen]
    E -->|User Interaction| D
```

### 📁 Directory Layout

```
com.example.myrecipeapp/
├── MainActivity.kt                      # Main Activity hosting RecipeNavHost
├── data/
│   ├── remote/
│   │   ├── KtorClient.kt                # Ktor HttpClient singleton & Base URL configuration
│   │   ├── RecipeApiService.kt          # API service handling network requests
│   │   └── dto/
│   │       ├── RecipeDTO.kt             # Recipe Data Transfer Object model
│   │       ├── RecipesResponse.kt       # API wrapper response for recipe lists
│   │       ├── AddRecipeRequest.kt      # DTO for adding new recipes
│   │       └── AddRecipeResponse.kt     # DTO response for recipe creation
│   └── repository/
│       └── RecipeRepositoryImpl.kt      # Concrete implementation of RecipeRepository
├── domain/
│   └── repository/
│       └── RecipeRepository.kt          # Interface defining repository contract
├── presentation/
│   ├── components/
│   │   ├── LoadingIndicator.kt          # Reusable full-screen progress indicator
│   │   ├── MytopBar.kt                  # Standard top app bar component
│   │   └── errorMessage.kt              # Error state view with retry action
│   ├── navigation/
│   │   ├── Routes.kt                    # Type-safe Serializable navigation routes
│   │   └── RecipeNavHost.kt             # Compose NavHost defining application navigation graph
│   ├── screens/
│   │   ├── home/
│   │   │   ├── CategorySection.kt       # LazyRow filter chips for cuisine categories
│   │   │   ├── HomeHeader.kt            # Welcome banner header
│   │   │   ├── RecipeCard.kt            # Individual recipe card in grid
│   │   │   ├── SectionHeader.kt         # Section header with icon
│   │   │   └── homescreen.kt            # Main Home screen layout & grid
│   │   └── recipe_detail/
│   │       ├── DetailSection.kt         # Card container for detail subsections
│   │       ├── InfoChip.kt              # Pill-styled metadata badge
│   │       ├── RecipeDetailContent.kt   # Scrollable detailed content view
│   │       ├── RecipeDetailScreen.kt    # Recipe detail host screen with state management
│   │       └── Statitems.kt             # Individual stat column metric item
│   └── viewmodels/
│       ├── homeViewModel.kt             # State & business logic for Home screen
│       └── RecipeDetailViewModel.kt     # State & business logic for Detail screen
└── ui/theme/
    ├── Color.kt                         # App color palette (Myorange, etc.)
    ├── Theme.kt                         # Compose Material 3 Theme setup
    └── Type.kt                          # Typography setup
```

---

## 🔌 API Reference

The app communicates with the **DummyJSON API**:

- **Base URL**: `https://dummyjson.com/`
- **Endpoints**:
  - `GET /recipes`: Returns a list of recipes (`RecipesResponse`).
  - `GET /recipes/{id}`: Returns details for a specific recipe (`RecipeDTO`).
  - `POST /recipes/add`: Endpoint prepared for adding new custom recipes.

---

## ⚙️ How It Works (Execution Flow)

1. **App Launch**: `MainActivity` sets up `RecipeNavHost` wrapped in `MyRecipeAppTheme`.
2. **Navigation Graph**: `RecipeNavHost` initializes `HomeRoutes` as the start destination.
3. **Data Fetching**: `homeViewModel` launches a coroutine in `viewModelScope` to request recipes via `RecipeRepositoryImpl` -> `RecipeApiService` -> `KtorClient`.
4. **Category Extraction**: `homeViewModel` extracts unique cuisines (`.distinct()`) and populates the category row dynamically ("All", "Italian", "Asian", etc.).
5. **UI Rendering**: `Homescreen` listens to state changes (`isloading`, `errormessage`, `recipes`) and displays either the `LoadingIndicator`, `errorMessage`, or `LazyVerticalGrid` of `RecipeCard` items.
6. **Navigation to Details**: Tapping a `RecipeCard` passes the `recipeId` via type-safe `RecipeDetailRoute(id)`.
7. **Detail View Loading**: `RecipeDetailScreen` calls `viewModel.fetchRecipeDetails(recipeId)` via a `LaunchedEffect` and displays `RecipeDetailContent` containing full stats, ingredients, and steps.

---

## 💻 Prerequisites & Setup

- **Android Studio**: Ladybug / 2024.2.1 or newer (compatible with Gradle 8.x+ / AGP 9.3.3)
- **JDK**: Java 11 or higher
- **Min SDK**: API 24 (Android 7.0 Nougat)
- **Target SDK**: API 36 (Android 15)

### Running the App:
1. Clone or open the project folder in **Android Studio**.
2. Sync Gradle files (`File -> Sync Project with Gradle Files`).
3. Select an Android Emulator or connected physical device running Android 7.0+.
4. Click **Run 'app'** (`Shift + F10`).

---

## 📝 License

This project is open-source and available under the [MIT License](LICENSE).
