plugins {
    kotlin("jvm") version "1.9.22" apply false
}

allprojects {
    group = "com.android.tools.profgen"
    version = "1.0.0"

    repositories {
        mavenCentral()
        google()
    }
}
