package br.edu.ifsp.scl.bes.prdm.sc304453x.soccerscore.ui.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import br.edu.ifsp.scl.bes.prdm.sc304453x.soccerscore.ui.composable.MatchConfigScreen
import br.edu.ifsp.scl.bes.prdm.sc304453x.soccerscore.ui.composable.MatchResultScreen
import br.edu.ifsp.scl.bes.prdm.sc304453x.soccerscore.ui.composable.MatchSummaryScreen

object SoccerScoreRoutes {
    val matchConfig = "match_config"

    val matchSummaryPattern =
        "match_summary/{teamA}/{teamB}/{scoreA}/{scoreB}"

    val matchResultPattern =
        "match_result/{teamA}/{teamB}/{scoreA}/{scoreB}"

    fun matchSummary(
        teamA: String,
        teamB: String,
        scoreA: Int,
        scoreB: Int
    ): String {
        // Uri.encode evita problemas com espaços, acentos e caracteres especiais nos nomes dos times.
        return "match_summary/${Uri.encode(teamA)}/${Uri.encode(teamB)}/$scoreA/$scoreB"
    }

    fun matchResult(
        teamA: String,
        teamB: String,
        scoreA: Int,
        scoreB: Int
    ): String {
        // Monta a rota da tela de resultado final com os dados recebidos da partida.
        return "match_result/${Uri.encode(teamA)}/${Uri.encode(teamB)}/$scoreA/$scoreB"
    }
}

@Composable
fun SoccerScoreNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = SoccerScoreRoutes.matchConfig
    ) {
        composable(route = SoccerScoreRoutes.matchConfig) {
            MatchConfigScreen(
                onSeeResultClick = { teamA, teamB, scoreA, scoreB ->
                    // Navega para a tela de resumo passando os dados digitados pelo usuário.
                    navController.navigate(
                        SoccerScoreRoutes.matchSummary(
                            teamA = teamA,
                            teamB = teamB,
                            scoreA = scoreA,
                            scoreB = scoreB
                        )
                    )
                }
            )
        }

        composable(
            route = SoccerScoreRoutes.matchSummaryPattern,
            arguments = listOf(
                navArgument("teamA") {
                    type = NavType.StringType
                },
                navArgument("teamB") {
                    type = NavType.StringType
                },
                navArgument("scoreA") {
                    type = NavType.IntType
                },
                navArgument("scoreB") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            // Recupera os parâmetros enviados pela Tela 1.
            val teamA = backStackEntry.arguments?.getString("teamA").orEmpty()
            val teamB = backStackEntry.arguments?.getString("teamB").orEmpty()
            val scoreA = backStackEntry.arguments?.getInt("scoreA") ?: 0
            val scoreB = backStackEntry.arguments?.getInt("scoreB") ?: 0

            MatchSummaryScreen(
                teamA = teamA,
                teamB = teamB,
                scoreA = scoreA,
                scoreB = scoreB,
                onConfirmResultClick = {
                    // Navega para a tela de resultado final mantendo os mesmos dados da partida.
                    navController.navigate(
                        SoccerScoreRoutes.matchResult(
                            teamA = teamA,
                            teamB = teamB,
                            scoreA = scoreA,
                            scoreB = scoreB
                        )
                    )
                },
                onEditClick = {
                    // Volta para a tela anterior para permitir a edição dos dados.
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = SoccerScoreRoutes.matchResultPattern,
            arguments = listOf(
                navArgument("teamA") {
                    type = NavType.StringType
                },
                navArgument("teamB") {
                    type = NavType.StringType
                },
                navArgument("scoreA") {
                    type = NavType.IntType
                },
                navArgument("scoreB") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            // Recupera os parâmetros enviados pela Tela 2.
            val teamA = backStackEntry.arguments?.getString("teamA").orEmpty()
            val teamB = backStackEntry.arguments?.getString("teamB").orEmpty()
            val scoreA = backStackEntry.arguments?.getInt("scoreA") ?: 0
            val scoreB = backStackEntry.arguments?.getInt("scoreB") ?: 0

            MatchResultScreen(
                teamA = teamA,
                teamB = teamB,
                scoreA = scoreA,
                scoreB = scoreB,
                onNewGameClick = {
                    // Remove as telas anteriores da pilha e reinicia o fluxo na tela inicial.
                    navController.navigate(SoccerScoreRoutes.matchConfig) {
                        popUpTo(SoccerScoreRoutes.matchConfig) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}