package br.edu.ifsp.scl.bes.prdm.sc304453x.soccerscore.ui.composable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifsp.scl.bes.prdm.sc304453x.soccerscore.ui.theme.SoccerScoreTheme

@Composable
fun MatchSummaryScreen(
    teamA: String,
    teamB: String,
    scoreA: Int,
    scoreB: Int,
    modifier: Modifier = Modifier,
    onConfirmResultClick: () -> Unit,
    onEditClick: () -> Unit
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = 24.dp,
                    end = 24.dp,
                    top = 56.dp,
                    bottom = 24.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Resumo da Partida",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Exibe o confronto entre os dois times informados na tela inicial.
            Text(
                text = "$teamA x $teamB",
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Exibe o placar informado pelo usuário.
            Text(
                text = "$scoreA x $scoreB",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = onConfirmResultClick
            ) {
                Text(text = "Confirmar Resultado")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = onEditClick
            ) {
                Text(text = "Editar")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MatchSummaryScreenPreview() {
    SoccerScoreTheme {
        MatchSummaryScreen(
            teamA = "Brasil",
            teamB = "Argentina",
            scoreA = 2,
            scoreB = 1,
            onConfirmResultClick = {},
            onEditClick = {}
        )
    }
}