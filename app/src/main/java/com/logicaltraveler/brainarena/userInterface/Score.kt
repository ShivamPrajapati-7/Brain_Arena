package com.logicaltraveler.brainarena.userInterface


import android.R.attr.strokeWidth
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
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
import com.google.apps.card.v1.Columns
import com.logicaltraveler.brainarena.Components.SubmitAnswerButton
import com.logicaltraveler.brainarena.Navigation.GameScreen
import com.logicaltraveler.brainarena.R
import com.logicaltraveler.brainarena.ui.theme.Blue
import com.logicaltraveler.brainarena.ui.theme.Brown
import com.logicaltraveler.brainarena.ui.theme.DarkBrown
import com.logicaltraveler.brainarena.ui.theme.softCream
import com.logicaltraveler.brainarena.ui.theme.statusbarcolor

//@Preview
//@Composable
//private fun ScorePreview() {
//    val navController= rememberNavController()
//    Score(navController)
//
//}


@Composable
fun Score(navController: NavController,
          Score:Int) {

    Surface(Modifier.fillMaxSize()){
        Box(){
            Image(painterResource(R.drawable.backgroundv2),
                null,
                contentScale = ContentScale.Crop)
        }

        Column() {
            Box(){
                Image(painterResource(R.drawable.gameover),
                    "Game Over")
            }
            ScoreboardUI(navController,Score)
            Log.d("score" , "Reciver Score : $Score")
        }
    }
}


@Composable
private fun ScoreboardUI(navController: NavController,score:Int) {

    Surface(color = Color.Transparent) {

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Box(Modifier.height(400.dp))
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
                Box(Modifier.fillMaxSize()) {
                    Box(Modifier.padding().align(Alignment.BottomEnd))
                    {
                        Image(
                            painterResource(R.drawable.extendedboard),
                            null
                        )

                    }
                }
                Box(
                    Modifier.fillMaxSize().padding(top = 120.dp),
                    contentAlignment = Alignment.TopCenter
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
            Spacer(Modifier.height(30.dp))
            SubmitAnswerButton(
                {
                    navController.navigate(GameScreen.Game.name)
                },
                text = "Play Again",
                enabled = true,
                modifier = Modifier.width(300.dp)
            )
        }


    }

}
