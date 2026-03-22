# System Design: Basic Calling App

## 1. Requirement Analysis
The app is a state-driven mobile utility. The primary complexity lies in managing the transitions between call states and ensuring the UI reflects the current state accurately.

## 2. State Machine Design
The system transitions based on user actions and simulated events:

| Current State | Event | Next State | Action |
| --- | --- | --- | --- |
| **IDLE** | Dial + Call Button | **CALLING** | Navigate to Outgoing Screen |
| **CALLING** | UI Timeout (Mock) | **ACTIVE** | Start Timer |
| **CALLING** | End Call Button | **IDLE** | Navigate back to Dial Pad |
| **IDLE** | Trigger Incoming | **RINGING** | Navigate to Incoming Screen |
| **RINGING** | Accept | **ACTIVE** | Start Timer |
| **RINGING** | Reject | **IDLE** | Cleanup & Return |
| **ACTIVE** | End Call | **ENDED -> IDLE** | Stop Timer & Reset |

## 3. Class Design

### 3.1 CallSessionManager (Singleton)
- **Properties**: `currentStatus: StateFlow<CallState>`, `callDuration: StateFlow<Long>`.
- **Methods**: `startCall()`, `receiveCall()`, `accept()`, `hangup()`.
- **Timer**: Uses a `java.util.Timer` or `kotlinx.coroutines.delay` loop to increment call duration every second.

### 3.2 UI Components
- **KeypadGrid**: A reusable layout of buttons (0-9, *, #).
- **ControlBar**: A custom view for End, Mute, and Speaker buttons.
- **TimerDisplay**: A formatted text view showing `mm:ss` or `hh:mm:ss`.

## 4. UI/UX Flow
1. **Initial State (Dial Pad)**: Clean, numeric-focused UI.
2. **Call Sequence**: Smooth alpha/fade transitions between "Calling" and "Active".
3. **Active Call State**: Prominent "End Call" button (red) to ensure accessibility.
4. **Mock Simulation**: Use a hidden button or "long-press" on a specific key (e.g., #) to trigger the Incoming Call simulation for testing.

## 5. Error Handling & Edge Cases
- **Empty Number**: Call button should be disabled if the input field is empty.
- **Back Button**: System "Back" during an active call should either minimize the UI (PiP) or stay on the call screen (if navigation is restricted). For MVP, restricting navigation is simpler.
- **Multiple Calls**: Since this is a basic app, we assume only one active call session at a time. The system resets if a new flow starts.

## 6. Scalability (Future Enhancements)
- **Contact Integration**: Fetching real contacts from the Android Contacts Provider.
- **Persistent Call Log**: Room Database to store history of made/received calls.
- **Real Call Integration**: Using `TelecomManager` for actual SIM-based calling (requires permissions and system-level integration).
