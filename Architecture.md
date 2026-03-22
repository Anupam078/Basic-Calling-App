# Architecture: Basic Calling App

## 1. Overview
The architecture of the **Basic Calling App** follows the **MVVM (Model-View-ViewModel)** pattern. This ensures a clean separation of concerns, making the app easier to test, maintain, and scale.

## 2. High-Level Components

### 2.1 View (UI Layer)
- **Activities/Fragments**: Responsibilities include UI rendering and handling user interactions (e.g., button clicks).
- **Jetpack Compose (Optional Bonus)**: If used, the UI is built declaratively. Otherwise, XML layouts or traditional Views are used.

### 2.2 ViewModel (Presentation Layer)
- Acts as a bridge between the View and the Domain/Data layers.
- Uses **LiveData** or **StateFlow** to expose call states (Idle, Calling, Active, etc.) to the View.
- Contains the logic for transition between states (e.g., starting a timer when a call is accepted).

### 2.3 Domain/Model (Business Logic)
- **CallSessionManager**: A central singleton or injected component that manages the "Call State Machine".
- **CallState (Enum/Sealed Class)**: Defines the possible states: `IDLE`, `CALLING`, `RINGING`, `ACTIVE`, `ENDED`.
- **TimerService**: A utility to manage the call duration timer.

## 3. Communication Flow

1. **Input**: User clicks "Call" on the Dial Pad.
2. **Action**: View notifies the ViewModel of the initiation.
3. **State Change**: ViewModel updates the `CallSessionManager`, changing state from `IDLE` to `CALLING`.
4. **React**: View observes the state change and navigates/updates the UI to the Outgoing Call Screen.
5. **Timer**: Upon switching to `ACTIVE`, the ViewModel starts a background timer, updating a flow of time (ticks) observed by the UI.

## 4. Navigation Strategy
- **Navigation Component**: Recommended for handling transitions between Dial Pad, Outgoing, Incoming, and Active screens.
- **Deep Linking (Optional)**: Can be used to trigger the Incoming Call flow from external sources (e.g., a notification).

## 5. Dependency Injection (DI)
- For a basic app, manual DI or **Koin**/**Hilt** can be used to provide the `CallSessionManager` and `ViewModelFactory`.

---

### Component Diagram (Conceptual)
```mermaid
graph TD
    UI[View - Fragment/Compose] -->|Observe State| VM[ViewModel]
    VM -->|Update State| CSM[CallSessionManager]
    CSM -->|Manage Timer| TS[TimerService]
    VM -->|Fetch/Set| CSM
    UI -->|User Input| VM
```
