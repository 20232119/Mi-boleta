# 🐱 Mi Boleta Mobile Client (`boletav1`)

A native Android application built in Kotlin with Jetpack Compose that consumes the live **Aula Mobile REST API**. This app allows students to securely log in with their institutional credentials, view their student profile, access their full academic transcript with calculated averages, and track their attendance records.

---

## 📋 Requirements & Evaluation Compliance

| Status | Requirement / Criteria | Description |
| :---: | :--- | :--- |
| ✅ | **Functional Authentication** | Real login (`POST /api/v1/auth/login`), persistent Bearer Token in protected calls, and real server-side logout (`POST /api/v1/auth/logout`). |
| ✅ | **Academic Transcript & Averages** | Full grades view combining `assignments`, `submissions` (with grades and feedback), `examResults`, and `customGrades`, complete with a consolidated GPA summary card. |
| ✅ | **Student Profile View** | Displays the authenticated student's full name and matricula/username. |
| ✅ | **Attendance Tracking View** | Dedicated screen listing attendance records with translated color-coded badges (`PRESENT`, `ABSENT`, `LATE`, `EXCUSED`), unit details, and excuse reasons. |
| ✅ | **Custom UI/UX Design** | Custom *Cat Aesthetic* theme featuring a soft pastel pink color scheme, clean Material 3 cards, rounded corners, and clear visual hierarchy. |
| ✅ | **Visible Error Handling** | Real-time user feedback for invalid credentials (401), network connectivity issues, and automatic redirect to login upon token expiration. |
| ✅ | **Architecture & Clean Layers** | MVVM pattern (Repository + ViewModel + StateFlow) with distinct network, data, and UI layers. |
| ✅ | **Token Security** | Secure token persistence using Encrypted DataStore (never stored in plain text). |
| ✅ | **Documentation & Demo** | Comprehensive README with setup instructions, requirements breakdown, and execution steps. |

---

## 🛠️ Technical Stack

- **Language:** Kotlin
- **UI Toolkit:** Jetpack Compose & Material 3
- **Networking:** Retrofit2 & OkHttp3 with Bearer Token Interceptor
- **Serialization:** Gson
- **Storage:** Preferences DataStore (Secure local storage)
- **Architecture:** MVVM + Clean Architecture + StateFlow (`Loading / Success / Error`)

---

## ⚙️ API Configuration

- **Base URL:** `https://aula-mobile-itespf.vercel.app/`
- **Endpoints Consumed:**
  - `POST /api/v1/auth/login` — Authenticates credentials and retrieves session token.
  - `POST /api/v1/auth/logout` — Invalidates active session on the backend.
  - `GET /api/v1/grades` — Fetches complete student academic data (assignments, submissions, exam results, custom grades, attendances, and lessons).

---

## 💡 Notes on Features & Future Enhancements

### 1. PDF Export Feature
- **Status:** *Code commented out / Retained for future updates.*
- **Reason:** Local PDF generation and bitmap rendering consumed significant CPU and RAM resources, causing severe thermal throttling and overheating on the development machine. To ensure optimal app performance, stability, and fast build times during grading, the PDF export feature has been disabled/commented out and scheduled as a post-course enhancement.

### 2. Attendance Date Fields
- **Status:** *Omitted / Backend aligned.*
- **Reason:** The live endpoint (`GET /api/v1/grades`) does not return a timestamp or date string within the `attendances[]` array. Rather than hallucinating or hardcoding client-side mock dates, the attendance cards strictly follow the official API schema by identifying classes via `lesson.title`, `lesson.number`, and `lesson.unit`. Date parsing logic was also excluded to minimize background processing overhead on constrained hardware.

---

## 🚀 How to Build and Run

1. **Clone the Repository:**
   ```bash
   git clone https://github.com/workoriented2025-create/Mi-boleta.git
   ```
2. **Open in Android Studio:**
   - Launch Android Studio (Ladybug or newer recommended).
   - Select `Open` and navigate to the project root folder.
3. **Sync Gradle:**
   - Wait for the Gradle sync to complete successfully.
4. **Run the App:**
   - Connect an Android device or emulator (API 28+).
   - Press `Run 'app'`.

---

© 2026 ITESPF - Final Project for PCO-113
