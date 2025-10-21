package com.davidchura.sistema5027.pages

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.davidchura.sistema5027.R
import com.davidchura.sistema5027.pages.ui.theme.Sistema5027Theme
import com.davidchura.sistema5027.utils.API_URL
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface DirectoresActualizarService {
    @FormUrlEncoded
    @POST(value = "directoresupdate.php")
    suspend fun directoresActualizar(
        @Field(value = "iddirector") iddirector: Int,
        @Field(value = "nombres") nombres: String,
        @Field(value = "peliculas") peliculas: String
    ): String
}

object RetrofitDirectoresActualizar {
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(API_URL) // Assuming API_URL is defined elsewhere
        .addConverterFactory(ScalarsConverterFactory.create())
        .build()

    val apiService: DirectoresActualizarService = retrofit.create(DirectoresActualizarService::class.java)
}
class DirectoresActualizarActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Assuming this is an extension function/call for full-screen UI
        // Para leer los datos que se envian a este activity
        val bundle = intent.extras
        val viddirector = bundle!!.getInt( "iddirector")
        val vnombres = bundle.getString("nombres")
        val vpeliculas = bundle.getString("peliculas")

        setContent {
            Sistema5027Theme {
                var iddirector by remember { mutableStateOf(value = viddirector.toString()) }
                var nombres by remember { mutableStateOf(value = vnombres) }
                var peliculas by remember { mutableStateOf(value = vpeliculas) }
                val api = RetrofitDirectoresActualizar.apiService

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(all = dimensionResource(R.dimen.espacio_4)),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Actualizar director",
                        style = MaterialTheme.typography.headlineLarge
                    )
                    Spacer(Modifier.height(height = dimensionResource(
                        R.dimen.espacio_2
                    )))
                    OutlinedTextField(
                        label = { Text(text = "Código") },
                        value = iddirector.toString(),
                        onValueChange = {}, // El cuerpo de la lambda está vacío en la imagen
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(height = dimensionResource(
                        R.dimen.espacio_2
                    )))
                    OutlinedTextField(
                        label = { Text(text = "Nombres") },
                        value = nombres.toString(),
                        onValueChange = { nombres = it },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(height = dimensionResource(
                        R.dimen.espacio_2
                    )))
                    OutlinedTextField(
                        label = { Text(text = "Películas") },
                        value = peliculas.toString(),
                        onValueChange = { peliculas = it },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(dimensionResource(R.dimen.espacio_2)))
                    OutlinedButton (onClick = {
                        lifecycleScope.launch {
                            val respuesta = api.directoresActualizar(Integer.parseInt(iddirector),nombres.toString(),peliculas.toString())
                            Toast.makeText(this@DirectoresActualizarActivity,
                                "Se ha actualizado el nuevo director con el codigo $iddirector",
                                Toast.LENGTH_SHORT).show()
                            startActivity(Intent(this@DirectoresActualizarActivity,
                                DirectoresActivity::class.java))
                        }
                    }) {
                        Text(text = "Actualizar")
                    }
                }

            }
        }
    }
}
