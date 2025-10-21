package com.olddragon.app.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.olddragon.app.presentation.viewmodel.PersonagemViewModel
import com.olddragon.app.presentation.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CriacaoPersonagemScreen(viewModel: PersonagemViewModel) {
    val estado by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Criação de Personagem",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                navigationIcon = {
                    if (estado.etapa > 1) {
                        IconButton(onClick = viewModel::etapaAnterior) {
                            Icon(
                                Icons.Default.ArrowBack,
                                contentDescription = "Voltar",
                                tint = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(20.dp))

                EtapaIndicator(estado.etapa)

                Spacer(modifier = Modifier.height(28.dp))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    when (estado.etapa) {
                        1 -> EtapaNome(
                            nome = estado.nome,
                            onNomeChange = viewModel::setNome,
                            onProximo = viewModel::proximaEtapa
                        )
                        2 -> EtapaMetodo(
                            metodoSelecionado = estado.metodoSelecionado,
                            onMetodoSelect = viewModel::setMetodo,
                            onProximo = {
                                viewModel.gerarAtributos()
                                viewModel.proximaEtapa()
                            },
                            onVoltar = viewModel::etapaAnterior
                        )
                        3 -> EtapaRaca(
                            racaSelecionada = estado.racaSelecionada,
                            racas = viewModel.getRacas(),
                            atributos = estado.atributos,
                            onRacaSelect = viewModel::setRaca,
                            onProximo = viewModel::proximaEtapa,
                            onVoltar = viewModel::etapaAnterior
                        )
                        4 -> EtapaClasse(
                            classeSelecionada = estado.classeSelecionada,
                            classes = viewModel.getClasses(),
                            onClasseSelect = viewModel::setClasse,
                            onCriar = viewModel::criarPersonagem,
                            onVoltar = viewModel::etapaAnterior
                        )
                        5 -> EtapaFicha(
                            personagem = estado.personagemCriado,
                            onSalvar = viewModel::salvarPersonagem,
                            onReiniciar = viewModel::reiniciar
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                LinearProgressIndicator(
                    progress = estado.etapa / 5f,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .padding(horizontal = 16.dp),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Etapa ${estado.etapa} de 5",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            estado.mensagemSucesso?.let { mensagem ->
                Snackbar(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(16.dp),
                    containerColor = if (mensagem.contains("Erro")) {
                        MaterialTheme.colorScheme.errorContainer
                    } else {
                        MaterialTheme.colorScheme.primaryContainer
                    },
                    contentColor = if (mensagem.contains("Erro")) {
                        MaterialTheme.colorScheme.onErrorContainer
                    } else {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    },
                    action = {
                        IconButton(onClick = viewModel::limparMensagem) {
                            Icon(
                                if (mensagem.contains("Erro")) Icons.Default.Close else Icons.Default.Check,
                                contentDescription = "Fechar",
                                tint = if (mensagem.contains("Erro")) {
                                    MaterialTheme.colorScheme.onErrorContainer
                                } else {
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                }
                            )
                        }
                    }
                ) {
                    Text(
                        text = mensagem,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}