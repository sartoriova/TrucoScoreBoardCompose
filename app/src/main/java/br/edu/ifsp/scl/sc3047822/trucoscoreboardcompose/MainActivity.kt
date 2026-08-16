package br.edu.ifsp.scl.sc3047822.trucoscoreboardcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifsp.scl.sc3047822.trucoscoreboardcompose.ui.theme.TrucoScoreBoardComposeTheme
import java.util.Locale.getDefault

enum class ScoreAction { PLUS_ONE, TRUCO }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TrucoScoreBoardComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ScoreBoardScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ScoreBoardScreen(modifier: Modifier = Modifier) {
    var teamAPointing by remember {
        mutableIntStateOf(0)
    }

    var teamBPointing by remember {
        mutableIntStateOf(0)
    }

    Column(
        modifier = modifier.fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            modifier = modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            TeamAColumn(teamAPointing, onValueChange = { teamAPointing = it })
            TeamBColumn(teamBPointing, onValueChange = { teamBPointing = it })
        }
        TrucoStoreBoardButton(
            text = "Reiniciar",
            color = Color.Gray,
            action = { teamAPointing = 0; teamBPointing = 0 }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ScoreBoardScreenPreview() {
    TrucoScoreBoardComposeTheme {
        ScoreBoardScreen()
    }
}

@Composable
fun TeamAColumn(value: Int, onValueChange: (Int) -> Unit) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Campeã".uppercase(getDefault()),
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Green,
            modifier = Modifier.alpha(
                if (value == 12) 1f else 0f
            )
        )
        Text("Equipe A", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Text(value.toString(), fontSize = 30.sp)
        ScoreButton(
            value = value,
            scoreAction = ScoreAction.PLUS_ONE,
            onValueChange = onValueChange
        )
        ScoreButton(
            value = value,
            scoreAction = ScoreAction.TRUCO,
            onValueChange = onValueChange
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TeamAColumnPreview() {
    val teste = 0

    TrucoScoreBoardComposeTheme {
        TeamAColumn(teste, onValueChange = {})
    }
}

@Composable
fun TeamBColumn(value: Int, onValueChange: (Int) -> Unit) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Campeã".uppercase(),
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Green,
            modifier = Modifier.alpha(
                if (value == 12) 1f else 0f
            )
        )
        Text("Equipe B", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Text(value.toString(), fontSize = 30.sp)
        ScoreButton(
            value = value,
            scoreAction = ScoreAction.PLUS_ONE,
            onValueChange = onValueChange
        )
        ScoreButton(value = value, scoreAction = ScoreAction.TRUCO, onValueChange = onValueChange)
    }
}

@Preview(showBackground = true)
@Composable
fun TeamBColumnPreview() {
    val teste = 0

    TrucoScoreBoardComposeTheme {
        TeamBColumn(teste, onValueChange = {})
    }
}

@Composable
fun TrucoStoreBoardButton(text: String, color: Color, enabled: Boolean = true, action: () -> Unit) {
    Button(
        onClick = action,
        colors = ButtonDefaults.buttonColors(containerColor = color),
        enabled = enabled,
    ) { Text(text, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp) }
}

@Preview
@Composable
fun TrucoStoreBoardButton() {
    Button(
        onClick = {},
        colors = ButtonDefaults.buttonColors(containerColor = Color.Blue),
        enabled = true
    ) { Text("teste", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp) }
}

@Composable
fun ScoreButton(value: Int, scoreAction: ScoreAction, onValueChange: (Int) -> Unit) {
    val isTrucoButton = scoreAction == ScoreAction.TRUCO

    TrucoStoreBoardButton(
        text = if (!isTrucoButton) "+ 1" else "Truco".uppercase(),
        enabled = if (!isTrucoButton) value < 12 else value < 11,
        color = if (!isTrucoButton) Color.Blue else Color.Red,
        action = { onValueChange(if (!isTrucoButton) value + 1 else if (value > 9) value + 2 else value + 3) }
    )
}