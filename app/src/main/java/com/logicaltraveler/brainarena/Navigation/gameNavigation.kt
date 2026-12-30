package com.logicaltraveler.brainarena.Navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.logicaltraveler.brainarena.userInterface.Game
import com.logicaltraveler.brainarena.userInterface.Login
import com.logicaltraveler.brainarena.userInterface.Registration
import com.logicaltraveler.brainarena.userInterface.Score
import com.logicaltraveler.brainarena.userInterface.Selection

@Composable
fun gameNavigation() {

        val navController= rememberNavController()
    NavHost(navController=navController, startDestination= GameScreen.Login.name){
        composable(GameScreen.Login.name){
            Login(navController)
        }

        composable(GameScreen.Registration.name) {
            Registration(navController)
        }
        composable(GameScreen.Selection.name) {
            Selection(navController)
        }

        composable(GameScreen.Game.name ){
            Game(navController)
        }

        composable("${GameScreen.Score.name}/{score}",
            listOf(
                navArgument("score"){ type=NavType.IntType}
            )){ backstackEntry->
            val score=backstackEntry.arguments?.getInt(("score"))?:0
            Log.d("score" , "Navigation Score : ${score}")
            Score(navController,Score=score)
        }
    }


}