package com.example.studentform.utils



fun formatDate(day: Int, month: Int, year: Int): String{
 return "%02d/%02d/%04d".format(day,month + 1, year)
}