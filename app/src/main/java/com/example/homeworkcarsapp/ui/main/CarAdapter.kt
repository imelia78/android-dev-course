package com.example.homeworkcarsapp.ui.main


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewParent
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkcarsapp.R


import com.example.homeworkcarsapp.data.model.Car

class CarAdapter(
    private val cars: List<Car>,
    private val onClick: (Car) -> Unit
) : RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    inner class CarViewHolder(val view: View) : RecyclerView.ViewHolder(view) {

        fun bind(car: Car) {
            val name = view.findViewById<TextView>(R.id.carName)
            val price = view.findViewById<TextView>(R.id.carPrice)
            val image = view.findViewById<ImageView>(R.id.carImage)


            name.text = car.name
            price.text = "$${String.format("%,.0f", car.price)}"
            image.setImageResource(car.imageResId)

            view.setOnClickListener {
                onClick(car)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_car, parent, false)
        return CarViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        holder.bind(cars[position])
    }

    override fun getItemCount() = cars.size
}
