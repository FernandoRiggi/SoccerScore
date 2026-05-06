# SoccerScore

Aplicativo Android desenvolvido em Kotlin com Jetpack Compose para simular o placar de uma partida de futebol.

O projeto foi desenvolvido como exercício da disciplina de Programação para Dispositivos Móveis, utilizando três telas, navegação com Navigation Compose e passagem de parâmetros entre as telas.

## Funcionalidades

- Cadastro do nome dos dois times.
- Cadastro dos gols de cada time.
- Validação dos campos obrigatórios.
- Validação dos gols como números inteiros maiores ou iguais a zero.
- Exibição do resumo da partida.
- Confirmação do resultado final.
- Exibição do vencedor ou mensagem de empate.
- Opção de editar os dados antes da confirmação.
- Opção de iniciar um novo jogo.

## Telas do aplicativo

### Tela 1 - Configuração da Partida

Nesta tela, o usuário informa:

- Nome do Time A
- Nome do Time B
- Gols do Time A
- Gols do Time B

Após preencher os dados corretamente, o usuário pode clicar no botão **Ver Resultado** para avançar para a tela de resumo.

### Tela 2 - Resumo da Partida

Nesta tela, o aplicativo exibe os dados informados:

- Nome dos times
- Placar da partida

O usuário pode confirmar o resultado ou voltar para editar as informações.

### Tela 3 - Resultado Final

Nesta tela, o aplicativo exibe o resultado da partida:

- Se o Time A tiver mais gols, o Time A vence.
- Se o Time B tiver mais gols, o Time B vence.
- Se os dois times tiverem a mesma quantidade de gols, é exibida uma mensagem de empate.

O usuário também pode iniciar um novo jogo.

## Tecnologias utilizadas

- Kotlin
- Android Studio
- Jetpack Compose
- Material 3
- Navigation Compose

## Estrutura principal do projeto

```text
app/src/main/java/br/edu/ifsp/scl/bes/prdm/sc304453x/soccerscore
│
├── MainActivity.kt
│
├── ui
│   ├── composable
│   │   ├── MatchConfigScreen.kt
│   │   ├── MatchSummaryScreen.kt
│   │   └── MatchResultScreen.kt
│   │
│   ├── navigation
│   │   └── SoccerScoreNavHost.kt
│   │
│   └── theme
│       └── SoccerScoreTheme.kt