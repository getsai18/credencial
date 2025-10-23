package mx.edu.utez.calculadoramvvm.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import mx.edu.utez.calculadoramvvm.ui.components.ineList
import mx.edu.utez.calculadoramvvm.ui.components.texts.txtI
import mx.edu.utez.calculadoramvvm.viewmodel.IneViewModel

@Composable
fun ineScreen(viewModel : IneViewModel){
    Column {
        txtI("Usuarios", 10)
        val ines by viewModel.ine.collectAsStateWithLifecycle()
        ineList(ines) {viewModel::clickIne }
    }

}