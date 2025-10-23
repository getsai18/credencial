package mx.edu.utez.calculadoramvvm.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mx.edu.utez.calculadoramvvm.R
import mx.edu.utez.calculadoramvvm.data.model.Ine
import mx.edu.utez.calculadoramvvm.ui.components.images.CircularImage
import mx.edu.utez.calculadoramvvm.ui.components.images.img
import mx.edu.utez.calculadoramvvm.ui.components.images.imgDx
import mx.edu.utez.calculadoramvvm.ui.components.images.imgDxx
import mx.edu.utez.calculadoramvvm.ui.components.images.logoMexico
import mx.edu.utez.calculadoramvvm.ui.components.texts.campos
import mx.edu.utez.calculadoramvvm.ui.components.texts.txtI

@Composable
fun ineCard(p: Ine, x: (Ine) -> Unit) {
    Column {
        Card(
            modifier = Modifier.clickable { x(p) }
        ) {
            Row {
                logoMexico()
                txtI("Mexico", modifier = Modifier.padding(start = 15.dp))
                txtI("INSTITUTO NACIONAL ELECTORAL", modifier = Modifier.padding(start = 15.dp))


            }
            Row  {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    img(p.img)
                    imgDxx(p.firma)
                }
                Row {
                    Column {
                        txtI("Nombre", 3)
                        campos(p.apellido1)
                        campos(p.apellido2)
                        campos(p.nombre)

                        txtI("Domicilio", 3, modifier = Modifier.padding(top = 2.dp))
                        campos(p.direccion)
                        campos(p.colonia)
                        campos(p.estado)
                        campos("Clave de lector "+p.claveLector)
                        txtI("CURP",3)
                        campos(p.cur)
                        txtI("FECHA DE NACIMIENTO"+"          SECCION",3)
                        campos(p.fechaNacimiento+"                                  "+p.seccion)

                    }

                }
                Row {
                    Column (modifier = Modifier.padding(start = 30.dp)) {
                        txtI("Sexo",3)
                        campos(p.sexo)
                        imgDx(p.img)
                        txtI("ANIO DE REGISTRO", 3, modifier = Modifier.padding(top = 3.dp))
                        campos(p.anioRegistro)
                        txtI("VIGENCIA", 3, modifier = Modifier.padding(top = 3.dp))
                        campos(p.vigencia)

                    }
                }
            }

        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun arr(){
    val ine = Ine(
        apellido1 = "Angulo",
        apellido2 = "Rojas",
        nombre = "Getsai",
        direccion = "Calle del Sol #123",
        colonia = "Centro",
        estado = "Morelos",
        claveLector = "ANGG890123HMRJTS09",
        cur = "AURG050501HMRJTS09",
        fechaNacimiento = "2005-05-01",
        seccion = "0123",
        anioRegistro = "2024",
        vigencia = "2034",
        sexo = "Hombre",
        img = R.drawable.h,
        firma = R.drawable.firma
    )


    ineCard(ine) { }
}


