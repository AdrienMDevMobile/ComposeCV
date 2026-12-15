package com.adrienmandroid.composecv.navigation

import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.adrienmandroid.composecv.R
import com.adrienmandroid.composecv.feature.experience.ui.ExperienceScreen
import com.adrienmandroid.composecv.feature.other.ui.OtherScreen
import com.adrienmandroid.composecv.feature.skills.ui.SkillScreen
import com.adrienmandroid.composecv.feature.welcome.ui.WelcomeScreen
import com.adrienmandroid.composecv.model.BottomNavElement

//Navigation graph informations.
object BottomNavGraph {

    val WelcomeBottomNav = BottomNavElement(
        "welcome", R.string.tab_welcome,
        R.drawable.ic_tab_home,
        R.drawable.ic_tab_home_unselected
    )
    val ExpBottomNav = BottomNavElement(
        "experience", R.string.tab_experience,
        R.drawable.ic_tab_experience,
        R.drawable.ic_tab_experience_unselected
    )
    val SkillBottomNav = BottomNavElement(
        "skill", R.string.tab_skills,
        R.drawable.ic_tab_skill,
        R.drawable.ic_tab_skill_unselected
    )
    val OtherBottomNav = BottomNavElement(
        "other", R.string.tab_other,
        R.drawable.ic_tab_other,
        R.drawable.ic_tab_other_unselected
    )

    val array = arrayOf(WelcomeBottomNav, ExpBottomNav, SkillBottomNav, OtherBottomNav)

}

//Will host the informations from the Nav graph.
@ExperimentalMaterialApi
@Composable
fun BottomNavGraphHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = BottomNavGraph.array[0].route
    )
    {
        composable(route = BottomNavGraph.WelcomeBottomNav.route) {
            WelcomeScreen()
        }
        composable(route = BottomNavGraph.ExpBottomNav.route) {
            ExperienceScreen()
        }
        composable(route = BottomNavGraph.SkillBottomNav.route) {
            SkillScreen()
        }
        composable(route = BottomNavGraph.OtherBottomNav.route) {
            OtherScreen()
        }
    }
}