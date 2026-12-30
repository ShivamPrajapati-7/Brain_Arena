package com.logicaltraveler.brainarena.Logic


import android.util.Log
import androidx.compose.runtime.MutableState
import kotlin.random.Random


//Answer is generating According to BODMAS
fun generateRandomQuestion(): MathsQuestion {
    var num1 = Random.nextInt(1, 9)
    var num2 = Random.nextInt(1, 9)
    var num3 = Random.nextInt(1, 9)
    val operatorsList = listOf(
        MathsOperator.ADD,
        MathsOperator.Multiply,
        MathsOperator.Subtract,
        MathsOperator.Divide
    )

    val op1 = operatorsList.random()
    val op2 = operatorsList.random()

    val op1Priority = op1 == MathsOperator.Multiply || op1 == MathsOperator.Divide
    val op2Priority = op2 == MathsOperator.Multiply || op2 == MathsOperator.Divide

    val correctAnswer: Int
    if (!op1Priority && op2Priority) {
        if (op2 == MathsOperator.Divide) {
            num2 = num3 * Random.nextInt(1, 9)
        }
        val rightSide = calculate(num2, num3, op2)
        correctAnswer = calculate(num1, rightSide, op1)
    } else {
        if (op1 == MathsOperator.Divide) {
            num1 = num2 * Random.nextInt(1, 9)
        }
        val leftSide = calculate(num1, num2, op1)
        if (op2 == MathsOperator.Divide) {
            val divisors = (1..9).filter { leftSide % it == 0 }
            val nonTrivial = divisors.filter { it > 1 }
            num3 = if (nonTrivial.isNotEmpty()) nonTrivial.random() else divisors.random()
        }
        correctAnswer = calculate(leftSide, num3, op2)
    }

    Log.d("answer", "Calculated correct answer $correctAnswer")

    return MathsQuestion(num1, num2, num3, op1, op2, correctAnswer)
}

fun calculate(num1: Int, num2: Int, operator: MathsOperator): Int {
    return when (operator) {
        MathsOperator.ADD -> num1 + num2
        MathsOperator.Subtract -> num1 - num2
        MathsOperator.Multiply -> num1 * num2
        MathsOperator.Divide -> require(num2 != 0) { "Division by zero" }.let { num1 / num2 }
    }
}

fun checkAnswer(InputAnswer:String, question: MathsQuestion): Boolean{
    Log.d("answer","Correct Answer ${question.correctAnswer.toString()}")
    return question.correctAnswer.toString()==InputAnswer
}
