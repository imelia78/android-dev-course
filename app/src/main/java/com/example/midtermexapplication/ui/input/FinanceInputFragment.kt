package com.example.midtermexapplication.ui.input


import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import com.example.midtermexapplication.R
import com.example.midtermexapplication.data.model.FinanceModel
import com.example.midtermexapplication.ui.result.FinanceResultFragment

class FinanceInputFragment : Fragment(R.layout.fragment_input) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val salary = view.findViewById<EditText>(R.id.im_edit_salary)
        val rent = view.findViewById<EditText>(R.id.im_edit_rent)
        val food = view.findViewById<EditText>(R.id.im_edit_food)
        val btn = view.findViewById<Button>(R.id.im_btn_calculate)


        btn.setOnClickListener {

            val model = FinanceModel(
                salary.text.toString().toDouble(),
                rent.text.toString().toDouble(),
                food.text.toString().toDouble()
            )
            parentFragmentManager.setFragmentResult(
                "finance_key",
                bundleOf(
                    "salary" to model.salary,
                    "rent" to model.rent,
                    "food" to model.food
                )
            )
            parentFragmentManager.beginTransaction()
                .replace(R.id.im_fragment_container, FinanceResultFragment())
                .addToBackStack(null)
                .commit()

        }
    }
}