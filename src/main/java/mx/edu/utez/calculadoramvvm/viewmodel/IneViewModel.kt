package mx.edu.utez.calculadoramvvm.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import mx.edu.utez.calculadoramvvm.R
import mx.edu.utez.calculadoramvvm.data.model.Ine

class IneViewModel: ViewModel() {
    val _ine = MutableStateFlow<List<Ine>>(emptyList())
    val ine: StateFlow<List<Ine>> = _ine

    init {
        _ine.value = listOf(
            Ine("Angulo", "Rojas", "Getsai", "Calle del Sol #123", "Centro", "Morelos",
                "ANGG890123HMRJTS09", "AURG050501HMRJTS09", "2005-05-01", "0123", "2024", "2034", "Hombre", R.drawable.h, R.drawable.firma),
            Ine("López", "Martínez", "Sofía", "Av. Jardín 45", "San Pedro", "CDMX",
                "LOMS040102MDFRTS08", "LOMS040102MDFRTS08", "2004-01-02", "0456", "2023", "2033", "Mujer", R.drawable.m, R.drawable.firma),
            Ine("Pérez", "Gómez", "Luis", "Calle Luna 67", "Centro", "Puebla",
                "PEGL990420HPBRNS07", "PEGL990420HPBRNS07", "1999-04-20", "0234", "2021", "2031", "Hombre", R.drawable.h, R.drawable.firma),
            Ine("Ramírez", "Santos", "Ana", "Privada del Bosque 12", "Norte", "Jalisco",
                "RASA030505MJCRNS06", "RASA030505MJCRNS06", "2003-05-05", "0678", "2022", "2032", "Mujer", R.drawable.m, R.drawable.firma),
            Ine("Flores", "Morales", "Carlos", "Calle Río 33", "Sur", "Guerrero",
                "FLOC950715HGRRRS05", "FLOC950715HGRRRS05", "1995-07-15", "0129", "2020", "2030", "Hombre", R.drawable.h, R.drawable.firma),
            Ine("Torres", "Vega", "Fernanda", "Av. Central 100", "Oeste", "Yucatán",
                "TOVE021104MYCGRN03", "TOVE021104MYCGRN03", "2002-11-04", "0345", "2024", "2034", "Mujer", R.drawable.m, R.drawable.firma),
            Ine("Hernández", "Ruiz", "Diego", "Calle Sol 99", "Centro", "Veracruz",
                "HERD970818HVCRNZ02", "HERD970818HVCRNZ02", "1997-08-18", "0111", "2022", "2032", "Hombre", R.drawable.h, R.drawable.firma),
            Ine("Navarro", "Salas", "Valeria", "Camino Real 77", "Poniente", "Querétaro",
                "NASV010920MQTRLR01", "NASV010920MQTRLR01", "2001-09-20", "0222", "2023", "2033", "Mujer", R.drawable.m, R.drawable.firma),
            Ine("Ortega", "Luna", "Andrés", "Calle Palma 8", "Centro", "Oaxaca",
                "ORLA981212HOAXNN01", "ORLA981212HOAXNN01", "1998-12-12", "0155", "2021", "2031", "Hombre", R.drawable.h, R.drawable.firma),
            Ine("García", "Vargas", "Paola", "Av. Hidalgo 23", "Este", "Chiapas",
                "GAVP000711MCHPRS01", "GAVP000711MCHPRS01", "2000-07-11", "0333", "2022", "2032", "Mujer", R.drawable.m, R.drawable.firma)
        )

    }

    fun clickIne(p:Ine){
        println("has tocado el ${p.nombre}")
    }
}