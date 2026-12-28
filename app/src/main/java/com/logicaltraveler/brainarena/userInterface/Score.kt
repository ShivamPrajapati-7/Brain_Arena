package com.logicaltraveler.brainarena.userInterface

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Preview
@Composable
private fun ScorePreview() {
    val navController= rememberNavController()
    Score(navController)

}


@Composable
fun Score(navController: NavController) {

}