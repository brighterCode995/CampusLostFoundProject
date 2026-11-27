# Keep model data classes for database / JSON / Firebase serialization
-keepclassmembers class com.campus.lostfound.data.model.** { *; }
-keep class com.campus.lostfound.data.model.** { *; }

# Keep WorkManager Worker classes
-keep class * extends androidx.work.ListenableWorker {
    public <init>(...);
}

# Keep Coroutines and ViewModel
-keepclassmembers class * extends androidx.lifecycle.ViewModel { *; }
