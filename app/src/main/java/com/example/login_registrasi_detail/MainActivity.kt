package com.example.login_registrasi_detail

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

data class User(val nim: String, val nama: String, val email: String, val password: String)

object AuthStore {
    private val users = mutableListOf<User>()
    var currentUser: User? = null
        private set

    fun register(nim: String, nama: String, email: String, password: String): Boolean {
        if (nim.isBlank() || nama.isBlank() || email.isBlank() || password.isBlank()) return false
        if (users.any { it.email.equals(email, ignoreCase = true) }) return false
        val u = User(nim.trim(), nama.trim(), email.trim(), password)
        users.add(u)
        currentUser = u
        return true
    }

    fun login(email: String, password: String): Boolean {
        val u = users.firstOrNull { it.email.equals(email.trim(), ignoreCase = true) && it.password == password }
        currentUser = u
        return u != null
    }
}

sealed class Route(val name: String) {
    data object Login : Route("login")
    data object Register : Route("register")
    data object Detail : Route("detail")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val nav = rememberNavController()
                    NavHost(navController = nav, startDestination = Route.Login.name) {
                        composable(Route.Login.name) {
                            LoginScreen(
                                onLogin = { email, pass ->
                                    if (AuthStore.login(email, pass)) nav.navigate(Route.Detail.name)
                                },
                                onDaftarClick = { nav.navigate(Route.Register.name) }
                            )
                        }
                        composable(Route.Register.name) {
                            RegisterScreen(
                                onSubmit = { nim, nama, email, pass ->
                                    if (AuthStore.register(nim, nama, email, pass)) nav.navigate(Route.Detail.name)
                                },
                                onBackToLogin = { nav.popBackStack() }
                            )
                        }
                        composable(Route.Detail.name) {
                            val u = AuthStore.currentUser
                            DetailScreen(
                                nim = u?.nim.orEmpty(),
                                nama = u?.nama.orEmpty(),
                                email = u?.email.orEmpty(),
                                onDaftarBaru = { nav.navigate(Route.Register.name) }
                            )
                        }
                    }
                }
            }
        }
    }
}
