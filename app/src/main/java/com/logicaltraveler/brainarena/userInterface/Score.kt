package com.logicaltraveler.brainarena.userInterface


import android.R.attr.strokeWidth
import android.util.Log
import androidx.annotation.RestrictTo
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.google.apps.card.v1.Button
import com.google.apps.card.v1.Columns
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.logicaltraveler.brainarena.Navigation.GameScreen
import com.logicaltraveler.brainarena.R
import com.logicaltraveler.brainarena.ui.theme.Blue
import com.logicaltraveler.brainarena.ui.theme.Brown
import com.logicaltraveler.brainarena.ui.theme.DarkBrown
import com.logicaltraveler.brainarena.ui.theme.softCream
import com.logicaltraveler.brainarena.ui.theme.statusbarcolor



@Composable
fun Score(navController: NavController,
          Score:Int,
          Highest_score:Int) {

    val auth= Firebase.auth
    val db= Firebase.firestore
    val uid = auth.currentUser?.uid

    LaunchedEffect(uid, Score, Highest_score) {
        if (uid != null && Highest_score < Score) {
            db.collection("brain_Arena_Users")
                .document(uid)
                .update("Score", Score)
        }
    }

    ScoreContent(navController, Score, Highest_score)
}

@Composable
private fun ScoreContent(
    navController: NavController,
    Score: Int,
    Highest_score: Int
) {
    Surface(Modifier.fillMaxSize()){
        Box(){
            Image(painterResource(R.drawable.backgroundv2),
                null,
                contentScale = ContentScale.Crop)
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(){
                Image(painterResource(R.drawable.gameover),
                    "Game Over")
            }
            ScoreboardUI(navController,Score)
            Log.d("score" , "Reciver Score : $Score")

            Card(border = BorderStroke(2.dp, DarkBrown),
                colors = CardDefaults.cardColors(softCream),
                elevation = CardDefaults.cardElevation(10.dp),
                shape = RoundedCornerShape(10.dp)) {
                Column(Modifier.padding(horizontal = 7.dp, vertical = 5.dp),
                    horizontalAlignment = Alignment.CenterHorizontally){
                    Text(text = "Previous Highest Score ",
                        color = DarkBrown,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Medium)
                    Text(text = "$Highest_score",
                        Modifier.padding(top=10.dp),
                        fontWeight = FontWeight.Bold,
                        fontSize = 34.sp)
                    Spacer(Modifier.width(2.dp))
                }
            }
            Spacer(Modifier.height(30.dp))

            androidx.compose.material3.Button(
                onClick = {
                    navController.navigate(GameScreen.Game.name){
                        popUpTo("${GameScreen.Score.name}/{score}/{highest_score}"){inclusive=true}
                    }
                },
                modifier = Modifier.width(300.dp)

            ){
                Text(text = "Play Again")
            }

        }
    }
}


@Composable
private fun ScoreboardUI(navController: NavController,score:Int) {

    Surface(color = Color.Transparent) {

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Box(Modifier.height(290.dp))
            {

                Box(Modifier.padding(top = 20.dp))
                {
                    Image(
                        painterResource(R.drawable.questionwindow),
                        null
                    )

                }
                Box(
                    Modifier
                        .width(250.dp)
                        .align(Alignment.TopCenter),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painterResource(R.drawable.leveltype),
                        null
                    )
                    Box() {
                        Text(
                            "Score",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 34.sp,
                            color = Color.White,
                        )
                    }

                }
                Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                )
                {
                    Box(modifier = Modifier) {

                        Column(horizontalAlignment = Alignment.CenterHorizontally)
                        {
                            Text(
                                text = "Final Score",
                                fontSize = 34.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = DarkBrown
                            )
                            Text(
                                text = "$score",
                                fontSize = 44.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Blue
                            )
                        }
                    }

                }

            }


        }


    }

}
