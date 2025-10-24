package com.example.mylogin

import ads_mobile_sdk.h6
import android.R.attr.navigationIcon
import android.R.attr.title
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mylogin.ui.theme.MyLoginTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyLoginTheme {
                //PantallaLogin()
                AppNavegacion()
            }
        }
    }
}

@Composable
fun AppNavegacion(){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login"){
        composable("login"){
            PantallaLogin(
                onLoginSuccess = {
                    usuario -> navController.navigate("bienvenida/$usuario")
                }
            )
        }

        composable (
            route = "bienvenida/{usuario}",
            arguments = listOf(navArgument("usuario") {type = NavType.StringType})
        ) {
            backStackEntry ->
            val usuario = backStackEntry.arguments?.getString("usuario") ?:""
            PantallaBienvenida(
                nombre = usuario,
                onItemClick = {
                    mensaje ->
                    navController.navigate("detalle/$mensaje")
                },
                onLogout =  {
                    navController.popBackStack("login",inclusive = false)
                }
            )
        }

        composable(
            route = "detalle/{mensaje}",
            arguments = listOf(navArgument("mensaje") {type = NavType.StringType})
        ){
            backStackEntry ->
            val mensaje = backStackEntry.arguments?.getString("mensaje") ?:""
            PantallaDetalle(
                mensaje = mensaje,
                onBack = {navController.popBackStack()}
            )
        }
    }
}

@Composable
fun PantallaLogin( onLoginSuccess : (String)-> Unit ){
    var usuario  by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mensaje  by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment =  Alignment.CenterHorizontally
    ){
        Text(
            "Iniciar Sesión",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        TextField(
            value = usuario,
            onValueChange = { usuario = it},
            label = {Text("Ingresa nombre de usuario")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        TextField(
            value = password,
            onValueChange = { password = it},
            label = {Text("Ingresa Contraseña")},
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = {
                if (usuario == "Francisco" && password == "1234"){
                    onLoginSuccess(usuario)
                }else{
                    mensaje = "Usuario o contraseña Incorrecta"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Iniciar Sesión")}

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            mensaje ,
            color = Color.Red
        )
    }

}

@Composable
fun PantallaBienvenida(
    nombre : String,
    onItemClick : (String) -> Unit,
    onLogout : () -> Unit
){

    val mensajes = listOf(
        "Mensaje 1 : Bienvenido a la app",
        "Mensaje 2 : Revisa Notificaciones",
        "Mensaje 3 : Configura tu perfil",
        "Mensaje 4 : Cierra sesión al terminar"
    )

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment =  Alignment.CenterHorizontally
    ){
        Text(
            "Bienvenido $nombre",
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(modifier = Modifier.height(12.dp))
        TextButton(
            onClick = onLogout
        ){
            Text("Cerrar Sesión", color = Color.Blue)
        }
        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn (
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ){
            items(mensajes){ mensaje ->
                  Card(
                      modifier = Modifier
                          .fillMaxWidth()
                          .clickable{ onItemClick(mensaje)},
                      shape = RoundedCornerShape(8.dp),
                      colors = CardDefaults.cardColors(
                          containerColor = Color.LightGray
                      ),
                      elevation = CardDefaults.cardElevation(4.dp)
                  ) {
                      Row (
                          modifier = Modifier
                              .padding(19.dp)
                              .fillMaxWidth(),
                          horizontalArrangement = Arrangement.Start,
                          verticalAlignment =  Alignment.CenterVertically
                      ){
                          Icon(
                              imageVector = Icons.Default.Info,
                              contentDescription = "Info",
                              tint = Color.Red
                          )

                          Text(
                              text = mensaje,
                              style = MaterialTheme.typography.bodyMedium
                          )

                      }
                  }



            }
        }


    }
}

@Composable
fun PantallaDetalle(
    mensaje : String,
    onBack  : () -> Unit
){
    Column (
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment =  Alignment.CenterHorizontally
    )
    {
        Text(
            mensaje,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}


@Preview(showBackground = true)
@Composable
fun myPreview(){
    MyLoginTheme {
        Surface {
            // Cambiar aqui por la funcion
            // Composable que necesites ver
            //PantallaBienvenida("Admin", "","")
        }
    }
}