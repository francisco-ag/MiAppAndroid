package com.example.mylogin

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import com.example.mylogin.ui.theme.MyLoginTheme
import androidx.navigation.compose.rememberNavController

@Preview(showBackground = true)
@Composable
fun PreviewPantallaPokeApi() {
    MyLoginTheme {
        PokeScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPantallaDetalle() {
    MyLoginTheme {
        PantallaDetalle(
            mensaje = "Mensaje de prueba",
            onBack = {}
        )
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewPantallaBienvenida() {
    MyLoginTheme {
        PantallaBienvenida(
            nombre = "Francisco",
            onItemClick = {},
            onLogout = {},
            navController = rememberNavController()
        )
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewPantallaLogin() {
    MyLoginTheme {
        PantallaLogin(onLoginSuccess = {})
    }
}

