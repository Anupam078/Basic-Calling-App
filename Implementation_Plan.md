# Implementation Plan: Basic Calling App (Kotlin)

This plan outlines the sequential steps to build the calling application, focusing on MVVM architecture, state-based UI transitions, and simulation logic.

## 1. Project Initialization
- [ ] **Step 1.1**: Create a new Android project in Android Studio.
    - Template: Empty Views Activity (or Empty Compose Activity for bonus).
    - Language: Kotlin.
    - Build System: Gradle (KTS).
- [ ] **Step 1.2**: Project Structure Setup.
    - Packages: `ui`, `viewmodel`, `data`, `utils`.
    - Dependencies: Add Navigation Component, ViewModel, and Coroutines.

## 2. Core Logic & State Management
- [ ] **Step 2.1**: Define **CallState** sealed class.
    - States: `Idle`, `Calling`, `Ringing`, `Active`, `Ended`.
- [ ] **Step 2.2**: Implement **CallSessionManager** (Singleton).
    - Hold a `MutableStateFlow<CallState>`.
    - Methods to transition between states.
    - Implement a simple timer using Kotlin Coroutines (`flow` or `while` loop with `delay`).

## 3. ViewModel Implementation
- [ ] **Step 3.1**: Create **MainViewModel**.
    - Expose `CallState` and `TimerValue` as `StateFlow`.
    - Methods: `onKeypadClick()`, `startCall()`, `endCall()`, `acceptCall()`, `rejectCall()`.
    - Buffer for the dialed number string.

## 4. UI Layer Development (XML/Compose)
- [ ] **Step 4.1**: **Dial Pad Screen**.
    - Grid layout for 0-9, *, #.
    - Display for the entered number.
    - Backspace and "Call" button logic.
- [ ] **Step 4.2**: **Outgoing/Incoming Screen**.
    - Conditional UI or separate Fragments for "Calling..." and "Ringing".
    - Display number/name.
    - "Accept" (for Incoming) and "End Call" (for both) buttons.
- [ ] **Step 4.3**: **Active Call Screen**.
    - Call timer display (formatted mm:ss).
    - Toggle buttons for Mute and Speaker.
    - Large red "End Call" button.

## 5. Simulation & Navigation
- [ ] **Step 5.1**: Implement Navigation transitions.
    - Use `NavController` to switch between fragments based on `CallState`.
- [ ] **Step 5.2**: Add Simulation Trigger.
    - Add a "Simulate Incoming" button on the Dial Pad (for testing purposes).
    - Transition to `Ringing` state after a 3-second delay.

## 6. Polishing & Verification
- [ ] **Step 6.1**: Add smooth animations between screen transitions.
- [ ] **Step 6.2**: Handle edge cases (back button behavior, rotating screen during call).
- [ ] **Step 6.3**: Run final verification tests.
