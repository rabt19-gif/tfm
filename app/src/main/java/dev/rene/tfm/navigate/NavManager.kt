package dev.rene.tfm.navigate

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.auth.FirebaseAuth
import dev.rene.tfm.viewmodels.CategoriaViewModel
import dev.rene.tfm.viewmodels.PlatilloViewModel
import dev.rene.tfm.views.CategoriaView
import dev.rene.tfm.views.SplashView
import dev.rene.tfm.views.InicioView
import dev.rene.tfm.views.InitialScreen
import dev.rene.tfm.views.PlatilloView
import dev.rene.tfm.views.LoginScreen
//import com.google.firebase.auth.FirebaseAuth
//import com.google.firebase.firestore.FirebaseFirestore


@Composable
fun NavManager(auth: FirebaseAuth) {
    val navController = rememberNavController()




    val catViewModel: CategoriaViewModel = viewModel()
    val platViewModel: PlatilloViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Views.SplashView.route
    )
    {
        composable(Views.InicioView.route){
            InicioView(navController=navController)
        }
        composable(Views.SplashView.route){
            SplashView(navController=navController)
        }
        composable(Views.CategoriaView.route){
            CategoriaView(navController=navController,
                viewModel = catViewModel
            )
        }
        composable(Views.PlatilloView.route){
            PlatilloView(navController=navController,
                viewModel = platViewModel
            )
        }

        composable(Views.InitialScreen.route){
            InitialScreen (navController=navController)
        }
        composable(Views.LoginScreen.route){
            LoginScreen (auth, navController=navController)
        }
    }

}


