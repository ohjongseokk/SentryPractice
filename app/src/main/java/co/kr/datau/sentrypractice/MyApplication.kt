package co.kr.datau.sentrypractice

import android.app.Application
import io.sentry.Sentry
import io.sentry.android.core.SentryAndroid
import io.sentry.android.replay.maskAllImages
import io.sentry.android.replay.maskAllText

class MyApplication: Application() {
    override fun onCreate() {
        super.onCreate()

        SentryAndroid.init(this) { options ->
            options.dsn = "https://adf619adad940075d5b453915fa40d15@o4510509210271744.ingest.us.sentry.io/4510509211254784"
            options.logs.isEnabled = true
//            options.isDebug = true

//            options.sessionReplay.onErrorSampleRate = 1.0
//            options.sessionReplay.sessionSampleRate = 0.1

//            options.sessionReplay.maskAllText = false
//            options.sessionReplay.maskAllImages = false
        }
    }
}