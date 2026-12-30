package com.logicaltraveler.brainarena.Logic


import android.util.Log
import androidx.compose.runtime.MutableState
import kotlin.random.Random


//Answer is generating According to BODMAS
fun generateRandomQuestion(): MathsQuestion{
    val num1 = Random.nextInt(1,9)
    val num2 = Random.nextInt(1,9)
    val num3 = Random.nextInt(1,9)
    val operatorsList=listOf(MathsOperator.ADD, MathsOperator.Multiply, MathsOperator.Subtract,
        MathsOperator.Divide)

    val op1= operatorsList.random()
    val op2= operatorsList.random()

    val op1Prirority=op1== MathsOperator.Multiply || op1== MathsOperator.Divide
    val op2Prirority=op2== MathsOperator.Multiply || op2== MathsOperator.Divide

    var correctAnswer=0
    if(!op1Prirority && op2Prirority)
    {
    val rightside=calculate(num2,num3,op2)
        correctAnswer=calculate(num1,rightside,op1)
    }
    else
    {
        val leftside=calculate(num1, num2, op1)
        correctAnswer=calculate(leftside,num3,op2)
    }

    Log.d("answer" , "Calculated correct answer ${correctAnswer}")

    return MathsQuestion(num1,num2,num3,op1,op2,correctAnswer)
}

fun calculate(num1:Int , num2:Int, operator: MathsOperator) :Int{

    return when(operator){
        MathsOperator.ADD-> num1+num2
        MathsOperator.Subtract -> num1-num2
        MathsOperator.Multiply -> num1*num2
        MathsOperator.Divide -> if (num2 != 0) num1 / num2 else 0
    }
}

fun checkAnswer(InputAnswer:String, question: MathsQuestion): Boolean{
    Log.d("answer","Correct Answer ${question.correctAnswer.toString()}")
    return question.correctAnswer.toString()==InputAnswer
}
