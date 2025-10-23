package mx.edu.utez.calculadoramvvm.data.model

import androidx.annotation.DrawableRes

data class Ine (
    // nombre
    val apellido1:String,
    val apellido2:String,
    val nombre:String,

    // domicilio
    val direccion:String,
    val colonia:String,
    val estado:String,

    // clave de lector
    val claveLector:String,
    val cur:String,
    val fechaNacimiento:String,

    val seccion:String,

    // anio de registro
    val anioRegistro:String,
    val vigencia:String,

    val sexo:String,


    @DrawableRes val img:Int,
    @DrawableRes val firma:Int
)