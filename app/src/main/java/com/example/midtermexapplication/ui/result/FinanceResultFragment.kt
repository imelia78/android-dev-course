package com.example.midtermexapplication.ui.result


import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.midtermexapplication.R
import com.example.midtermexapplication.data.model.FinanceManager
import com.example.midtermexapplication.data.model.FinanceModel

class FinanceResultFragment : Fragment(R.layout.fragment_result) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val nameText = view.findViewById<TextView>(R.id.im_text_name)
        val resultText = view.findViewById<TextView>(R.id.im_text_result)


        parentFragmentManager.setFragmentResultListener(
            "finance_key",
            viewLifecycleOwner
        ) { _, bundle ->

            val model = FinanceModel(
                bundle.getDouble("salary"),
                        bundle.getDouble("rent"),
                                bundle.getDouble("food")
            )

            val manager = FinanceManager()

            val expenses = manager.calculateTotalExpenses(model)
            val savings = manager.calculateSavings(model)

            nameText.text = "Ilia Meliia 2004"


            resultText.text = "Savings: $${String.format("%.2f", savings)}"

            when{
                expenses > model.salary -> resultText.setTextColor(Color.RED)
                else -> resultText.setTextColor(Color.GREEN)
            }
        }

    }
}