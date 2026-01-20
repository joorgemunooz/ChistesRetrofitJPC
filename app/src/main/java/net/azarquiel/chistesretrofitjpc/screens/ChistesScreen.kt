package net.azarquiel.chistesretrofitjpc.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.fromHtml
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import net.azarquiel.chistesretrofitjpc.R
import net.azarquiel.chistesretrofitjpc.model.Categoria
import net.azarquiel.chistesretrofitjpc.model.Chiste
import net.azarquiel.chistesretrofitjpc.viewmodel.MainViewModel


@Composable
fun ChistesScreen(navController: NavHostController, viewModel: MainViewModel) {
    val categoria = viewModel.getCategoriaSelected()
    Scaffold(
        topBar = { ChistesTopBar(categoria) },
        content = { padding ->
            ChistesContent(padding, viewModel, navController, categoria)
        }
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChistesTopBar(categoria: Categoria?) {
    TopAppBar(
        title = { Text(text = "Chistes de ${categoria!!.nombre}") },
        colors = topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.background
        )
    )
}
@Composable
fun ChistesContent(
    padding: PaddingValues,
    viewModel: MainViewModel,
    navController: NavHostController,
    categoria: Categoria?
) {
    viewModel.getChistes(categoria!!.id)
    val chistes = viewModel.chistes.observeAsState(listOf())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),)
    {
        LazyColumn(
            Modifier.background(colorResource(R.color.azuloscuro)),
        ) {
            items(chistes.value ?: emptyList()) { chiste ->
                ChisteCard(chiste, viewModel, navController)
            }
        }
    }
}
@Composable
fun ChisteCard(
    chiste: Chiste,
    viewModel: MainViewModel,
    navController: NavHostController
){
    var contenido = AnnotatedString.fromHtml(chiste.contenido).toString()
    contenido = if (contenido.length>30) contenido.substring(0, 30) else contenido
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp, 3.dp)
            .clickable(onClick = {
                // pasar a la siguiente pantalla la tapa elegida
                viewModel.setChisteSelected(chiste)
                // Navegar a la siguiente pantalla
                navController.navigate("DetailScreen")
            }),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.azulclaro),
            contentColor = colorResource(R.color.azuloscuro)),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(4.dp)
        ) {
            AsyncImage(
                model = "http://www.ies-azarquiel.es/paco/apichistes/img/${chiste.idcategoria}.png",
                contentDescription = "categoria",
                modifier = Modifier.weight(1F)
            )
            Column( modifier = Modifier.weight(3F),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "$contenido...",
                    fontSize = 22.sp,
                    textAlign = TextAlign.Center)
            }

        }
    }

}


