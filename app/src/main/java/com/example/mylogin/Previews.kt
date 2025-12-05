package com.example.mylogin

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.mylogin.ui.theme.MyLoginTheme

@Preview(showBackground = true)
@Composable
fun PreviewPantallaBienvenida(){
    MyLoginTheme {
        PantallaBienvenida(
            nombre = "Admin",
            onItemClick = {},
            onLogout =  {},
            navController = rememberNavController()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPokePantalla(){
    MyLoginTheme {
        PokePantalla()
    }
}