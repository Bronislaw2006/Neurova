# NEUROVA

NEUROVA is a Flutter-based mental wellbeing and digital healthcare application designed for emotional self-checks, guided coping tools, assessment workflows, and professional support. The app supports patient journeys, clinician workflows, and administrative review in a single platform.

## Project purpose

The application is built to help users:
- track mood, sleep, and emotional wellbeing
- complete structured self-assessments such as PHQ-9, GAD-7, ISI, and stress screening
- access AI-based wellbeing guidance with crisis safety limits
- discover licensed psychologists and counsellors
- schedule appointments and consultations
- review progress reports and patient history from professional/admin views

---

## Tech stack used in this project

### Frontend / app framework
- Flutter SDK
- Dart
- Material Design 3
- Custom UI theme and reusable widgets

### Core libraries and packages
- `google_fonts` for typography
- `intl` for date/time formatting and display
- `fl_chart` for mood, sleep, and progress charts
- `shared_preferences` for local persistence
- `cupertino_icons` for platform-style icons

### App architecture / state management
- `ChangeNotifier` via `AppState`
- `ListenableBuilder` used in `main.dart` to rebuild UI when app state changes
- Screen-based navigation with `MaterialPageRoute`

### Platform support
This project is configured for cross-platform Flutter development, including:
- Android
- iOS
- Web
- Linux
- macOS
- Windows

### Build tooling
- Gradle (Android)
- Flutter build pipeline
- Android Studio / VS Code compatible workflow

### Design system
- Custom palette built around navy, sage, cream, peach, lavender, and soft accent colors
- Typography based on Google Fonts Plus Jakarta Sans
- Rounded card-based layouts and calming clinical visuals

---

## App workflow: how the application works

### 1. App launch and onboarding
When the app starts, `main.dart` runs and creates the root `NeurovaApp`.

The application flow is:
1. Splash screen
2. Welcome screen
3. Role selection
4. Privacy consent
5. How it works overview
6. Sign in or create account
7. OTP verification
8. Home dashboard for the selected role

The app begins with no logged-in user and routes through onboarding until consent and authentication are complete.

### 2. Role-based login flow
The app supports four roles:
- Patient
- Psychologist
- Counsellor
- Admin

This is handled in `AppState`, which keeps the active user and selected role. The `login()` and `quickSwitchRole()` methods switch between demo personas and load the corresponding data set.

### 3. User dashboard and wellbeing tracking
For the patient flow, the home screen displays:
- greeting banner
- mood check-in card
- daily wellness insights
- assessment shortcuts
- AI guide access
- appointment summaries
- sleep and trend widgets

Users can log mood using a mood selector and record a daily check-in. The mood entries are added to the in-memory state and made available to charts and trend screens.

### 4. Assessments and scoring
The project includes structured clinical screening tools:
- PHQ-9
- GAD-7
- PCL-5 / stress screening
- ISI / sleep assessment
- wellbeing and resilience check

The assessment data model is defined in `lib/data/models/assessment_model.dart` and the scoring logic in `lib/core/utils/scoring_engine.dart`.

When a user answers assessment questions:
- each answer is stored in the active answers map
- the app moves through questions one by one
- at completion, the total score is calculated
- the score is interpreted using clinically-inspired thresholds
- the result is saved to the assessment results list

### 5. AI wellbeing guide
The AI guide is implemented through `AiSafetyEngine` and is designed for supportive, non-diagnostic guidance.

It helps with:
- breathing techniques
- stress and anxiety reflections
- sleep hygiene suggestions
- general emotional wellbeing support

Safety rules are enforced:
- crisis keywords trigger emergency guidance and helpline instructions
- diagnosis requests are redirected away from AI diagnosis
- medication prescriptions are blocked

Emergency support includes:
- Tele-MANAS: 14416
- Tele-MANAS toll-free: 1800-891-4416
- Emergency: 112

### 6. Professional support and booking
Patients can browse professionals, view profiles, and schedule consultations.

This includes:
- professional discovery screen
- profile screen with bio, rating, specialization, and consultation fee
- date and time selection
- booking confirmation
- consultation flow

The data is drawn from seed profiles and stored in the app state.

