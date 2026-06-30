# 🎬 CinemaReview

**CinemaReview** is a personal movie diary for Android. Instead of acting as a public review platform, it is built around a simple idea: a private space where you log the films you've watched, how they made you feel, and what you thought about them.

---

# 💡 Concept

Most movie review apps focus on ratings, public discussions, and social interaction. CinemaReview takes the opposite approach.

There is no social feed, no follower count, and no public profile.

Instead, CinemaReview is a personal diary where every movie, rating, and comment belongs only to you. The app is designed to help capture your thoughts immediately after watching a film, without worrying about writing a review for an audience.

---

# ✨ Core Features

### 🔍 Movie collection with search and filtering

The main screen displays every movie that has been logged.

The collection supports:

* live search by movie title;
* filtering by emotion (mood);
* filtering by minimum rating.

Filters can be combined freely, and the list updates instantly without additional network requests, since filtering is performed locally on data already synchronized from Firebase.

---

### ➕ Guided movie entry

Adding a new movie is intentionally simple and follows a guided flow:

* movie title;
* genre;
* five-star rating;
* mood selection (emoji-based);
* personal comment.

The form validates that a title has been entered before allowing the movie to be saved.

---

### 🖼️ Poster support

Each movie can optionally include a poster image selected directly from the device gallery.

The poster is displayed:

* in the movie list;
* as a large hero image on the detail screen.

If no image is provided, the application gracefully falls back to an emoji-based placeholder.

---

### 📖 Movie detail screen

Selecting a movie opens a dedicated screen containing everything recorded about it:

* poster (or emotion emoji);
* title;
* genre;
* rating;
* personal comment;
* creation date.

Movie deletion is available from this screen and is protected by a confirmation dialog to prevent accidental data loss.

---

### ☁️ Real-time synchronization

All data is stored in **Firebase Realtime Database**.

Any change—adding or deleting a movie—is reflected throughout the application immediately via a real-time database listener, eliminating the need for manual refresh logic.


CinemaReview also includes a lightweight statistics dashboard that transforms your movie diary into meaningful insights.

The dashboard provides an instant overview of your collection by displaying:

the total number of movies you've watched;
your average movie rating;
the distribution of movies across genres;
your most frequently selected emotion.

All statistics are calculated locally from the synchronized movie list, making the dashboard fast, responsive, and always up to date without requiring additional database queries.

Rather than simply storing information, the dashboard helps users reflect on their viewing habits and discover patterns in their personal movie journey.
---

# 🛠️ Technical Stack

| Component        | Technology                                                  |
| ---------------- | ----------------------------------------------------------- |
| Language         | Kotlin                                                      |
| UI               | Jetpack Compose (Material 3)                                |
| Architecture     | MVVM                                                        |
| Database         | Firebase Realtime Database                                  |
| Navigation       | Navigation Compose                                          |
| State Management | Kotlin Coroutines + StateFlow                               |
| Image Loading    | Coil                                                        |
| Image Selection  | Android Photo Picker (`ActivityResultContracts.GetContent`) |

---

# 🚀 Running the Project

1. Clone the repository.

2. Open the project in **Android Studio**.

3. Create a Firebase project and register an Android application with the package name:

   `com.example.cinemareview`

4. Download the generated **google-services.json** file and place it inside the `app/` directory.

5. Enable **Firebase Realtime Database** in the Firebase Console.

6. Configure the database rules to allow read/write access during development.

7. Sync Gradle and run the application on an emulator or a physical Android device (minimum SDK 24).

---

CinemaReview is intentionally lightweight. It focuses on helping users build a personal history of the films they've watched, preserving not only ratings but also the emotions and impressions that make every movie memorable.
