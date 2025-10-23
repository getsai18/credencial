package mx.edu.utez.calculadoramvvm.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import mx.edu.utez.calculadoramvvm.data.model.Ine

@Composable
fun ineList(lista: List<Ine>,x: (Ine) -> Unit ){
    LazyColumn (verticalArrangement = Arrangement.spacedBy(16.dp)){
        items(items = lista, key = {it.cur}){ persona ->
            ineCard(persona) {x(persona)}

        }

    }
}