package com.example.homeworkcarsapp.ui.payment

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homeworkcarsapp.R
import com.example.homeworkcarsapp.ui.success.SuccessActivity
import kotlin.jvm.java

class PaymentActivity : AppCompatActivity() {

    private lateinit var title: TextView
    private lateinit var price: TextView
    private lateinit var total: TextView
    private lateinit var image: ImageView
    private lateinit var standard: RadioButton
    private lateinit var express: RadioButton
    private lateinit var payBtn: Button

    private var basePrice = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        // 🔗 привязка
        title = findViewById(R.id.title)
        price = findViewById(R.id.price)
        total = findViewById(R.id.total)
        image = findViewById(R.id.image)
        standard = findViewById(R.id.standardShipping)
        express = findViewById(R.id.expressShipping)
        payBtn = findViewById(R.id.payBtn)

        // 📥 получаем данные
        val name = intent.getStringExtra("name") ?: ""
        basePrice = intent.getDoubleExtra("price", 0.0)
        val imageRes = intent.getIntExtra("image", 0)

        title.text = name
        price.text = "Price: $${String.format("%,.0f", basePrice)}"
        image.setImageResource(imageRes)

        // 👉 сразу считаем
        calculateTotal()

        // 🔄 переключение доставки
        standard.setOnClickListener { calculateTotal() }
        express.setOnClickListener { calculateTotal() }

        // 💳 переход дальше
        payBtn.setOnClickListener {
            startActivity(Intent(this, SuccessActivity::class.java))
        }
    }

    private fun calculateTotal() {
        val discounted = basePrice * 0.95

        val shipping = if (express.isChecked) 1700.0 else 0.0

        val final = discounted + shipping

        total.text = "Total: $${String.format("%,.0f", final)}"
    }
}

