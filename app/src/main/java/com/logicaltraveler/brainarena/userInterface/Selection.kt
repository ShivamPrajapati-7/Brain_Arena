package com.logicaltraveler.brainarena.userInterface


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.logicaltraveler.brainarena.R
import com.logicaltraveler.brainarena.ui.theme.DarkGreen
import com.logicaltraveler.brainarena.ui.theme.blur


@Composable
fun Selection(navController: NavController)
{
    Surface(Modifier.fillMaxSize()
        ) {
        Box(Modifier.fillMaxSize()) {
            Image(painter = painterResource(R.drawable.brainarenabg)
            , contentDescription = null,
                contentScale = ContentScale.Crop)


            Column(Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.width(300.dp).padding(top = 25.dp)) {
                    Image(painter = painterResource(R.drawable.brainarenalogo),
                        contentDescription = null)
                }
                Column(Modifier.fillMaxWidth().padding(top = 100.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Button(
                        onClick = {},
                        Modifier.padding(bottom = 50.dp),
                        contentPadding = PaddingValues(15.dp),
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(2.dp, DarkGreen),
                        colors = ButtonDefaults.buttonColors(blur)) {
                        Text(
                            text = "Addition",
                            color = DarkGreen,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }


                    Button(
                        onClick = {},
                        Modifier.padding(bottom = 50.dp),
                        contentPadding = PaddingValues(15.dp),
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(2.dp, DarkGreen),
                        colors = ButtonDefaults.buttonColors(blur)) {
                        Text(
                            text = "Subtraction",
                            color = DarkGreen,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }


                    Button(
                        onClick = {},
                        shape = RoundedCornerShape(20.dp),
                        contentPadding = PaddingValues(15.dp),
                        border = BorderStroke(2.dp, DarkGreen),
                        colors = ButtonDefaults.buttonColors(blur)) {
                        Text(
                            text = "Multiplication",
                            color = DarkGreen,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                }
            }

        }
    }
}


