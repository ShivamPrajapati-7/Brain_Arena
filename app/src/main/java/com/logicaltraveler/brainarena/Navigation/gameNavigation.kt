package com.logicaltraveler.brainarena.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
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

        composable(GameScreen.Score.name){
            Score(navController)
        }
    }


}