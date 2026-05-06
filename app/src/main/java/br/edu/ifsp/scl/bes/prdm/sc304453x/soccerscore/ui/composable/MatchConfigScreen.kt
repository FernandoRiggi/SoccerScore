package br.edu.ifsp.scl.bes.prdm.sc304453x.soccerscore.ui.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifsp.scl.bes.prdm.sc304453x.soccerscore.ui.theme.SoccerScoreTheme

@Composable
fun MatchConfigScreen(
    modifier: Modifier = Modifier,
    onSeeResultClick: (String, String, Int, Int) -> Unit
) {
    // Estados dos nomes dos times. O rememberSaveable preserva os valores na rotação da tela.
    var teamA by rememberSaveable { mutableStateOf("") }
    var teamB by rememberSaveable { mutableStateOf("") }

    // Os gols são armazenados como texto para facilitar o uso com OutlinedTextField.
    var scoreA by rememberSaveable { mutableStateOf("") }
    var scoreB by rememberSaveable { mutableStateOf("") }

    // Controla quando as mensagens de erro devem aparecer.
    var showErrors by rememberSaveable { mutableStateOf(false) }

    val isTeamAError = showErrors && teamA.isBlank()
    val isTeamBError = showErrors && teamB.isBlank()

    val scoreAValue = scoreA.toIntOrNull()
    val scoreBValue = scoreB.toIntOrNull()

    val isScoreAError = showErrors && (scoreA.isBlank() || scoreAValue == null || scoreAValue < 0)
    val isScoreBError = showErrors && (scoreB.isBlank() || scoreBValue == null || scoreBValue < 0)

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
                )
                // Permite rolar a tela caso o teclado ou uma tela menor esconda os campos.
                .verticalScroll(rememberScrollState())
                // Adiciona espaço quando o teclado virtual está aberto.
                .imePadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Configuração da Partida",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = teamA,
                onValueChange = { teamA = it },
                label = { Text("Nome do Time A") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = isTeamAError,
                supportingText = {
                    if (isTeamAError) {
                        Text("Informe o nome do Time A")
                    }
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = teamB,
                onValueChange = { teamB = it },
                label = { Text("Nome do Time B") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = isTeamBError,
                supportingText = {
                    if (isTeamBError) {
                        Text("Informe o nome do Time B")
                    }
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = scoreA,
                onValueChange = { value ->
                    // Permite apenas números no campo de gols.
                    if (value.all { it.isDigit() }) {
                        scoreA = value
                    }
                },
                label = { Text("Gols do Time A") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = isScoreAError,
                supportingText = {
                    if (isScoreAError) {
                        Text("Informe um número inteiro maior ou igual a zero")
                    }
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = scoreB,
                onValueChange = { value ->
                    // Permite apenas números no campo de gols.
                    if (value.all { it.isDigit() }) {
                        scoreB = value
                    }
                },
                label = { Text("Gols do Time B") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = isScoreBError,
                supportingText = {
                    if (isScoreBError) {
                        Text("Informe um número inteiro maior ou igual a zero")
                    }
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    showErrors = true

                    val validScoreA = scoreA.toIntOrNull()
                    val validScoreB = scoreB.toIntOrNull()

                    // Valida todos os campos antes de permitir a navegação para o resumo.
                    val isValid =
                        teamA.isNotBlank() &&
                                teamB.isNotBlank() &&
                                validScoreA != null &&
                                validScoreB != null &&
                                validScoreA >= 0 &&
                                validScoreB >= 0

                    if (isValid) {
                        onSeeResultClick(
                            teamA.trim(),
                            teamB.trim(),
                            validScoreA,
                            validScoreB
                        )
                    }
                }
            ) {
                Text(text = "Ver Resultado")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MatchConfigScreenPreview() {
    SoccerScoreTheme {
        MatchConfigScreen(
            onSeeResultClick = { _, _, _, _ -> }
        )
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun MatchConfigScreenDarkPreview() {
    SoccerScoreTheme {
        MatchConfigScreen(
            onSeeResultClick = { _, _, _, _ -> }
        )
    }
}