package com.druk.lmplayground

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.Settings
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.viewinterop.AndroidViewBinding
import androidx.core.content.ContextCompat
import com.druk.lmplayground.databinding.ContentMainBinding

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContentView(
            ComposeView(this).apply {
                consumeWindowInsets = false
                setContent {
                    AndroidViewBinding(ContentMainBinding::inflate)
                }
            }
        )

        if (!Environment.isExternalStorageManager()){
            Log.d("TAG", "just once")
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R){
                val intent = Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION)
                ContextCompat.startActivity(this, intent, null)

            }
        }
    }
}
