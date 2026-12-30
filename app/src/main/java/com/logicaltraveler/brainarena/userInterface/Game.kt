package com.logicaltraveler.brainarena.userInterface

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.logicaltraveler.brainarena.R
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.logicaltraveler.brainarena.Logic.MathsQuestion
import com.logicaltraveler.brainarena.Logic.checkAnswer
import com.logicaltraveler.brainarena.Logic.generateRandomQuestion
import com.logicaltraveler.brainarena.Navigation.GameScreen
import com.logicaltraveler.brainarena.ui.theme.DarkBrown
import com.logicaltraveler.brainarena.ui.theme.softCream
import kotlinx.coroutines.delay

@Preview
@Composable
private fun GamePreview() {
    val navController= rememberNavController()
    Game(navController)
}



@Composable
fun Game(navController: NavController){
    val inputAnswer = remember { mutableStateOf("") }
    val context= LocalContext.current
    val question = remember { mutableStateOf(generateRandomQuestion()) }
    val lives=remember { mutableStateOf(3) }
    val score=remember { mutableStateOf(0) }
    var timeLeft by remember { mutableStateOf(30) }
    var isTimerRunning by remember { mutableStateOf(true) }
    var higestScore by remember { mutableStateOf(0) }
    var btndisable by remember { mutableStateOf(true) }
    val db= Firebase.firestore
    val auth= Firebase.auth

    val uid = auth.currentUser?.uid

    LaunchedEffect(uid) {
        if (uid != null) {
            db.collection("brain_Arena_Users").document(uid).get()
                .addOnSuccessListener { success ->
                    higestScore = success.get("Score")?.toString()?.toIntOrNull() ?: 0
                }
                .addOnFailureListener { }
        }
    }

    LaunchedEffect(isTimerRunning,timeLeft) {

        if(isTimerRunning && timeLeft>0)
        {
            delay(1000L)
            timeLeft--
        }
        else if(timeLeft==0){
            isTimerRunning=false
        }

    }

    if(timeLeft==0)
    {
        lives.value--
        timeLeft=30
        isTimerRunning=true
       if(lives.value<1)
       {
           inputAnswer.value=""
           question.value=generateRandomQuestion()
       }
    }
    if (lives.value==0)
    {
        btndisable=false

        isTimerRunning=false
        navController.navigate("${ GameScreen.Score.name }/${score.value}/${higestScore}"){
            Log.d("score" , "Sender Score : ${score.value}")
            popUpTo(GameScreen.Game.name) { inclusive=true }
        }
    }

    val min=timeLeft/60
    val sec=timeLeft%60
    val formatedTime=String.format(java.util.Locale.US,"%02d:%02d", min,sec)

    Surface() {
        Box{
            Image(painter = painterResource(R.drawable.backgroundv2),
                contentDescription = null,
                contentScale = ContentScale.Crop)
        }
        Column(Modifier
            .fillMaxSize()
            .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally) {
            Row(Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween) {
                LivesUI(lives.value)
                TimerUI(formatedTime)
                ScoreUI(score.value)
            }
            Spacer(Modifier.height(20.dp))

            HighestScoreUI(higestScore)

            Spacer(Modifier.height(20.dp))

            QuestionWindowUI(question.value)
            Spacer(Modifier.height(20.dp))
            val submitAnswer = {
                val isCorrect = checkAnswer(inputAnswer.value, question.value)
                if (isCorrect) {
                    score.value += 10
                    Toast.makeText(context, "Correct Answer", Toast.LENGTH_SHORT).show()
                    timeLeft = 30
                    isTimerRunning = true
                    inputAnswer.value = ""
                    question.value = generateRandomQuestion()
                } else {
                    lives.value--
                    Toast.makeText(context, "Wrong Answer", Toast.LENGTH_SHORT).show()
                    inputAnswer.value = ""
                }
            }

            TextAreaUI(
                inputAnswer = inputAnswer.value,
                onValueChange = { inputAnswer.value = it },
                btndisable = btndisable,
                onSubmit = submitAnswer
            )
            Spacer(Modifier.height(20.dp))

            SubmitAnswerButton(
                onClick = submitAnswer,
                modifier = Modifier.width(280.dp),
                enabled = btndisable
            )


        }
    }

}



