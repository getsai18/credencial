package mx.edu.utez.calculadoramvvm.ui.components.texts

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

@Composable
fun txtI(txt:String, t:Int){
    Text(txt, fontSize = t.sp)
}

@Composable
fun txtI(txt:String, t:Int, modifier: Modifier){
    Text(txt, fontSize = t.sp, modifier = modifier)
}

@Composable
fun txtI(txt:String){
    Text(txt, fontSize = 16.sp)
}

@Composable
fun txtI(txt:String, modifier: Modifier){
    Text(txt, modifier = modifier, fontSize = 7.sp)
}

@Composable
fun campos(txt:String){
    Text(txt, fontSize = 3.sp)

}

@Composable
fun campos(txt:String, modifier: Modifier){
    Text(txt, modifier = modifier)

}





