package br.com.rm558179

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.rm558179.ui.theme.CP01Theme
import org.intellij.lang.annotations.JdkConstants.HorizontalAlignment

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CP01Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PlayStationScreenPortrait()
                }
            }
        }
    }
}

@Composable
fun PlayStationScreenPortrait(modifier: Modifier = Modifier) {
    var consoleSelected by remember { mutableStateOf(consoles.first()) }
    consoleSelected = consoles[trocarConsole()]
    Box(modifier = modifier.padding(16.dp)) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment =
                Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ConsoleLogo()
            Spacer(modifier = Modifier.weight(1f))
            ConsoleCard(consoleSelected)
            Spacer(modifier = Modifier.weight(1f))
            Button(modifier = Modifier.fillMaxWidth(),
                onClick = { trocarConsole() }) {
                modifier.background(Color(0xFF1E1E2C))
                Text(
                    text = "-> Próximo Console"
                )
            }
        }
    }
}

@Composable
fun ConsoleLogo() {
    Text(
        modifier = Modifier
            .fillMaxWidth()
            .border(2.dp, Color.Black, shape = RoundedCornerShape(16.dp))
            .padding(3.dp),
        text = "PlayStation",
        textAlign = TextAlign.Center,
        style = TextStyle(
            fontSize = 46.sp,
            color = Color.Black,
            fontFamily = FontFamily(
                Font(
                    resId =
                        R.font.sony
                )
            )
        )
    )

}

data class Console(
    val name: String = "",
    val imageRes: Int = R.drawable.sony_playstation,
    val geracao: String = "",
    val ano: String = "",
    val fabricante: String =  ""
)

val consoles = listOf(
    Console("PlayStation 1",
    R.drawable.sony_playstation,
    "Geração 5",
    "1994",
    "Sony"),
    Console("PlayStation 2",
        R.drawable.sony_playstation_2,
        "Geração 6",
        "2000",
        "Sony"),
    Console("PlayStation 3",
        R.drawable.sony_playstation_3,
        "Geração 7",
        "2008",
        "Sony"),
    Console("PlayStation 4",
        R.drawable.sony_plasytation_4,
        "Geração 8",
        "2012",
        "Sony"),
    Console("Psp Vita",
        R.drawable.sony_psp_vita,
        "Geração 7",
        "2008",
        "Sony"),
    Console("Psp",
        R.drawable.sony_psp,
        "Geração 7",
        "2006",
        "Sony")
)


@Composable
fun ConsoleCard(console: Console){
    Column(horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.background(Color.LightGray)
            .fillMaxWidth()
            .padding(25.dp)) {
        Image(
            painter = painterResource(id = console.imageRes),
            contentDescription = console.name,
            modifier = Modifier.size(250.dp).background(Color.White)
        )
        Text(
            text = "Nome: " + console.name,
            fontSize = 25.sp
        )
        Text(
            text = "Geração: " + console.geracao,
            fontSize = 25.sp
        )
        Text(
            text = "Ano: " + console.ano,
            fontSize = 25.sp
        )
        Text(
            text = "Fabricante:" + console.fabricante,
            fontSize = 25.sp
        )
    }
}

fun trocarConsole(): Int {
    var indice: Int = 0;
    if(indice != consoles.size) {
        indice += 1;
    } else {
        indice = 0;
    }

    return indice;
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CP01Theme {
        PlayStationScreenPortrait()
    }
}