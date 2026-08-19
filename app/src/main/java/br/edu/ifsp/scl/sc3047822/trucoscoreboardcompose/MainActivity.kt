package br.edu.ifsp.scl.sc3047822.trucoscoreboardcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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

enum class ScoreAction { PLUS_ONE, TRUCO }

const val MAX_SCORE = 12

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

    val gameIsOver = teamAPointing == MAX_SCORE ||
            teamBPointing == MAX_SCORE

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            TeamColumn(
                "Equipe A",
                teamAPointing,
                gameIsOver,
                onValueChange = { teamAPointing = it },
            )
            TeamColumn(
                "Equipe B",
                teamBPointing,
                gameIsOver,
                onValueChange = { teamBPointing = it },
            )
        }
        TrucoStoreBoardButton(
            text = "Reiniciar",
            color = Color.Gray,
            action = { teamAPointing = 0; teamBPointing = 0; }
        )
    }
}

@Preview
@Composable
fun ScoreBoardScreenPreview() {
    TrucoScoreBoardComposeTheme {
        ScoreBoardScreen()
    }
}

@Composable
fun TeamColumn(
    teamName: String,
    value: Int,
    gameIsOver: Boolean,
    onValueChange: (Int) -> Unit,
) {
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
                if (value == MAX_SCORE) 1f else 0f
            )
        )
        Text(teamName, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Text(value.toString(), fontSize = 30.sp)
        ScoreAction.entries.forEach { scoreAction ->
            ScoreButton(
                value = value,
                gameIsOver = gameIsOver,
                scoreAction = scoreAction,
                onValueChange = onValueChange,
            )
        }
    }
}

@Preview
@Composable
fun TeamColumnPreview() {
    TrucoScoreBoardComposeTheme {
        TeamColumn("Equipe A", 0, false, onValueChange = {})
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
    ) {
        Text(
            "Truco".uppercase(),
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
    }
}

@Composable
fun ScoreButton(
    value: Int,
    gameIsOver: Boolean,
    scoreAction: ScoreAction,
    onValueChange: (Int) -> Unit,
) {
    val isTrucoButton = scoreAction == ScoreAction.TRUCO

    TrucoStoreBoardButton(
        text = if (!isTrucoButton) "+ 1" else "Truco".uppercase(),
        enabled = !gameIsOver && if (!isTrucoButton) value < MAX_SCORE else value < 11,
        color = if (!isTrucoButton) Color.Blue else Color.Red,
        action = {
            val newValue = when {
                !isTrucoButton -> value + 1
                value > 9 -> value + 2
                else -> value + 3
            }

            onValueChange(newValue)
        }
    )
}

@Preview
@Composable
fun ScoreButtonPreview() {
    ScoreButton(0, false, ScoreAction.PLUS_ONE) {}
}