# COS30017 Software Development for Mobile Devices - Learning Reflection

**Student Name:** Vu Ba Hien
**Student ID:** 104995634

## Introduction
Entering COS30017, I had some programming experience, but the mobile ecosystem felt like a different beast entirely. My goal wasn't just to pass the unit but to understand *how* mobile apps actually work under the hood—beyond just dragging and dropping UI elements. Over the course of the semester, I’ve moved from writing simple "Hello World" apps in Kotlin to building a complex, cloud-integrated Hotel Booking system. This reflection outlines my journey, how I met the learning outcomes, and where I plan to go next.

## How did you approach this unit?
My approach to this unit was "build to learn." Instead of just watching the lectures (like Module 2 on Kotlin or Module 4 on Lifecycles) passively, I tried to implement the concepts immediately.
For example, when we covered **Module 3 (Building Blocks)** and **Module 5 (UX for Mobile Devices)**, I didn't just read about XML layouts; I started sketching the UI for my assignment early. I treated the weekly tutorials not as isolated tasks, but as building blocks for the final assignment. If a tutorial covered `RecyclerView` (Module 7), I immediately thought, "How can I use this for my Hotel List?" This practical, project-first mindset helped me connect the theoretical dots—like why we need ViewModels—to actual problems, like screen rotation wiping out my data.

## Meeting the Unit Learning Outcomes (ULOs)

### ULO 1: Create software applications that function correctly on mobile devices
I met this outcome by progressively building more complex applications, culminating in Assignment 3.
*   **Key Work**: The **Hotel Booking App**.
*   **Evidence**: Starting from **Module 1 (Getting Started)**, I set up the Android Studio environment and learned to debug on emulators. By applying **Module 2 (Introducing Kotlin)**, I wrote type-safe, concise code for the backend logic. The final app runs smoothly on various device sizes, handles errors gracefully (like network timeouts), and follows standard Android conventions.

### ULO 2: Apply user interface design principles to mobile applications
**Module 5 (UX for Mobile Devices)** was crucial here. I learned that mobile UI isn't just about making things look "pretty"—it's about usability and ergonomics.
*   **Key Work**: The custom "Square" design system in Assignment 3.
*   **Evidence**: I moved away from the default Material Design roundness to create a distinct brand identity (White/Orange theme). I used **ConstraintLayout** (from Module 3) to ensure the UI adapted to different screen densities. I also implemented visual feedback (like the custom "pressed" state on buttons) to improve the tactile feel of the app, directly applying the "Interaction Mapping" concepts from the lectures.

### ULO 3: Implement data persistence and communication between activities
This was the most technically challenging outcome, covered in **Module 4 (State)** and **Module 6 (Communicating Between Activities)**.
*   **Key Work**: The **Room Database** and **Firebase Sync**.
*   **Evidence**: I implemented `SharedPreferences` (Module 4) to manage user sessions, ensuring they stayed logged in. For complex data, I used **Room** to persist bookings locally. I also mastered passing data between Fragments using **Bundles** and the **Navigation Component** (an evolution of the Intents covered in Module 6), allowing me to pass a `Hotel` object from the list to the detail view seamlessly.

## Challenges and Unexpected Discoveries
The most challenging aspect was the **Activity Lifecycle** (Module 4). Coming from a web/desktop background, I expected variables to just "stay there."
*   **The Shock**: I remember testing my app, rotating the screen, and watching my entire form disappear. It was frustrating but eye-opening.
*   **The Lesson**: It forced me to understand that mobile devices are resource-constrained and aggressive about killing processes. Learning to use `ViewModel` and `LiveData` wasn't just a "best practice"—it was a survival necessity for the app.
*   **Comparison**: In previous units like Web Development, state is often handled by the server or a simple session cookie. In Android, *I* am responsible for saving the state every time the user so much as blinks (or rotates the phone). It made me a much more disciplined programmer.

## Exploration Beyond the Unit
While the unit provided a solid foundation, I wanted to push further into **Cloud Integration**, specifically in the context of ULO 3 (Data Persistence).
*   **What I Explored**: The unit covered local persistence well, but I wanted real-time cloud sync. I explored **Firebase Realtime Database** using its **REST API** with Retrofit, rather than the standard SDK.
*   **Why**: I wanted to understand how mobile apps talk to generic RESTful backends, a skill that is transferable to any backend (AWS, Azure, etc.), not just Firebase. This required me to learn about **Coroutines** and **Asynchronous Programming** much deeper than the basic tutorials covered, as I had to manage background threads to prevent UI freezing.

## Key Takeaway
My key takeaway is that **mobile development is fundamentally about empathy for the user's context**. It's not enough to write code that calculates the right answer; you have to write code that respects the user's battery, data plan, and attention span. Whether it's saving their place when they get a phone call (Lifecycle) or making buttons large enough to tap with a thumb (UX), good mobile development is about handling the chaos of the real world gracefully.

## Conclusion
COS30017 has been one of the most practical units I've undertaken. It bridged the gap between theoretical Java/Kotlin knowledge and building tangible, usable products. By struggling through lifecycle bugs and wrestling with RecyclerView adapters, I've gained not just technical skills, but a mindset for building robust, user-centric software. I feel confident now to take on more advanced mobile challenges in the future.
