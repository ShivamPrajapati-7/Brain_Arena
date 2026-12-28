package com.logicaltraveler.brainarena.Logic

data class MathsQuestion(
    val num1:Int,
    val num2:Int,
    val num3:Int,
    val op1:MathsOperator,
    val op2:MathsOperator,
    val correctAnswer:Int
){
    fun questionDisplay(): String
    {
        return "${num1} ${op1.Symbol} $num2 ${op2.Symbol} $num3"
    }
}

