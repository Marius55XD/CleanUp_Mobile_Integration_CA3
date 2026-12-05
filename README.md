
# CleanUp – Android Mobile Application

## Description

CleanUp is an Android app that we developed for our Mobile Integration CA3 project

We used Kotlin and Jetpack Compose to create an app that helps users organise their household cleaning tasks. Users can add tasks, choose rooms and dates, set priorities, and keep track of their cleaning progress.

## Implemented Features

| Feature | Description | Topic |
|---|---|---|
| **Home Screen and Calendar** | Displays a monthly calendar, Scheduled cleaning tasks for the selected date and cleaning progress. | Composable Functions, Adaptive Layouts |
| **Add Cleaning Tasks** | Allows users to create tasks by entering name, which room, the date, setting the priority which are low, medium and High | Jetpack Compose, Material Design |
| **My Cleaning Tasks** | Displays cleaning tasks grouped by weekday using scrollable cards | Lazy Column, Card UI |
| **Task Completion** | Users can tick a checkbox when they finish a task then it will display done | State Management, Animation |
| **Cleaning Progress** | We added an animated progress bar that updates when users complete their cleaning tasks | Animation |
| **Delete Tasks** | We added a bin button that lets users delete tasks confirming they want to remove them | Room Database, Material Design |
| **Room Database** | We used Room to save cleaning tasks and their completion status, so the information stays saved when the app is closed | Room Database, Architecture Components |
| **Mock Json data** | We created a JSON file on GitHub containing sample cleaning tasks. The app uses Retrofit to download the data and save it into room. | Retrofit, Room Database |
| **Cleaning Tips** | We created a separate JSON file containing cleaning tips and used Retrofit to retrieve and display them | Retrofit |
| **Room Images** | We used Coil to load images for different rooms when adding cleaning tasks | Coil |
| **Navigation** | We added bottom navigation between Home, Tasks, Add task and settings | Navigation Compose |
| **Dark Mode** | We added a setting that lets users switch between light and dark mode | Material Design |
| **ViewModel and Logging** | We used ViewModel and StateFlow to manage task data and Android log to record app actions | Architecture Components, Logging |

## Contributions

| Contributor | Contributions |
|---|---|
| **Marius** | Home Screen, Tasks Screen, Animations, ViewModel, Retrofit |
| **Gvidonas** | Navigation, Dark Mode, Logging, Add Task Screen, Settings Page, Coil |
| **Together** | Room Database, Delete Task Function, LazyColumn and Cards, ReadMe |
