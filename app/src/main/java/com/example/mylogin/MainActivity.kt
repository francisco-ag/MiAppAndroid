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
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.text.style.TextAlign
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


import coil.compose.AsyncImage
import com.example.mylogin.PokemonResponse
import com.example.mylogin.PokeApiService
import retrofit2.*
import retrofit2.converter.gson.GsonConverterFactory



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
                },
                navController = navController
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

        composable("pokeapi") {
           // PantallaPokeApi(onBack = { navController.popBackStack() })
            PokeScreen()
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
    navController: androidx.navigation.NavHostController
) {

    val mensajes = listOf(
        "Mensaje 1 : Bienvenido a la app",
        "Mensaje 2 : Revisa Notificaciones",
        "Mensaje 3 : Configura tu perfil",
        "Mensaje 4 : Cierra sesión al terminar"
    )

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Bienvenido $nombre",
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(modifier = Modifier.height(12.dp))
        TextButton(
            onClick = onLogout
        ) {
            Text("Cerrar Sesión", color = Color.Blue)
        }
        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(mensajes) { mensaje ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onItemClick(mensaje) },
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.LightGray
                    ),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(19.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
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

        Button(
            onClick = { navController.navigate("pokeapi") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("PokeAPI")
        }

        Spacer(modifier = Modifier.height(16.dp))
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

//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun PantallaPokeApi(onBack: () -> Unit) {
//    var pokemons by remember { mutableStateOf<List<Pokemon>>(emptyList()) }
//    var isLoading by remember { mutableStateOf(true) }
//
//    LaunchedEffect(Unit) {
//        RetrofitPokeClient.instance.getPokemons().enqueue(object : Callback<PokemonResponse> {
//            override fun onResponse(call: Call<PokemonResponse>, response: Response<PokemonResponse>) {
//                if (response.isSuccessful) {
//                    pokemons = response.body()?.results ?: emptyList()
//                }
//                isLoading = false
//            }
//
//            override fun onFailure(call: Call<PokemonResponse>, t: Throwable) {
//                t.printStackTrace()
//                isLoading = false
//            }
//        })
//    }
//
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = { Text("PokeAPI") },
//                navigationIcon = {
//                    IconButton(onClick = onBack) {
//                        Icon(Icons.Default.Info, contentDescription = "Regresar")
//                    }
//                }
//            )
//        }
//    ) { innerPadding ->
//        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
//            when {
//                isLoading -> {
//                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
//                }
//
//                pokemons.isEmpty() -> {
//                    Text(
//                        "No se pudieron cargar los Pokémon",
//                        modifier = Modifier.align(Alignment.Center),
//                        textAlign = TextAlign.Center
//                    )
//                }
//
//                else -> {
//                    LazyColumn(
//                        modifier = Modifier.fillMaxSize().padding(16.dp),
//                        verticalArrangement = Arrangement.spacedBy(8.dp)
//                    ) {
//                        items(pokemons) { pokemon ->
//                            Card(
//                                modifier = Modifier.fillMaxWidth(),
//                                elevation = CardDefaults.cardElevation(4.dp)
//                            ) {
//                                Text(
//                                    text = pokemon.name.replaceFirstChar { it.uppercase() },
//                                    modifier = Modifier.padding(16.dp),
//                                    style = MaterialTheme.typography.bodyLarge
//                                )
//                            }
//                        }
//                    }
//                }
//            }
//        }
//    }
//}

@Composable
fun PokeScreen() {
    var pokemonName by remember { mutableStateOf("") }
    var pokemonImageUrl by remember { mutableStateOf("") }
    var searchText by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Consulta Pokémon",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = searchText,
            onValueChange = { searchText = it },
            label = { Text("Nombre del Pokémon") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (searchText.isNotBlank()) {
                    val call = RetrofitPokeClient.instance.getPokemon(searchText.lowercase())
                    try {
                        call.enqueue(object : Callback<PokemonResponse> {
                            override fun onResponse(
                                call: Call<PokemonResponse>,
                                response: Response<PokemonResponse>
                            ) {
                                if (response.isSuccessful && response.body() != null) {
                                    val pokemon = response.body()!!
                                    pokemonName = pokemon.name
                                    pokemonImageUrl = pokemon.sprites.front_default ?: ""
                                    mensaje = ""
                                } else {
                                    pokemonName = ""
                                    pokemonImageUrl = ""
                                    mensaje = "Pokémon no encontrado"
                                }
                            }

                            override fun onFailure(call: Call<PokemonResponse>, t: Throwable) {
                                pokemonName = ""
                                pokemonImageUrl = ""
                                mensaje = "Error: ${t.localizedMessage}"
                                Log.e("PokeAPI", "Error: ", t)
                            }
                        })
                    } catch (e: Exception) {
                        mensaje = "Error inesperado: ${e.localizedMessage}"
                        Log.e("PokeAPI", "Excepción: ", e)
                    }
                } else {
                    mensaje = "Escribe un nombre primero"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buscar Pokémon")
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (pokemonName.isNotEmpty()) {
            Text("Nombre: ${pokemonName.replaceFirstChar { it.uppercase() }}")
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (pokemonImageUrl.isNotEmpty()) {
            AsyncImage(
                model = pokemonImageUrl,
                contentDescription = "Imagen de Pokémon",
                modifier = Modifier.size(150.dp)
            )
        }

        if (mensaje.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(mensaje, color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(32.dp))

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