//Lives Composable
//@Preview
@Composable
private fun LivesUI(lives: Int) {
    Card(
        border = BorderStroke(1.dp, DarkBrown),
        colors = CardDefaults.cardColors(softCream),
        elevation = CardDefaults.cardElevation(10.dp)
    ){
        Column(Modifier.padding(7.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {
            Row() {
                Image(painterResource(R.drawable.live)
                    , contentDescription = "Live One",
                    Modifier
                        .size(30.dp)
                        .padding(2.dp))
                Image(painterResource(R.drawable.live)
                    , contentDescription = "Live two",
                    Modifier
                        .size(30.dp)
                        .padding(2.dp))
                Image(painterResource(R.drawable.live)
                    , contentDescription = "Live three",
                    Modifier
                        .size(30.dp)
                        .padding(2.dp))
            }
            Row() {
                Text(text = "Live : ",
                    fontWeight = FontWeight.Bold,
                    color = DarkBrown,
                    fontSize = 16.sp)

                Text(text =  "$lives/3",
                    fontWeight = FontWeight.Bold,
                    color = DarkBrown,
                    fontSize = 16.sp)
            }
        }
    }
}


//Timer Composable
//@Preview
@Composable
private fun TimerUI(TimeText: String) {
    Box(contentAlignment = Alignment.Center)
    {
        Image(painterResource(R.drawable.timer), contentDescription = "Timer",
            Modifier.size(80.dp))
        Text(TimeText,
            Modifier.padding(top = 12.dp),
            fontWeight = FontWeight.Medium)
    }
}


//Score Composable
//@Preview
@Composable
private fun ScoreUI(Score: Int) {

    Card(
        border = BorderStroke(1.dp, DarkBrown),
        colors = CardDefaults.cardColors(softCream),
        elevation = CardDefaults.cardElevation(10.dp)
    ){
        Row(Modifier.padding(7.dp),){
            Image(painter = painterResource(R.drawable.score),
                contentDescription = null,
                Modifier.size(50.dp))
            Column(
                Modifier.padding(7.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text="Score :",
                    fontWeight= FontWeight.Bold)
                Text(text = "$Score",
                    fontWeight = FontWeight.Bold)
            }
        }
    }

}

//Highest Score Composable
//@Preview
@Composable
private fun HighestScoreUI(HighestScore: Int) {

Card(border = BorderStroke(1.dp, DarkBrown),
    colors = CardDefaults.cardColors(softCream),
    elevation = CardDefaults.cardElevation(10.dp),
    shape = RoundedCornerShape(10.dp)) {
    Row(Modifier.padding(horizontal = 7.dp, vertical = 5.dp)){
        Text(text = "Previous Highest Score : ",
            color = DarkBrown,
            fontWeight = FontWeight.Medium)
        Text(text = "$HighestScore",
            fontWeight = FontWeight.Bold)
        Spacer(Modifier.width(2.dp))
        Image(painterResource(R.drawable.trophy),
            null,
            Modifier.size(14.dp)
        )
    }
}

}

//@Preview
@Composable
private fun LevelTypeUI() {
    Box(contentAlignment = Alignment.Center)
    {
        Image(painterResource(R.drawable.leveltype),
            null)

//        Text(text = "Maths Challenge",
//            Modifier.padding(top=20.dp),
//            fontWeight = FontWeight.Bold,
//            fontSize = 34.sp,
//            color = Color.White)
    }
}

//@Preview
@Composable
private fun QuestionWindowUI(question: MathsQuestion) {

    Box(contentAlignment = Alignment.Center)
    {

        Image(painterResource(R.drawable.questionwindow)
        ,null)
        Text(text = question.questionDisplay() ,
            fontSize = 44.sp,
            color = DarkBrown,
            fontWeight = FontWeight.Bold)
    }
    
}

//@Preview
@Composable
private fun TextAreaUI(
    inputAnswer: String,
    onValueChange: (String) -> Unit,
    btndisable: Boolean,
    onSubmit: () -> Unit
) {

    Box(Modifier.width(300.dp),
        contentAlignment = Alignment.Center){
        Image(painterResource(R.drawable.answertype),
            null)

        Box(Modifier
            .width(250.dp)
            .height(70.dp)
            .padding(top = 20.dp)){
            OutlinedTextField(
                value = inputAnswer,
                onValueChange = onValueChange,
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent),
                singleLine = true,
                textStyle = TextStyle(fontSize = 16.sp, color = DarkBrown) ,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number, // or KeyboardType.SignedNumber for negative answers
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        if (btndisable && inputAnswer.isNotBlank()) {
                            onSubmit()
                        }
                    }
                )
            )
        }

    }
    
}

@Composable
fun SubmitAnswerButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.height(54.dp),
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF34A853),
            contentColor = Color.White,
            disabledContainerColor = Color(0xFFA5D6A7),
            disabledContentColor = Color.White.copy(alpha = 0.7f)
        ),
        border = BorderStroke(
            width = 2.dp,
            color = if (enabled) Color(0xFF1B5E20) else Color(0xFF81C784)
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 4.dp,
            pressedElevation = 1.dp
        )
    ) {
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = "Submit",
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "SUBMIT ANSWER",
            fontSize = 16.sp,
            fontWeight = FontWeight.ExtraBold
        )
    }
}

