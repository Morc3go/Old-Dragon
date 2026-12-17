package com.olddragon.app.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.olddragon.app.domain.model.AtributosPersonagem
import com.olddragon.app.domain.model.formatarModificador
import com.olddragon.app.domain.raca.RacaBase

@Composable
fun EtapaRaca(
    racaSelecionada: Int,
    racas: List<RacaBase>,
    atributosBase: AtributosPersonagem?,
    atributosComRaca: AtributosPersonagem?,
    permitirDistribuicaoLivre: Boolean,
    atributoSelecionadoTroca: String?,
    onSelecionarAtributoTroca: (String) -> Unit,
    onRerolar: () -> Unit,
    onRacaSelect: (Int) -> Unit,
    onProximo: () -> Unit,
    onVoltar: () -> Unit
) {
    val nomesExibicao = listOf(
        "forca" to "FOR",
        "destreza" to "DES",
        "constituicao" to "CON",
        "inteligencia" to "INT",
        "sabedoria" to "SAB",
        "carisma" to "CAR"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Atributos e Raça",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (atributosBase != null && atributosComRaca != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Atributos (com bônus racial)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        TextButton(onClick = onRerolar) {
                            Text("Rolar de novo")
                        }
                    }

                    if (permitirDistribuicaoLivre) {
                        Text(
                            text = if (atributoSelecionadoTroca == null)
                                "Sistema Distribuível: toque em um atributo e depois em outro para trocar seus valores."
                            else
                                "Selecione o segundo atributo para concluir a troca.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    val linhas = nomesExibicao.chunked(2)
                    linhas.forEach { par ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            par.forEach { (chave, sigla) ->
                                val selecionado = atributoSelecionadoTroca == chave
                                val valorFinal = atributosComRaca.obterPorChave(chave)
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(vertical = 4.dp)
                                        .then(
                                            if (permitirDistribuicaoLivre) {
                                                Modifier.clickable { onSelecionarAtributoTroca(chave) }
                                            } else {
                                                Modifier
                                            }
                                        ),
                                    shape = MaterialTheme.shapes.small,
                                    color = if (selecionado)
                                        MaterialTheme.colorScheme.primaryContainer
                                    else
                                        MaterialTheme.colorScheme.surface,
                                    border = if (selecionado)
                                        BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
                                    else
                                        null
                                ) {
                                    Text(
                                        text = "$sigla: $valorFinal",
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = if (selecionado) FontWeight.Bold else FontWeight.Normal
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        racas.forEachIndexed { index, raca ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clickable { onRacaSelect(index) },
                colors = CardDefaults.cardColors(
                    containerColor = if (racaSelecionada == index)
                        MaterialTheme.colorScheme.primaryContainer
                    else
                        MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = raca.designacao,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Movimento: ${raca.deslocamento}m  |  Infravisão: ${if (raca.visaoEscura > 0) "${raca.visaoEscura}m" else "Não"}")

                    if (raca.bonusAtributos.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        val textoMods = raca.bonusAtributos.entries.joinToString(", ") { (attr, mod) ->
                            "${attr.replaceFirstChar { it.uppercase() }} ${formatarModificador(mod)}"
                        }
                        Text(
                            text = "Modificadores raciais: $textoMods",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Talentos Raciais:",
                        style = MaterialTheme.typography.labelMedium
                    )
                    raca.obterTalentosRaciais().forEach { talento ->
                        Text(
                            text = "  • $talento",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedButton(onClick = onVoltar) {
                Text(text = "Voltar")
            }
            Button(onClick = onProximo) {
                Text(text = "Próximo")
            }
        }
    }
}
