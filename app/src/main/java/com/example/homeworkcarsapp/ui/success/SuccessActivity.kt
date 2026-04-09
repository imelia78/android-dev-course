package com.example.homeworkcarsapp.ui.success

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homeworkcarsapp.R
import com.example.homeworkcarsapp.ui.main.MainActivity

class SuccessActivity : AppCompatActivity() {

    private lateinit var goHomeBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_succsess)

        goHomeBtn = findViewById(R.id.goHomeBtn)

        goHomeBtn.setOnClickListener {
            // stack cleaning and moving to initial page
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}