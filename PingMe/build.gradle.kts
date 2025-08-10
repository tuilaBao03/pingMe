buildscript {
    val versions = mapOf(
        "hilt" to "2.44",
        "activity" to "1.8.2",
        "retrofit" to "2.9.0"
    )
    extra["versions"] = versions
}
plugins {
    id("com.android.application") version "8.6.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.0" apply false
    id("com.google.gms.google-services") version "4.4.3" apply false
    id("com.android.library") version "8.6.0" apply false
    id("com.google.dagger.hilt.android") version "2.44" apply false
}