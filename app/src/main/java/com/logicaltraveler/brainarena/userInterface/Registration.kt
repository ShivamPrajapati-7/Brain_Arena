package com.logicaltraveler.brainarena.userInterface

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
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
import com.logicaltraveler.brainarena.ui.theme.DarkBlur
import com.logicaltraveler.brainarena.ui.theme.DarkGreen
import com.logicaltraveler.brainarena.ui.theme.statusbarcolor
import com.google.api.Context
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.auth.User
import com.google.firebase.firestore.firestore

private val db by lazy { Firebase.firestore }
private val auth by lazy { Firebase.auth }


@Preview
@Composable
fun RegistrationPreview()
{
    val navController= rememberNavController()
    Registration(navController)
}

@Composable
fun Registration(navController: NavController)
{
    val context= LocalContext.current
    val fullName= remember{ mutableStateOf("") }
    val email= remember{ mutableStateOf("") }
    val password= remember{ mutableStateOf("") }
    val confirmPassword= remember{ mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    Surface(Modifier.fillMaxSize()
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
                        Card(Modifier.width(350.dp).padding(top = 30.dp),
                            colors = CardDefaults.cardColors(DarkBlur)) {
                            Column(Modifier.fillMaxWidth().padding(40.dp)) {
                                Text(
                                    text = "Create account",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Sign up to start playing",
                                    fontSize = 14.sp
                                )

                                Spacer(Modifier.height(30.dp))

                                InputField(
                                    Modifier,
                                    fullName,
                                    true,
                                    "Full Name",
                                    KeyboardType.Text
                                )
                                Spacer(Modifier.height(20.dp))
                                InputField(    Modifier,
                                    email,
                                    true,
                                    "Email",
                                    KeyboardType.Email)
                                Spacer(Modifier.height(20.dp))
                                InputField(
                                    Modifier,
                                    password,
                                    true,
                                    "Password",
                                    KeyboardType.Password
                                )
                                Spacer(Modifier.height(20.dp))
                                InputField(
                                    Modifier,
                                    confirmPassword,
                                    true,
                                    "Confirm password",
                                    KeyboardType.Password)
                                Spacer(Modifier.height(20.dp))
                                CredBtns(
                                    Modifier.fillMaxWidth(),
                                    {
                                        registrationFirebaseLogic(
                                            fullName.value.trim(),
                                            email.value.trim(),
                                            password.value.trim(),
                                            confirmPassword.value.trim(),
                                            context,
                                            navController
                                        ) { loading ->
                                            isLoading = loading
                                        }
                                    },
                                    DarkGreen,
                                    "Register",
                                    isLoading
                                )
                                Spacer(Modifier.height(20.dp))

                                TextDivider("Already have an account")
                                Spacer(Modifier.height(20.dp))
                                CredBtns(
                                    Modifier.fillMaxWidth(),
                                    {
                                        navController.navigate(GameScreen.Login.name)
                                    },
                                    statusbarcolor,
                                    "Login"
                                )

                            }
                        }
                    }
        }
                    }


}

private fun registrationFirebaseLogic(
    username: String,
    email: String,
    password: String,
    confirmPassword: String,
    context: android.content.Context,
    navController: NavController,
    check: (Boolean) -> Unit
) {

    if(username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty())
    {
        check(false)
        Toast.makeText(context, "Fields can't be empty",Toast.LENGTH_SHORT).show()
    }
    else if(password != confirmPassword)
    {
        check(false)
        Toast.makeText(context, "Confirm password not match" , Toast.LENGTH_SHORT).show()
    }
    else{
        check(true)
        auth.createUserWithEmailAndPassword(email,password)
            .addOnSuccessListener { success->
                val uid=success.user?.uid?.toString()
                val user=hashMapOf(
                    "username" to username,
                    "email" to email,
                    "Score" to "0"
                )
                if (uid != null) {
                    db.collection("brain_Arena_Users")
                        .document(uid)
                        .set(user)
                        .addOnSuccessListener {success->
                            check(false)
                            Toast.makeText(context,"User Registration Successful",Toast.LENGTH_SHORT).show()
                            navController.navigate(GameScreen.Selection.name)
                        }
                        .addOnFailureListener {fail->
                            check(false)
                            val failmessage=fail.localizedMessage
                            Toast.makeText(context,failmessage,Toast.LENGTH_SHORT).show()
                        }

                } else {
                    check(false)
                }
            }
            .addOnFailureListener { fail->
                check(false)
                val message=fail.localizedMessage
                Toast.makeText(context,message, Toast.LENGTH_SHORT).show()
            }
    }
}

