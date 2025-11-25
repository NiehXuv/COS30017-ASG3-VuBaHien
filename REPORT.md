Assignment 3: Hotel Booking App – Android App Development Report

Student name: Vu Ba Hien
Student ID: 104995634

GITHUB URL: https://github.com/NiehXuv/COS30017-ASG3-VuBaHien

Goals
In this assignment, I set out to build a fully functional Android application for a hotel booking system using Kotlin. My main goal was to move beyond simple local storage and really understand how to connect a mobile app to the cloud. I wanted to simulate a real-world scenario where data isn't just stuck on one phone but is synced across devices using a backend. Specifically, I chose to work with Firebase Realtime Database and Authentication, but with a twist: instead of just using the easy Firebase SDKs, I challenged myself to use the REST APIs directly. This forced me to really understand how network requests and data synchronization work "under the hood."

Key things I learned included:
*   **Architecture**: I used MVVM (Model-View-ViewModel) to keep my code organized. It really helped separate the UI from the business logic, making the app easier to debug.
*   **Data Persistence**: I learned how to use Room Database to cache data offline so the app doesn't feel "broken" when the internet cuts out.
*   **Networking**: Using Retrofit to talk to Firebase was a steep learning curve, especially handling the JSON parsing with Gson, but it gave me a lot of control.
*   **UI/UX Design**: I didn't want the app to look generic, so I spent time customizing the Material Design components to give it a specific "premium" look with a white and orange theme.

The specific technical challenges I tackled were:
•   Connecting to Firebase Realtime Database using raw HTTP requests.
•   Building a custom login system that hits the Firebase Auth REST endpoints.
•   Figuring out how to keep the local SQLite database in sync with the cloud.
•   Creating complex lists using RecyclerView and custom adapters.
•   Managing navigation between different screens (Fragments) smoothly.

Tools and Resources Used
Here is a list of the tools and libraries I used to bring this project to life:
•   **Android Studio**: My main workspace for coding and designing the layouts.
•   **Kotlin**: The programming language I used for all the logic.
•   **Firebase Realtime Database**: The cloud database where I stored all the hotel and booking info.
•   **Firebase Authentication**: The service I used to handle user accounts securely.
•   **Retrofit**: A library that made sending HTTP requests to Firebase much easier.
•   **Gson**: A tool I used to convert the data from Firebase (JSON) into Kotlin objects I could use in the code.
•   **Room Database**: The local database on the phone that stores bookings so they load instantly.
•   **Android Jetpack**:
    *   **ViewModel**: Helps keep data alive even when the screen rotates.
    *   **LiveData**: Lets the UI know automatically when data changes.
    *   **Navigation Component**: Handles moving between the Home, Detail, and Profile screens.
•   **Kotlin Coroutines**: Essential for running network tasks in the background so the app doesn't freeze up.
•   **SharedPreferences**: A simple way I stored the user's login token so they don't have to sign in every time.

Knowledge Gaps and Solutions
This section covers the biggest hurdles I faced and how I solved them.

Gap 1: Handling Login Sessions Manually
**The Problem**: When you use the standard Firebase SDK, it handles the "remember me" functionality automatically. Since I was using the REST API, I had to build this myself. I struggled initially with keeping the user logged in after they closed the app.
**The Solution**: I built a `SessionManager` class using Android's `SharedPreferences`. Now, when a user logs in, I take the token and User ID I get back from the API and save them encrypted on the device.
*Code Snippet (SessionManager.kt):*
```kotlin
fun saveUserSession(userId: String, email: String, name: String, token: String) {
    prefs.edit().apply {
        putString(KEY_USER_ID, userId)
        putString(KEY_AUTH_TOKEN, token)
        putBoolean(KEY_IS_LOGGED_IN, true)
        apply()
    }
}
```

Gap 2: Syncing Local Data with the Cloud
**The Problem**: I wanted the app to feel fast, which means showing data from the local database immediately. But I also needed to make sure that data wasn't stale. If a user booked a room on another device, my app needed to know.
**The Solution**: I adopted a "Single Source of Truth" approach. The UI only ever observes the local Room database. However, whenever the user visits their booking list, I trigger a background network call to fetch the latest data from Firebase.
My sync logic works like this:
1.  Download all bookings from Firebase.
2.  Wipe the local database table to remove any old junk.
3.  Insert the new list from Firebase.
This way, the local database is always catching up to the cloud, and the user gets the best of both worlds: speed and accuracy.

