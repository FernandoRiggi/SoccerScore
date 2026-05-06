package br.edu.ifsp.scl.bes.prdm.sc304453x.soccerscore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import br.edu.ifsp.scl.bes.prdm.sc304453x.soccerscore.ui.navigation.SoccerScoreNavHost
import br.edu.ifsp.scl.bes.prdm.sc304453x.soccerscore.ui.theme.SoccerScoreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SoccerScoreTheme {
                // Composable principal responsável por controlar a navegação entre as telas.
                SoccerScoreNavHost()
            }
        }
    }
}