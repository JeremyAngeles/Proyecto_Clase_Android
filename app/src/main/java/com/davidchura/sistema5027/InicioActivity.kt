package com.davidchura.sistema5027
import androidx.compose.material3.CardDefaults
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage

import com.davidchura.sistema5027.pages.ClientesActivity
import com.davidchura.sistema5027.pages.DirectoresActivity
import com.davidchura.sistema5027.pages.EmpleadosActivity
import com.davidchura.sistema5027.pages.ProveedoresActivity
import com.davidchura.sistema5027.pages.TiendaActivity
import com.davidchura.sistema5027.ui.theme.Sistema5027Theme

class InicioActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val titulos = arrayOf("Proveedores", "Empleados", "Tienda",
            "Clientes", "Directores", "Salir")
        /*val iconosCard = arrayOf(
            Icons.Filled.AccountBox, Icons.Filled.Face, Icons.Filled.ShoppingCart,
            Icons.Filled.Person, Icons.Filled.Notifications, Icons.Filled.Close
        )*/
        val iconosCard = arrayOf(
            R.drawable.proveedor, R.drawable.emplead, R.drawable.tienda,
            R.drawable.cliente, R.drawable.direc, R.drawable.salir
        )

        enableEdgeToEdge()
        setContent {
            Sistema5027Theme {
                Scaffold (
                    topBar = {
                        TopAppBar(title = {Text(text = stringResource(
                            R.string.title_activity_inicio)) },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.secondary,
                                titleContentColor = Color.White
                            )
                        )
                    }
                ){


                    Column (modifier = Modifier.padding(it)){
                        Image(
                            painterResource(R.drawable.comprando2),
                            contentDescription = stringResource(R.string.foto_empezar),
                            modifier = Modifier.height(300.dp),
                            contentScale = ContentScale.Crop
                        )
                        LazyVerticalGrid(
                            modifier = Modifier.padding(dimensionResource(R.dimen.espacio_3)),
                            columns = GridCells.Fixed(2),
                            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.espacio_2)),
                            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.espacio_2))
                        ) {
                            items(titulos.size){ index ->
                                Card ( colors = CardDefaults.cardColors(
                                    // Aquí puedes usar cualquier color de tu MaterialTheme
                                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                                ),modifier = Modifier.clickable{
                                    seleccionarCard(index)
                                }){
                                    Column (modifier = Modifier.fillMaxWidth()
                                        .padding(dimensionResource(R.dimen.espacio_4)),
                                        horizontalAlignment = Alignment.CenterHorizontally){
                                        //Icon(iconosCard[index], contentDescription = null)
                                        Image(
                                            painterResource(iconosCard[index]), null,
                                            modifier = Modifier.height(60.dp),
                                            colorFilter = ColorFilter.tint(Color.White))
                                        Text(titulos[index])
                                    }
                                }
                            }
                        }
                    }//Column
                }
            }
        }
    }//onCreate
    fun seleccionarCard(index: Int) {
        Log.d("Posicion", index.toString())
        when(index){
            0 -> startActivity(Intent(this, ProveedoresActivity::class.java))
            1 -> startActivity(Intent(this, EmpleadosActivity::class.java))
            2 -> startActivity(Intent(this, TiendaActivity::class.java))
            3 -> startActivity(Intent(this, ClientesActivity::class.java))
            4 -> startActivity(Intent(this, DirectoresActivity::class.java))
            5 -> finish()
        }
    }
}//class
