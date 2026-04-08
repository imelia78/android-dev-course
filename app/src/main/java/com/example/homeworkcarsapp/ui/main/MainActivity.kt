package com.example.homeworkcarsapp.ui.main

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkcarsapp.R
import com.example.homeworkcarsapp.data.model.Car
import com.example.homeworkcarsapp.databinding.ActivityMainBinding
import com.example.homeworkcarsapp.ui.payment.PaymentActivity

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val cars = listOf<Car>(
            Car("Volkswagen Beetle",24000.0,R.drawable.vw_beettle),
            Car("Porsche 944", 125000.0,R.drawable.img_porsche),
            Car("Nissan Skyline",27000.0, R.drawable.nn_skyline),
            Car("Toyota Supra",35700.0,R.drawable.tt_supra)
        )

        binding.recyclerView.layoutManager = GridLayoutManager(this,2)

        binding.recyclerView.adapter = CarAdapter(cars){ car ->
            val intent = Intent(this, PaymentActivity::class.java)
            intent.putExtra("name",car.name)
            intent.putExtra("price", car.price)
            intent.putExtra("image",car.imageResId)
            startActivity(intent)
        }

        /*ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets*/
    }
}