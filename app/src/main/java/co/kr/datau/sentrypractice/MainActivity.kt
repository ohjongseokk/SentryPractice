package co.kr.datau.sentrypractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import co.kr.datau.sentrypractice.ui.theme.SentryPracticeTheme
import io.sentry.Sentry
import io.sentry.SentryLogLevel
import io.sentry.android.core.SentryAndroid
import io.sentry.android.replay.maskAllImages
import io.sentry.android.replay.maskAllText
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        findViewById<android.view.View>(android.R.id.content).viewTreeObserver.addOnGlobalLayoutListener {
          try {
            throw Exception("This app uses Sentry! :)")
          } catch (e: Exception) {
            Sentry.captureException(e)
          }
        }
        Sentry.setTag("", "")
        Sentry.logger().info("very longlong log very longlong log very longlong log very longlong logvery longlong logvery longlong log very longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong log very longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong logvery longlong log")

//        lifecycleScope.launch {
//            for (i in 0..1000) {
//                delay(100L)
//                Sentry.logger().info("A simple test log message $i")
//            }
//        }


        enableEdgeToEdge()
        setContent {
            SentryPracticeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SentryPracticeTheme {
        Greeting("Android")
    }
}