### 7. Consultation and chat flows
The app includes communication features for users and professionals:
- direct chat between patient and clinician
- video consultation screen
- reports screen
- appointment status tracking

### 8. Professional and admin roles
The app further expands to role-specific dashboards:

#### Psychologist / counsellor views
- patient list and queue
- patient overview summaries
- therapy goals and resource libraries
- session notes and appointment scheduling
- assessment review panels

#### Admin view
- user directory management
- platform analytics
- clinician approval/verification screens
- assessment overview
- system settings and persona switcher

---

## Project architecture

The app follows a grouped feature-first Flutter structure with a shared state layer.

```text
NEUROVA/
├── android/                    # Android native settings and Gradle project files
├── ios/                       # iOS project files
├── linux/                     # Linux desktop support
├── macos/                     # macOS desktop support
├── windows/                   # Windows desktop support
├── web/                       # Web support
├── assets/
│   ├── images/
│   └── prototype/             # UI prototype screenshots / reference boards
├── lib/
│   ├── core/
│   │   ├── constants/
│   │   │   └── app_constants.dart
│   │   ├── theme/
│   │   │   ├── app_colors.dart
│   │   │   └── app_theme.dart
│   │   └── utils/
│   │       ├── ai_safety_engine.dart
│   │       └── scoring_engine.dart
│   ├── data/
│   │   ├── models/
│   │   │   ├── appointment_model.dart
│   │   │   ├── assessment_model.dart
│   │   │   ├── clinical_model.dart
│   │   │   ├── message_model.dart
│   │   │   ├── mood_model.dart
│   │   │   ├── notification_model.dart
│   │   │   ├── sleep_model.dart
│   │   │   └── user_model.dart
│   │   ├── app_state.dart
│   │   └── seed_data.dart
│   ├── features/
│   │   ├── admin/
│   │   ├── notifications/
│   │   ├── onboarding_auth/
│   │   ├── professional/
│   │   └── user/
│   ├── shared/
│   │   └── widgets/
│   │       ├── charts/
│   │       ├── botanical_emblem.dart
│   │       ├── mood_selector.dart
│   │       ├── neurova_bottom_bar.dart
│   │       ├── neurova_button.dart
│   │       ├── neurova_text_field.dart
│   │       ├── neurova_top_bar.dart
│   │       └── sleep_arc_gauge.dart
│   └── main.dart
├── analysis_options.yaml
├── pubspec.yaml
├── README.md
├── .gitignore
└── test/
```

### Main architectural pattern
- `main.dart` creates the app and root navigation flow
- `AppState` acts as the central in-app state container for user session, role, mood logs, assessments, appointments, notifications, and support plans
- screen modules are separated by feature area
- shared widgets are reused across screens for consistent visual design
- seed data provides demo profiles and example assessment content so the product can be demonstrated immediately

---

## Data and state model overview

The project uses strongly typed model classes for core records, including:
- `UserModel`
- `AssessmentResult`
- `AssessmentQuestion`
- `MoodEntry`
- `SleepEntry`
- `AppointmentModel`
- `Message`
- `SessionNote`
- `SupportPlan`
- `NotificationModel`

These are fed from `seed_data.dart` and stored in app state for display and interactions across screens.

---

## Practical user experience

A normal patient journey in NEUROVA looks like this:
1. Launch app and complete onboarding
2. Choose patient role
3. Sign in or demo-login
4. Land on the home dashboard
5. Check mood or sleep status
6. Complete an assessment
7. Review results and meaning of the score
8. Use the AI wellbeing guide for coping exercises
9. Browse professionals and book a consultation
10. Continue chats, appointments, and personal progress tracking

A professional/admin workflow is similar but focused on patient review, care planning, scheduling, and platform oversight.

---

## Run the app locally

From the project root:

```bash
flutter pub get
flutter run
```

Or target a specific device:

```bash
flutter devices
flutter run -d emulator-5554
```

---

## Summary

NEUROVA is a complete wellness and mental healthcare prototype built with Flutter. It combines emotional tracking, guided self-care, AI safety guardrails, structured assessments, clinician support, and admin oversight into a cohesive, role-based healthcare experience.

This README documents the actual technology stack, workflow, and application structure used in the project codebase.
