plugins { id("com.android.application") }

android {
    namespace = "com.wanglang.hybridwatchface"
    compileSdk = 35
    defaultConfig {
        // 包名需要以 .watchfacepush 以外的形式唯一；上架前改成你自己的
        applicationId = "com.ikkiwan.hybridwatchface"
        minSdk = 34          // Wear OS 5+，WFF v2
        targetSdk = 35
        versionCode = 5
        versionName = "1.0.4"
    }
    signingConfigs {
        create("release") {
            storeFile = rootProject.file("release.jks")
            storePassword = "hybrid123456"
            keyAlias = "hybrid_watchface"
            keyPassword = "hybrid123456"
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("release")
        }
    }
}
