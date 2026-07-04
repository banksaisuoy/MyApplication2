1.  **Update Gradle Build Configuration:** I need to make sure the build configuration complies with the zero defects and no missing coverage rules. The user also specified to *not* suppress lint warnings like `OldTargetApi` and `GradleDependency`, but to fix them directly within the limits of AGP 7.3.1. I must:
    *   Set `compileSdk` to 33 and `targetSdk` to 33.
    *   Update `androidx.core:core-ktx` to `1.9.0`.
    *   Update `com.google.android.material:material` to `1.8.0`.
    *   Ensure Robolectric unit testing is configured (`includeAndroidResources = true`).
    *   Ensure I'm using `RobolectricTestRunner` for tests so they are bulletproof.
    *   Remove any lint suppression.
2.  **Ensure Code exists:** The codebase was missing `MainActivity.kt`. I will create a basic `MainActivity.kt` and an `AndroidManifest.xml` that registers it.
3.  **Implement Robust Testing:** I will ensure there is an instrumented test (using Espresso) and a unit test (using Robolectric) for `MainActivity`.
4.  **Run Checks:** I will run `JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64 ./gradlew test lint check --no-daemon` to make sure there are no warnings or errors, achieving a zero-defect build.
5.  **Pre-commit:** I will call `pre_commit_instructions` before submitting.
