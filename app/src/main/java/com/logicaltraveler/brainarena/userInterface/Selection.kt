package com.logicaltraveler.brainarena.userInterface


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.navigation.compose.rememberNavController
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.logicaltraveler.brainarena.Navigation.GameScreen
import com.logicaltraveler.brainarena.R
import com.logicaltraveler.brainarena.ui.theme.DarkGreen
import com.logicaltraveler.brainarena.ui.theme.blur

@Preview
@Composable
private fun SelectionPreview() {
    val navController= rememberNavController()
    Selection(navController)
}

@Composable
fun Selection(navController: NavController)
{
    val auth= Firebase.auth
    Surface(Modifier.fillMaxSize()
        ) {
        Box(Modifier.fillMaxSize()) {
            Image(painter = painterResource(R.drawable.brainarenabg)
            , contentDescription = null,
                contentScale = ContentScale.Crop)


            Column(Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier
                    .width(300.dp)
                    .padding(top = 25.dp)) {
                    Image(painter = painterResource(R.drawable.brainarenalogo),
                        contentDescription = null)
                }
                Column(Modifier
                    .fillMaxSize().padding(top = 100.dp),
                    horizontalAlignment = Alignment.CenterHorizontally

                ) {
                    Box()
                    {
                        Button(
                            onClick = {navController.navigate(GameScreen.Game.name)},
                            Modifier.padding(bottom = 50.dp).align(Alignment.Center).height(100.dp)
                                .width(200.dp),
                            contentPadding = PaddingValues(15.dp),
                            shape = RoundedCornerShape(20.dp),
                            border = BorderStroke(2.dp, DarkGreen),
                            colors = ButtonDefaults.buttonColors(blur)) {
                            Text(
                                text = "START",
                                color = DarkGreen,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                    }
                    var enablebtn=false
                    if(auth.currentUser!=null)
                    {
                        enablebtn=true
                    }

                        Button(
                            onClick = {
                                Firebase.auth.signOut()
                                navController.navigate(GameScreen.Login.name)
                            },
                            contentPadding = PaddingValues(15.dp),
                            shape = RoundedCornerShape(20.dp),
                            border = BorderStroke(2.dp, DarkGreen),
                            colors = ButtonDefaults.buttonColors(blur),
                            enabled = enablebtn
                        ) {
                            Text(
                                text = "Logout",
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


