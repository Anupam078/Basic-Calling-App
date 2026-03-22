# Product Requirements Document (PRD): Basic Calling App

## 1. Overview
The **Basic Calling App** is a simple Android application built with Kotlin to demonstrate core Android fundamentals, UI handling, and state management. The app simulates a standard calling experience with screens for dialing, calling, receiving, and managing active calls.

## 2. Target Audience
- Technical reviewers/internship evaluators checking Android development skills.
- Developers looking for a clean implementation of a state-based UI flow in Android.

## 3. Key Features

### 3.1 Dial Pad Screen
- **Numeric Keypad**: Standard 0–9, *, # keys.
- **Input Display**: Real-time display of the number entered.
- **Backspace**: Option to delete characters from the input field.
- **Call Button**: Navigates to the Outgoing Call Screen with the entered number.

### 3.2 Outgoing Call Screen
- **Dialed Number**: Display the number passed from the Dial Pad.
- **Call Status**: Show "Calling..." indicating the call initiation phase.
- **End Call**: Button to terminate the call and return to the Dial Pad.

### 3.3 Incoming Call Screen
- **Trigger**: Simulation mechanism (e.g., UI button or timed delay) to trigger an incoming call.
- **Caller Info**: Show a mock caller name or number.
- **Accept Button**: Transition to the Active Call Screen.
- **Reject Button**: End the call flow and return to the Idle (Dial Pad) state.

### 3.4 Active Call Screen
- **Call Timer**: Chronometer starting from 00:00 when the call is accepted.
- **Mute Toggle**: Visual UI toggle for microphone status.
- **Speaker Toggle**: Visual UI toggle for speakerphone status.
- **End Call**: Button to terminate the session.

## 4. State Management
The application must handle the following lifecycle/call states:
- **Idle**: App is open at the Dial Pad, waiting for input.
- **Calling**: Outgoing call flow initiated.
- **Ringing**: Incoming call simulation active.
- **Active**: Call is connected and timer is running.
- **Ended**: Call session finished, cleanup and return to Idle.

## 5. Non-Functional Requirements
- **Language**: Kotlin.
- **UI Architecture**: MVVM (Model-View-ViewModel).
- **Navigation**: Clean transitions between Fragments/Activities.
- **Responsiveness**: Smooth UI on various screen sizes.
- **Clean Code**: SOLID principles and readable structure.

## 6. Constraints & Exclusions
- **No Backend**: All data and simulations are local.
- **No Real SIM Integration**: SIM connectivity is NOT required (SIM management is complex and out of scope).
- **UI Focus**: Emphasis is on the flow and state handling.
