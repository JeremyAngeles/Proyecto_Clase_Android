package com.davidchura.sistema5027

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.davidchura.sistema5027.ui.theme.Sistema5027Theme

class TerminosActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Sistema5027Theme {
                Column (modifier = Modifier.verticalScroll(rememberScrollState())
                    .padding(horizontal = dimensionResource(R.dimen.espacio_3),
                        vertical = dimensionResource(R.dimen.espacio_5))){
                    Text(text = stringResource(R.string.title_activity_terminos),
                        style = MaterialTheme.typography.headlineLarge)
                    Text(text = stringResource(R.string.terminos_texto))
                    Button(onClick = {
                        finish()//Para que se cierre el activity
                    },colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFA5D6A7), // Verde pálido
                        contentColor = Color.Black          // Texto negro
                    ),
                    ) {
                        Text(text = stringResource(R.string.cerrar))
                    }
                }
            }
        }
    }
}
