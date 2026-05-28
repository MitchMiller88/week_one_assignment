# CSC 300 – Week 1 Assignment: Part 1
## Functional and Non-Functional Requirements

---

## (a) Desktop Virtual Calculator

### Functional Requirements
- The system shall allow the user to enter numeric input using the mouse by clicking on-screen buttons.
- The system shall allow the user to enter numeric input using the keyboard (number keys, operators, Enter, Backspace).
- The system shall support basic arithmetic operations: addition (+), subtraction (−), multiplication (×), and division (÷).
- The system shall display the current input and result on an on-screen display area.
- The system shall support a clear (C) function to reset the current calculation.
- The system shall handle decimal point input for floating-point calculations.
- The system shall display an error message when division by zero is attempted.

### Non-Functional Requirements
- **Performance:** The system shall respond to any user input within 100 milliseconds.
- **Usability:** The system shall provide a user-friendly interface that resembles a physical calculator, conforming to standard desktop GUI conventions.
- **Reliability:** The system shall not crash or produce incorrect results for any valid numeric input.
- **Portability:** The system shall run on Windows, macOS, and Linux operating systems.
- **Accessibility:** Button labels shall use a minimum font size of 14pt for readability.
- **Security:** The system does not store or transmit any user data.

---

## (b) Telephone Answering Machine

### Functional Requirements
- The system shall automatically answer incoming calls after a configurable number of rings.
- The system shall play a pre-recorded outgoing greeting message to the caller.
- The system shall record the caller's voice message after the greeting.
- The system shall store recorded messages with a timestamp (date and time of the call).
- The system shall allow the user to play back recorded messages.
- The system shall allow the user to delete individual messages or all messages.
- The system shall indicate the number of new (unheard) messages to the user.
- The system shall allow the user to record and update the outgoing greeting message.

### Non-Functional Requirements
- **Performance:** The system shall begin recording the caller's message within 1 second of the greeting ending.
- **Capacity:** The system shall store a minimum of 30 messages totaling up to 60 minutes of audio.
- **Reliability:** The system shall not lose stored messages due to a power interruption (messages persisted to non-volatile storage).
- **Usability:** Playback and delete controls shall be accessible via clearly labeled physical buttons or a simple on-screen interface.
- **Audio Quality:** Recorded messages shall be stored at sufficient quality to be clearly intelligible upon playback.
- **Security:** The system shall provide an optional PIN to prevent unauthorized access to stored messages.

---

## (c) Web-Based Email System

### Functional Requirements
- The system shall allow registered users to compose and send email messages to one or more recipients.
- The system shall allow users to receive and view incoming email messages in an inbox.
- The system shall allow users to reply to and forward email messages.
- The system shall allow users to delete email messages and move them to a trash folder.
- The system shall allow users to organize messages using folders or labels.
- The system shall support file attachments (documents, images, etc.) in outgoing and incoming messages.
- The system shall provide a search capability to find messages by sender, subject, date, or keyword.
- The system shall provide a spam/junk mail filter that automatically flags or redirects suspected spam.
- The system shall allow users to create and manage a personal contacts/address book.
- The system shall notify the user of new incoming messages.

### Non-Functional Requirements
- **Performance:** The system shall load the user's inbox within 3 seconds under normal network conditions.
- **Scalability:** The system shall support a minimum of 10,000 concurrent users without degradation in performance.
- **Security:** All communications between the client and server shall be encrypted using TLS (HTTPS). User passwords shall be stored using a strong hashing algorithm (e.g., bcrypt).
- **Availability:** The system shall maintain 99.9% uptime, allowing no more than ~8.7 hours of unplanned downtime per year.
- **Usability:** The system shall provide a user-friendly interface compatible with modern web browsers (Chrome, Firefox, Safari, Edge) without requiring browser plug-ins.
- **Storage:** Each user account shall be allocated a minimum of 15 GB of storage for messages and attachments.
- **Compatibility:** The system shall support access from desktop browsers, mobile browsers, and smartphone applications (iOS and Android).
