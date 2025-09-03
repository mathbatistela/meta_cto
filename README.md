# Feature Voting System

A full-stack feature voting application with Django REST Framework backend and native Android frontend. Users can view, create, and upvote feature requests.

## 📋 Project Overview

This system consists of two main components:
- **Backend**: Django REST Framework API with SQLite database
- **Frontend**: Native Android application using MVVM architecture

## 🏗️ Architecture

### Backend (Django REST Framework)
- **Framework**: Django 5.2.6 with Django REST Framework
- **Database**: SQLite (default)
- **Dependency Management**: Poetry
- **API Design**: RESTful endpoints with CORS support

### Frontend (Native Android)
- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **UI**: Traditional Android Views with Material Design
- **Network**: Retrofit with Gson converter
- **Target SDK**: API 34

## 🚀 Features

### Core Functionality
- ✅ **View Features**: List all feature requests ordered by creation date
- ✅ **Create Features**: Add new feature requests with title and description
- ✅ **Upvote Features**: Vote for features to show preference
- ✅ **Real-time Updates**: UI automatically refreshes after operations

### Technical Features
- ✅ **CORS Configuration**: Supports cross-origin requests
- ✅ **Error Handling**: Graceful handling of network errors
- ✅ **Loading States**: Visual feedback during API calls
- ✅ **Material Design**: Modern Android UI components

## 📁 Project Structure

```
feature-voting-system/
├── backend/                          # Django REST Framework API
│   ├── feature_voting/              # Django project
│   │   ├── settings.py              # Project configuration
│   │   └── urls.py                  # Main URL routing
│   ├── features/                    # Features app
│   │   ├── models.py                # Feature data model
│   │   ├── serializers.py          # DRF serializers
│   │   ├── views.py                 # API views
│   │   └── urls.py                  # App URL routing
│   ├── manage.py                    # Django management
│   ├── pyproject.toml              # Poetry dependencies
│   └── db.sqlite3                  # SQLite database
├── frontend/                        # Android application
│   └── app/
│       ├── src/main/java/com/example/featurevotingapp/
│       │   ├── MainActivity.kt      # Main activity
│       │   ├── Feature.kt           # Data model
│       │   ├── ApiService.kt        # Retrofit API interface
│       │   ├── NetworkClient.kt     # Network client singleton
│       │   ├── FeatureRepository.kt # Data repository
│       │   ├── FeatureViewModel.kt  # ViewModel
│       │   └── FeatureAdapter.kt    # RecyclerView adapter
│       └── src/main/res/
│           ├── layout/
│           │   ├── activity_main.xml    # Main layout
│           │   └── item_feature.xml     # Feature item layout
│           └── values/strings.xml       # String resources
└── README.md                        # This file
```

## 🛠️ Installation & Setup

### Prerequisites
- **Python 3.13+**
- **Poetry** (for Python dependency management)
- **Android Studio** (for Android development)
- **Git**

### Backend Setup

1. **Navigate to backend directory:**
   ```bash
   cd backend
   ```

2. **Install dependencies with Poetry:**
   ```bash
   poetry install
   ```

3. **Run database migrations:**
   ```bash
   poetry run python manage.py migrate
   ```

4. **Start the development server:**
   ```bash
   poetry run python manage.py runserver 127.0.0.1:8000
   ```

   The API will be available at: `http://127.0.0.1:8000/`

### Frontend Setup

1. **Open Android Studio**

2. **Import the project:**
   - Open `frontend/` directory in Android Studio

3. **Sync dependencies:**
   - Click "Sync Now" when prompted
   - Or go to File → Sync Project with Gradle Files

4. **Run the app:**
   - Connect an Android device or start an emulator
   - Click Run or press Shift+F10

## 📡 API Documentation

### Base URL
```
http://127.0.0.1:8000/api/
```

### Endpoints

#### Get All Features
```http
GET /api/features/
```
**Response:**
```json
[
  {
    "id": 1,
    "title": "Dark Mode",
    "description": "Add dark mode support to the application",
    "upvotes": 5,
    "created_at": "2025-09-03T14:38:39.802558Z"
  }
]
```

#### Create New Feature
```http
POST /api/features/
Content-Type: application/json

{
  "title": "Feature Title",
  "description": "Feature description"
}
```

#### Upvote Feature
```http
POST /api/features/{id}/upvote/
```

## 📱 Android App Features

### User Interface
- **Material Design**: Modern UI with cards and floating action button
- **RecyclerView**: Efficient scrolling list of features
- **Dialog Interface**: Clean form for adding new features
- **Loading States**: Progress indicators during network operations

### Technical Implementation
- **MVVM Architecture**: Clean separation of concerns
- **LiveData**: Reactive UI updates
- **Retrofit**: Type-safe HTTP client
- **Repository Pattern**: Centralized data access

## 🔧 Configuration

### Backend Configuration
The Django settings include:
- CORS enabled for local development
- SQLite database (can be changed in settings.py)
- DEBUG mode enabled (disable for production)

### Android Configuration
- **Base URL**: `http://127.0.0.1:8000/`
- **Network timeout**: Default Retrofit settings
- **Target SDK**: API 34 (Android 14)

## 🧪 Testing

### Backend Testing
```bash
cd backend
poetry run python manage.py test
```

### Manual API Testing
Use curl or Postman to test endpoints:
```bash
# Get features
curl http://127.0.0.1:8000/api/features/

# Create feature
curl -X POST http://127.0.0.1:8000/api/features/ \
  -H "Content-Type: application/json" \
  -d '{"title": "Test Feature", "description": "Test description"}'

# Upvote feature
curl -X POST http://127.0.0.1:8000/api/features/1/upvote/
```

## 📋 Development Notes

### Backend Dependencies
- `django`: Web framework
- `djangorestframework`: REST API framework
- `django-cors-headers`: CORS support

### Android Dependencies
- `androidx.constraintlayout`: Layout system
- `com.google.android.material`: Material Design components
- `androidx.recyclerview`: List component
- `androidx.lifecycle`: ViewModel and LiveData
- `com.squareup.retrofit2`: HTTP client
- `com.google.code.gson`: JSON serialization

## 🚦 Troubleshooting

### Common Issues

1. **CORS errors**: Make sure the backend CORS settings include your frontend URL
2. **Network errors**: Verify the backend is running on the correct port
3. **Build errors**: Clean and rebuild the Android project
4. **Database issues**: Run `poetry run python manage.py migrate`

### Port Configuration
- **Backend**: `http://127.0.0.1:8000/`
- **For Android Emulator**: Update NetworkClient.kt to use `http://10.0.2.2:8000/`

## 📄 License

This project is created for educational purposes.

## 👥 Contributing

This is a demonstration project. Feel free to fork and modify for learning purposes.