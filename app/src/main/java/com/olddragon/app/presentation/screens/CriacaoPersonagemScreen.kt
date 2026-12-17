package com.olddragon.app.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.olddragon.app.presentation.components.*
import com.olddragon.app.presentation.viewmodel.PersonagemViewModel

@Composable
fun CriacaoPersonagemScreen(viewModel: PersonagemViewModel) {
    val estado by viewModel.state.collectAsState()
    val atributosComRaca = remember(estado.atributos, estado.racaSelecionada) {
        viewModel.obterAtributosComRacaAtual()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            EtapaIndicator(estado.etapa)

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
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
                        metodos = viewModel.getMetodos(),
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
                        atributosBase = estado.atributos,
                        atributosComRaca = atributosComRaca,
                        permitirDistribuicaoLivre = estado.metodoSelecionado == 2,
                        atributoSelecionadoTroca = estado.atributoSelecionadoTroca,
                        onSelecionarAtributoTroca = viewModel::selecionarAtributoParaTroca,
                        onRerolar = viewModel::gerarAtributos,
                        onRacaSelect = viewModel::setRaca,
                        onProximo = viewModel::proximaEtapa,
                        onVoltar = viewModel::etapaAnterior
                    )
                    4 -> EtapaClasse(
                        classeSelecionada = estado.classeSelecionada,
                        classes = viewModel.getClasses(),
                        atributosComRaca = atributosComRaca,
                        onClasseSelect = viewModel::setClasse,
                        onCriar = viewModel::criarPersonagem,
                        onVoltar = viewModel::etapaAnterior
                    )
                    5 -> EtapaFicha(
                        personagem = estado.personagemCriado,
                        personagemSalvo = estado.personagemSalvo,
                        onSalvar = viewModel::salvarPersonagem,
                        onReiniciar = viewModel::reiniciar
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = { estado.etapa / 5f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .padding(horizontal = 16.dp),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Etapa ${estado.etapa} de 5",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        estado.mensagemSucesso?.let { mensagem ->
            val erro = mensagem.contains("Erro")
            Snackbar(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp),
                containerColor = if (erro) {
                    MaterialTheme.colorScheme.errorContainer
                } else {
                    MaterialTheme.colorScheme.primaryContainer
                },
                contentColor = if (erro) {
                    MaterialTheme.colorScheme.onErrorContainer
                } else {
                    MaterialTheme.colorScheme.onPrimaryContainer
                },
                action = {
                    IconButton(onClick = viewModel::limparMensagem) {
                        Icon(
                            imageVector = if (erro) Icons.Default.Close else Icons.Default.Check,
                            contentDescription = "Fechar",
                            tint = if (erro) {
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
