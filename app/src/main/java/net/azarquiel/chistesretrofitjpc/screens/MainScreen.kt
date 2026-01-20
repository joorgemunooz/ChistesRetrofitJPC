package net.azarquiel.chistesretrofitjpc.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import net.azarquiel.chistesretrofitjpc.R
import net.azarquiel.chistesretrofitjpc.model.Categoria
import net.azarquiel.chistesretrofitjpc.viewmodel.MainViewModel


@Composable
fun MainScreen(navController: NavHostController, viewModel: MainViewModel) {
    val textState = remember { mutableStateOf(TextFieldValue("")) }

    Scaffold(
        topBar = { MainTopBar(textState) },
        content = { padding ->
            MainContent(padding, viewModel, navController,textState)
        }
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopBar(textState: MutableState<TextFieldValue>) {
    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Categorias", Modifier
                    .padding(end = 10.dp))


                Box(modifier = Modifier.weight(1f)) {
                    SearchView(textState)
                }

            }
        },
    )
}
@Composable
fun MainContent(
    padding: PaddingValues,
    viewModel: MainViewModel,
    navController: NavHostController,
    textState: MutableState<TextFieldValue>
) {
    val categorias = viewModel.categorias.observeAsState(listOf())
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),)
    {
        LazyColumn(
            Modifier.background(colorResource(R.color.azuloscuro)),
        ) {
            items(categorias.value.filter {
                it.nombre
                    .contains(textState.value.text, ignoreCase = true)
            }
                ?: emptyList()) { categoria ->
                CategoriaCard(categoria, viewModel, navController)
            }
        }
    }
}
@Composable
fun CategoriaCard(
   categoria: Categoria,
    viewModel: MainViewModel,
    navController: NavHostController
){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp, 3.dp)
            .clickable(onClick = {
                // pasar a la siguiente pantalla la tapa elegida
                viewModel.setCategoriaSelected(categoria)
                // Navegar a la siguiente pantalla
                navController.navigate("ChistesScreen")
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
                model = "http://www.ies-azarquiel.es/paco/apichistes/img/${categoria.id}.png",
                contentDescription = "categoria",
                modifier = Modifier.weight(1F)
            )
            Column( modifier = Modifier.weight(3F),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "${categoria.nombre}",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center)
            }

        }
    }

}
@Composable
fun SearchView(state: MutableState<TextFieldValue>) {
    BasicTextField(
        value = state.value,
        onValueChange = { value ->
            state.value = value},
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(colorResource(R.color.azulclaro))
            .padding(16.dp, 3.dp)
        ,
        maxLines = 1,
        singleLine = true,
        textStyle = TextStyle(
            color = colorResource(R.color.azuloscuro), fontSize = 20.sp,
        ),
        decorationBox = {innerTextField ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (state.value.text.isEmpty()) {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = "Search Icon",
                        Modifier.wrapContentSize(),
                        tint = colorResource(R.color.azuloscuro))
                    Text(
                        text = "Search here...",
                        color = colorResource(R.color.azuloscuro)
                    )
                }
            }
            innerTextField()
        }
    )
}



