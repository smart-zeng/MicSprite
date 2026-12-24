plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose.compiler)
    id("maven-publish")
}

android {
    namespace = "com.github.smartzeng.micsprite.compose"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        minSdk = 24
        consumerProguardFiles("consumer-rules.pro")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        compose = true
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

dependencies {
    api(project(":micsprite-core"))
    // 只在编译期使用。公开 API 依赖 Compose 类型，但不把 BOM / foundation 写进 POM，
    // 否则接入方解析 micsprite-compose 时会被迫去拉指定版本的 Compose。
    compileOnly(platform(libs.androidx.compose.bom))
    compileOnly(libs.androidx.compose.foundation)
    compileOnly(libs.androidx.compose.runtime)
}

apply(from = rootProject.file("gradle/publish-library.gradle.kts"))
