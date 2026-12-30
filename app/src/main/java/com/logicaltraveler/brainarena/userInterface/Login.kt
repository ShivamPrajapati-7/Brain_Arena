package com.logicaltraveler.brainarena.userInterface

import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.logicaltraveler.brainarena.Components.CredBtns
import com.logicaltraveler.brainarena.Components.InputField
import com.logicaltraveler.brainarena.Components.TextDivider
import com.logicaltraveler.brainarena.Navigation.GameScreen
import com.logicaltraveler.brainarena.R
import com.logicaltraveler.brainarena.ui.theme.Brown
import com.logicaltraveler.brainarena.ui.theme.DarkBlur
import com.logicaltraveler.brainarena.ui.theme.DarkGreen
import com.logicaltraveler.brainarena.ui.theme.blur
import com.logicaltraveler.brainarena.ui.theme.statusbarcolor
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth


private lateinit var auth:FirebaseAuth

@Preview
@Composable
fun LoginPreview()
{
    val navController= rememberNavController()
    Login(navController)
}

@Composable
fun Login(navController: NavController) {
    var isLoading by remember { mutableStateOf(false) }
    val EmailState = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }
    val context = LocalContext.current
    Surface(
        Modifier.fillMaxSize()
    ) {
        Box(Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(R.drawable.brainarenabg), contentDescription = null,
                contentScale = ContentScale.Crop
            )
            Column(Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.width(350.dp))
                {
                    Image(
                        painter = painterResource(R.drawable.brainarenalogo),
                        contentDescription = null
                    )
                }


                Card(
                    Modifier.width(350.dp).padding(top = 30.dp),
                    colors = CardDefaults.cardColors(DarkBlur)
                ) {
                    Column(Modifier.fillMaxWidth().padding(40.dp)) {
                        Text(
                            text = "Welcome Back!",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Login to continue",
                            fontSize = 14.sp
                        )
                        Spacer(Modifier.heightIn(20.dp))

                        InputField(
                            Modifier,
                            EmailState,
                            true,
                            "Email",
                            KeyboardType.Email
                        )

                        Spacer(Modifier.heightIn(10.dp))
                        InputField(
                            Modifier,
                            password,
                            true,
                            "Password",
                            KeyboardType.Password
                        )
                        Spacer(Modifier.heightIn(15.dp))

                        CredBtns(
                            Modifier.fillMaxWidth(),
                            {

                                firebaseLogic(
                                    email = EmailState.value.trim(),
                                    password.value.trim(),
                                    context,
                                    navController
                                )
                                {check->
                                    if (check)
                                    {
                                        isLoading = true
                                    }
                                    else{
                                        isLoading=false
                                    }
                                }
                            },
                            DarkGreen,
                            "Login",
                            isLoading = isLoading
                        )
                        Spacer(Modifier.heightIn(15.dp))

                        TextDivider("Don't have an account")

                        Spacer(Modifier.heightIn(15.dp))

                        CredBtns(
                            Modifier.fillMaxWidth(),
                            {
                                navController.navigate(GameScreen.Registration.name)
                            },
                            Color = statusbarcolor,
                            "Register"
                        )
                        Spacer(Modifier.heightIn(15.dp))

                        TextDivider("OR")
                        Spacer(Modifier.heightIn(15.dp))

                        CredBtns(
                            Modifier.fillMaxWidth(),
                            {
                                navController.navigate(GameScreen.Selection.name)
                            },
                            Brown,
                            "Play as guest"
                        )
                    }
                }
            }
        }
    }
}



private fun firebaseLogic(email:String, password:String,context: Context,navController: NavController, check:(Boolean)->Unit)
{
    if(email.isEmpty() || password.isEmpty())
    {
        check(false)
        Toast.makeText(context,"Email or password fields can't be empty",Toast.LENGTH_SHORT).show()
    }
    else{
        check(true)
        auth= Firebase.auth
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener { success->
                check(false)
                navController.navigate(GameScreen.Selection.name)
            }
            .addOnFailureListener { fail->
                check(false)
                Toast.makeText(context,"Authentication Error : $fail", Toast.LENGTH_SHORT).show()
            }
    }
}