Gap 3: Deleting Data Remotely
**The Problem**: At first, my "Delete" button only removed the booking from the phone's local storage. The next time the app synced, the booking would pop right back up because it was still on the server!
**The Solution**: I realized I needed to store the unique `firebaseId` for each booking locally. I updated my database schema to include this ID. Then, I rewrote the delete function to be a two-step process: first, it tells Firebase to delete the record using that ID, and only if that succeeds (or simultaneously), it removes it from the local database.
*Code Snippet (HotelRepository.kt):*
```kotlin
suspend fun deleteBooking(booking: Booking, userId: String?, authToken: String?) {
    bookingDao.deleteBooking(booking) // Remove locally so it feels instant
    if (booking.firebaseId.isNotEmpty() && userId != null) {
        api.deleteBooking(userId, booking.firebaseId, authToken) // Then tell the server
    }
}
```

Gap 4: Making the App Look "Premium"
**The Problem**: The default Android buttons and cards looked a bit boring and didn't match the "luxury hotel" vibe I was going for.
**The Solution**: I spent some time customizing the `themes.xml` file to enforce a strict Orange and White color palette. I also swapped out the standard CardViews for `MaterialCardView` so I could give them sharp, square corners and a custom border stroke. For the home screen, I implemented a `ViewPager2` carousel to show off high-quality hotel images, which really makes the app pop when you first open it.

Gap 5: Preventing App Crashes with Coroutines
**The Problem**: Early on, the app would crash with a `NetworkOnMainThreadException` whenever I tried to log in. I forgot that you can't do internet stuff on the main UI thread.
**The Solution**: I used Kotlin Coroutines to move all these heavy tasks to a background thread. By marking my API functions as `suspend` and calling them within a `viewModelScope.launch(Dispatchers.IO)` block, I ensured the app stays buttery smooth while it's doing the heavy lifting in the background.

User Stories and Use Cases

User Story 1: Browsing Hotels
**As a traveler, I want to see a list of nice hotels so I can decide where to stay.**
**Use Case: Browse Hotels**
•   **Actor**: Traveler
•   **Flow**:
    1.  I open the app and see a "Featured" carousel.
    2.  I click "See All" to get the full list.
    3.  I scroll through the hotels, checking out the photos and prices.
•   **Outcome**: The list scrolls smoothly, and images load in as I scroll.

User Story 2: Booking a Room
**As a registered user, I want to book a room for my upcoming trip.**
**Use Case: Make Booking**
•   **Actor**: Logged-in User
•   **Flow**:
    1.  I pick a hotel I like.
    2.  I hit "Book Now" and pick my dates.
    3.  I confirm the number of guests.
    4.  I tap "Confirm".
•   **Outcome**: The app saves my booking to the cloud and takes me back to the home screen.

User Story 3: Managing My Trips
**As a user, I want to see what bookings I have coming up and cancel them if my plans change.**
**Use Case: Manage Bookings**
•   **Actor**: User
•   **Flow**:
    1.  I go to my Profile and tap "My Bookings".
    2.  I see a list of my trips.
    3.  I realize I can't make one, so I hit the trash icon.
•   **Outcome**: The booking disappears from the list and is removed from the server.

Open Issues and Recommendations
There are still a few things I'd like to improve if I had more time.

**Current Issues:**
•   **Offline Booking**: Right now, if you're offline, you can't make a new booking. The app just errors out.
•   **Image Data Usage**: The app downloads images every time. It doesn't save them to the disk, which could eat up a user's data plan.

**Future Improvements:**
•   **Better Offline Support**: I'd like to use `WorkManager` to queue up bookings when offline and send them later when the internet comes back.
•   **Search Bar**: It would be great to be able to search for a specific hotel or filter by price.
•   **Real Payments**: Integrating something like Stripe would make this a real, usable product.

References
Google Developers. (n.d.). *Guide to app architecture*. Android Developers. https://developer.android.com/jetpack/guide

Google Developers. (n.d.). *Room persistence library*. Android Developers. https://developer.android.com/training/data-storage/room

Google Developers. (n.d.). *Coroutines on Android*. Android Developers. https://developer.android.com/kotlin/coroutines

Google Developers. (n.d.). *Navigation component*. Android Developers. https://developer.android.com/guide/navigation

Google Firebase. (n.d.). *Firebase Realtime Database REST API*. Firebase. https://firebase.google.com/docs/database/rest/start

Square. (n.d.). *Retrofit*. https://square.github.io/retrofit/
