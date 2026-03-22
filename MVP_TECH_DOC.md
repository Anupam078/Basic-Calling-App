# MVP Technical Documentation: Basic Calling App

## 1. Project Stack
- **Languages**: Kotlin 1.9+, Java 17.
- **Min SDK**: 24 (Nougat).
- **Target SDK**: 34+.
- **Build System**: Gradle (KTS).
- **UI Framework**: XML Layouts / Jetpack Compose.
- **State Flow**: Kotlin Flows / LiveData.

## 2. Component Design

### 2.1 Screen State Machine
A `CallState` enum or sealed class to manage UI transitions:
```kotlin
sealed class CallState {
    object Idle : CallState()
    data class Calling(val number: String) : CallState()
    data class Ringing(val callerName: String) : CallState()
    data class Active(val startTime: Long) : CallState()
    object Ended : CallState()
}
```

### 2.2 ViewModel Lifecycle
The `MainViewModel` handles transitions:
- `onCallButtonClicked(number: String)`: Idle -> Calling.
- `onIncomingCallTriggered()`: Idle -> Ringing (Mock).
- `onAcceptCall()`: Ringing -> Active.
- `onEndCall()`: Any -> Idle/Ended.

### 2.3 Fragments / Navigation
- `DialPadFragment`: Interactive number input and Call trigger.
- `OngoingCallFragment`: Handles both "Calling" and "Active" UI states (can be unified or separate).
- `IncomingCallFragment`: Overlay or dedicated screen for ringing state.

## 3. Storage & Data Persistence
- **No Database required**: All call history or active session data is in-memory for MVP.
- **SharedPreferences**: Optional for storing the "Last Dialed Number".

## 4. Resource Optimization
- **Vector Assets**: Use SVGs for keypad icons and control buttons.
- **Lifecycle Awareness**: Ensure the call timer stops when the app is killed or the session ends.

## 5. Mocking the Calling Process
To simulate delay and state transitions without backend interaction:
- **Delay Coroutine**: `delay(2000)` to transition from `CALLLING` to `ACTIVE` (simulating someone picking up).
- **Mock Incoming Call**: A simple Button or Handler to trigger the `RINGING` state.

## 6. Implementation Checklist
- [ ] Setup Splash Screen and Main Navigation.
- [ ] Implement DialPad UI with `0-9, *, #`.
- [ ] Create `MainViewModel` with the `CallState` Reactive Stream.
- [ ] Design the Outgoing, Incoming, and Active call screens.
- [ ] Handle "End Call" action from all screens.
- [ ] Unit tests for `CallState` transitions in ViewModel.
