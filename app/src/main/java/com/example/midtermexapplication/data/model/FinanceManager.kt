package com.example.midtermexapplication.data.model


class FinanceManager {

    private val savingsPercent = 6 + 12


    fun calculateTotalExpenses(model: FinanceModel) : Double {
        return model.rent + model.food

    }

    fun calculateSavings(model: FinanceModel): Double{
        val expenses = calculateTotalExpenses(model)
        return (model.salary - expenses) * (savingsPercent /100.0)
    }
}