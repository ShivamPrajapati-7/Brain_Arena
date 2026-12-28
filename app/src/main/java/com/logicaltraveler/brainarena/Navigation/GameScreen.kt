package com.logicaltraveler.brainarena.Navigation

import android.health.connect.datatypes.ExerciseRoute

enum class GameScreen{

    Login,
    Registration,
    Selection,
    Game,
    Score;

    companion object{
        fun fomRoute(route: String?): GameScreen
        =when(route?.substringBefore("/")){
            Login.name-> Login
            Registration.name-> Registration
            Selection.name-> Selection
            Game.name-> Game
            Score.name-> Score
            null-> Login
            else ->throw IllegalArgumentException("Route $route is not recognise")
        }
    }
}