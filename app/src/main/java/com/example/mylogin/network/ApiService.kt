package com.example.mylogin.network

import com.example.mylogin.model.Usuario
import retrofit2.Call
import retrofit2.http.*


interface ApiService {
    @GET("listar_usuario.php")
    fun obtenerUsuarios(): Call<List<Usuario>>

    @FormUrlEncoded
    @POST("insertar_usuario.php")
    fun insertarUsuario(
        @Field("nombre") nombre: String,
        @Field("email") email: String
    ): Call<String>
}