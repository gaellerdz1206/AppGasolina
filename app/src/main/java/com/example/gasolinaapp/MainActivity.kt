package com.example.gasolinaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gasolinaapp.ui.theme.GasolinaAppTheme
import java.text.NumberFormat


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GasolinaAppTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GasolinaAppLayout("Android")
                }
            }
        }
    }
}

@Composable
fun GasolinaAppLayout(name: String) {
    var preciolitroEntrada by remember{
        mutableStateOf("")
    }
    var cantlitrosEntrada by remember {
        mutableStateOf("")
    }
    var propinaEntrada by remember {
        mutableStateOf("")
    }
    var incluirPropina by remember {
        mutableStateOf(false)
    }

    val preciolitro = preciolitroEntrada.toDoubleOrNull() ?: 0.0
    val cantlitros = cantlitrosEntrada.toDoubleOrNull() ?: 0.0
    val propina = propinaEntrada.toDoubleOrNull() ?: 0.0

    val montoBase = preciolitro * cantlitros
    val montoTotal = if (incluirPropina) montoBase + propina else montoBase
    val montoFormateado = NumberFormat.getCurrencyInstance().format(montoTotal)

    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray)
            .wrapContentSize(Alignment.Center),
        horizontalAlignment =  Alignment.CenterHorizontally
    ){
        Text(
            text = "Calcular Monto de Gasolina",
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        EditNumberField(
            label = R.string.ingresa_gasolina,
            leadingIcon = R.drawable.money_gas ,
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            value = preciolitroEntrada,
            onValueChanged = {
                preciolitroEntrada=it
            }
        )

        EditNumberField(
            label = R.string.litros,
            leadingIcon = R.drawable.gasolina,
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            value = cantlitrosEntrada,
            onValueChanged = {
                cantlitrosEntrada=it
            }
        )

        EditNumberField(
            label = R.string.propina,
            leadingIcon = R.drawable.money_gas,
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            value = propinaEntrada,
            onValueChanged = {
                propinaEntrada = it
            }
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier= Modifier.padding(vertical = 12.dp)
        )
        {
            Text(text = "¿Incluir propina?")
            Switch(
                checked = incluirPropina,
                onCheckedChange =  {incluirPropina = it }
            )
        }

        Text(
            text = "Monto Total: $montoTotal",
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            modifier = Modifier.padding(top = 16.dp)
        )
    }

}

@Composable
fun EditNumberField(
    @StringRes label: Int,
    @DrawableRes leadingIcon: Int,
    keyboardOptions:KeyboardOptions,
    value: String,
    onValueChanged: (String) -> Unit,
    modifier: Modifier = Modifier
){
    TextField(
        label = { Text(text = stringResource(id = label))  },
        value = value,
        singleLine = true,
        leadingIcon = { Icon(painter = painterResource(id = leadingIcon) , contentDescription = null) },
        keyboardOptions = keyboardOptions,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min=56.dp),
        onValueChange = onValueChanged
    )

}

@Preview(showBackground = true)
@Composable
fun GasolinaAppLayoutPreview() {
    GasolinaAppTheme {
        GasolinaAppLayout("Android")
    }
}
private fun calcularMonto(precio: Double, cantlitros: Double, propina: Double): String {
    val monto = (precio * cantlitros) + propina
    return NumberFormat.getCurrencyInstance().format(monto)
}