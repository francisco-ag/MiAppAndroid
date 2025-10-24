package com.example.mylogin

import ads_mobile_sdk.h6
import android.R.attr.navigationIcon
import android.R.attr.title
import android.os.Bundle
import android.util.Log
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mylogin.model.Usuario
import com.example.mylogin.ui.theme.MyLoginTheme
import com.example.mylogin.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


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
                    navController.popBackStack("login",inclusive = false,)
                },
                navController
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

        composable("insertar") {
            //PantallaInsertar()
        }
        composable("ver") {
            PantallaVer()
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
    onLogout : () -> Unit,
    navController: NavHostController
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

        Button(onClick = { navController.navigate("insertar") }) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Insertar registro")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { navController.navigate("ver") }) {
            Icon(Icons.Default.List, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Ver registros")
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

//@Composable
//fun PantallaInsertar(){
//    var nombre by remember { mutableStateOf(TextFieldValue("")) }
//    var email by remember { mutableStateOf(TextFieldValue("")) }
//    var mensaje by remember { mutableStateOf("") }
//
//    Column(
//        modifier = Modifier.fillMaxSize().padding(24.dp),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Text("Insertar Usuario", style = MaterialTheme.typography.headlineMedium)
//        Spacer(modifier = Modifier.height(12.dp))
//        TextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
//        Spacer(modifier = Modifier.height(12.dp))
//        TextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Button(onClick = {
//            val call = RetrofitClient.instance.insertarUsuario(nombre.text, email.text)
//            call.enqueue(object : Callback<String> {
//                override fun onResponse(call: Call<String>, response: Response<String>) {
//                    mensaje = "Insertado correctamente"
//                }
//
//                override fun onFailure(call: Call<String>, t: Throwable) {
//                    mensaje = "Error: ${t.message}"
//                }
//            })
//        }) {
//            Text("Guardar")
//        }
//
//        Spacer(modifier = Modifier.height(12.dp))
//        Text(mensaje)
//    }
//}


@Composable
fun PantallaVer(){
    var usuarios by remember { mutableStateOf<List<Usuario>>(emptyList()) }


    LaunchedEffect(Unit) {
        val call = RetrofitClient.instance.obtenerUsuarios()
        Log.d("Retrofit", "Cargando usuarios...")

        call.enqueue(object : Callback<List<Usuario>> {

            override fun onResponse(call: Call<List<Usuario>>, response: Response<List<Usuario>>) {
                if (response.isSuccessful) {
                    Log.d("Retrofit", "Respuesta exitosa: ${response.body()}")
                    usuarios = response.body() ?: emptyList()
                    println("✅ Recibidos: ${usuarios.size} usuarios")
                } else {
                    Log.e("Retrofit", "Error en respuesta: ${response.code()}")
                    println("❌ Error HTTP ${response.code()}")
                }
            }

            override fun onFailure(call: Call<List<Usuario>>, t: Throwable) {
                usuarios = emptyList()
            }
        })
    }

    LazyColumn {
        items(usuarios) { u ->
            Text("${u.nombre} - ${u.email}")
        }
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