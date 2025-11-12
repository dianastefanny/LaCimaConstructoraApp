package com.example.lacimaconstructoraapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.lacimaconstructoraapp.frontend.HomeActivity
import com.example.lacimaconstructoraapp.ui.theme.LaCimaConstructoraAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Aplica el tema global mientras carga la pantalla principal
        setContent {
            LaCimaConstructoraAppTheme {
                // Redirige al HomeActivity
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
}