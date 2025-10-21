package com.davidchura.sistema5027.pages

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.davidchura.sistema5027.R
import com.davidchura.sistema5027.ui.theme.Sistema5027Theme
import com.davidchura.sistema5027.utils.UserStore
import com.davidchura.sistema5027.utils.datosUsuarios
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class PerfilActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Sistema5027Theme {
                var mostrarVentana by remember { mutableStateOf(false) }
                Column (modifier = Modifier.padding(dimensionResource(R.dimen.espacio_4)),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center){
                    Text(stringResource(R.string.title_activity_perfil),
                        style = MaterialTheme.typography.headlineLarge)
                    Spacer(Modifier.height(dimensionResource(R.dimen.espacio_3)))
                    Text(datosUsuarios.get("nombres").toString())
                    Text(datosUsuarios.get("cargo").toString())
                    Text(datosUsuarios.get("empresa").toString())
                    Button(onClick = {
                            mostrarVentana =true
                    }) {
                        Text("Cerrar Session")
                    }
                    if(mostrarVentana) {
                        AlertDialog(
                            onDismissRequest = {},
                            title = { Text("Cerrar Session") },
                            text = { Text("Estas Seguro que desea cerrar session?") },
                            confirmButton = {
                                Button(onClick = {
                                    lifecycleScope.launch {
                                        val userStore = UserStore(this@PerfilActivity)
                                        userStore.guardarDatosUsuario("")
                                        finish()
                                    }
                                }) {
                                    Text("si")
                                }
                            },
                            dismissButton = {

                                Button(onClick = {mostrarVentana=false}) {
                                    Text("no")
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

