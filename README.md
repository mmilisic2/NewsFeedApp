# NewsFeedApp

**NewsFeedApp** is an Android mobile application developed in Kotlin using Android Studio that delivers global news. The app fetches news via REST APIs and provides offline access using a local SQLite database.

## Tech stack

* **Language:** Kotlin
* **IDE:** Android Studio
* **Database:** SQLite for local storage and offline access
* **Networking:** REST APIs

## Features

* Browse latest global news
* View news details with images and content
* Offline news access using SQLite database
* Filter news by categories and date
* Responsive and user-friendly UI

## Prerequisites

* Android Studio
* API keys for Imagga and News APIs

## Configururation

API keys are not stored in the repository.

To run the app, create a `local.properties` file in the project root (same level as `build.gradle`) with the following content:

```properties
IMAGGA_API_KEY=your_imagga_key
IMAGGA_API_SECRET=your_imagga_secret
NEWS_API_TOKEN=your_news_api_token
```

 `local.properties`  is ignored via  `.gitignore`. 

## Getting Started

1. Clone the repository:

   ```bash
   git clone https://github.com/mmilisic2/NewsFeedApp.git
   ```
2. Open the project in Android Studio.
3. Add your API keys in `local.properties` as shown above.
4. Build and run the application on an Android device or emulator.

## Notes

- Internet connection is required for initial data fetch
- Offline mode relies on cached data stored locally
