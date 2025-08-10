# PatientRecordTest-Umar
Android app that allows users (e.g., health workers) to manage a list of patients. The app support offline storage and sync with a dummy remote server (mock API).


## Project Setup steps
Steps on how i implemented this patient record project:

1. **Project Setup**  
   - I Created a new Android project using Kotlin in Android Studio i choose Kotling DSL since its the recommendle for gradle instead of groovy.
   - Configured Gradle and added necessary dependencies (Jetpack Compose, Hilt, Navigation, etc.).

2. **App Architecture**  
   - I Used MVVM architecture for separation of concerns.
   - I Created ViewModels for patient list and add/edit screens.

3. **Navigation**  
   - I Set up Jetpack Compose Navigation in `AppNavHost.kt` to handle screen transitions:
     - Patient list screen
     - Add patient screen
     - Edit patient screen (with patient ID argument)

4. **UI Screens**  
   - I design/implemented `PatientListScreen` to display all patients and handle navigation to add/edit screens.
   - I design/implemented `AddEditScreen` for adding or editing patient details, using state variables for form fields.

5. **State Management**  
   - I used `remember` and `mutableStateOf` for UI state in Compose.
   - I managed form data and selection (like gender) in ViewModel and Composable functions.

6. **Dependency Injection**  
   - I integrated Hilt for dependency injection.
   - I used `hiltViewModel()` to provide ViewModels to Composables.

7. **Data Handling**  
   - I created data models for patients.
   - I implemented logic in ViewModels to add, edit, and fetch patient records.

8. **Theme Switching (Bonus)**  
   - I added theme switching using Material Icons (`LightMode`, `DarkMode`).

9. **Final Touches**  
    - Cleaned up code, added comments, and ensured UI responsiveness.


## Libraries used
1. Jetpack compose
2. Room DB
3. Compose Navigation
4. Hilt
5. OKHTTP - Logging interceptor
6. Retrofit

## Any known issues or limitations.
1. I faced some challenges especially when adding libraries in dependency i was able ro resolve them.
