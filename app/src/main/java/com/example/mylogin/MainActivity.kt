package com.example.mylogin

import ads_mobile_sdk.h6
import android.R.attr.navigationIcon
import android.R.attr.title
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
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
import com.example.mylogin.ui.theme.MyLoginTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyLoginTheme {
                PantallaLogin()

            }
        }
    }
}


@Composable
fun PantallaLogin(){
    var usuario  by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mensaje  by remember { mutableStateOf("") }

    var loggedIn by remember { mutableStateOf(false) }

    if(loggedIn) {
        PantallaBienvenida(usuario)

    }else{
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
                        loggedIn = true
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
}

@Composable
fun PantallaBienvenida(nombre : String){

    val mensajes = listOf(
        "Mensaje 1 : Bienvenido a la app",
        "Mensaje 2 : Revisa Notificaciones",
        "Mensaje 3 : Configura tu perfil",
        "Mensaje 4 : Cierra sesión al terminar",
        "Mensaje 1 : Bienvenido a la app",
        "Mensaje 2 : Revisa Notificaciones",
        "Mensaje 3 : Configura tu perfil",
        "Mensaje 4 : Cierra sesión al terminar",
        "Mensaje 1 : Bienvenido a la app",
        "Mensaje 2 : Revisa Notificaciones",
        "Mensaje 3 : Configura tu perfil",
        "Mensaje 4 : Cierra sesión al terminar",
        "Mensaje 1 : Bienvenido a la app",
        "Mensaje 2 : Revisa Notificaciones",
        "Mensaje 3 : Configura tu perfil",
        "Mensaje 4 : Cierra sesión al terminar",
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
        Text("Has iniciado Sesion Correctamente")
        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn (
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ){
            items(mensajes){ mensaje ->
//                Text(
//                    text = mensaje,
//                    style = MaterialTheme.typography.bodyMedium,
//                    modifier = Modifier
//                        .background(Color.Yellow)
//                        .padding(8.dp)
//                )
                  Card(
                      modifier = Modifier.fillMaxWidth(),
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

@Preview(showBackground = true)
@Composable
fun myPreview(){
    MyLoginTheme {
        Surface {
            // Cambiar aqui por la funcion
            // Composable que necesites ver

            PantallaBienvenida("Francisco")
        }
    }
}