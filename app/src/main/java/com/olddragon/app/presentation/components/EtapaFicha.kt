package com.olddragon.app.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.olddragon.app.domain.model.Personagem
import com.olddragon.app.domain.model.formatarModificador

@Composable
fun EtapaFicha(
    personagem: Personagem?,
    personagemSalvo: Boolean,
    onSalvar: () -> Unit,
    onReiniciar: () -> Unit
) {
    personagem?.let { p ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Ficha do Personagem",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = p.nome,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${p.raca.designacao} · ${p.classe.nome}",
                        style = MaterialTheme.typography.titleMedium
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                    Text(
                        text = "ATRIBUTOS",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(text = "FOR: ${p.atributos.forca}")
                            Text(text = "DES: ${p.atributos.destreza}")
                            Text(text = "CON: ${p.atributos.constituicao}")
                        }
                        Column {
                            Text(text = "INT: ${p.atributos.inteligencia}")
                            Text(text = "SAB: ${p.atributos.sabedoria}")
                            Text(text = "CAR: ${p.atributos.carisma}")
                        }
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                    Text(
                        text = "COMBATE E EXPLORAÇÃO",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Pontos de Vida (PV): ${p.pontosVida}")
                    Text(text = "Classe de Armadura (CA): ${p.classeArmadura}")
                    Text(text = "Bônus de Ataque (BA): ${formatarModificador(p.bonusAtaque)}")
                    Text(text = "Movimento: ${p.raca.deslocamento}m  |  Infravisão: ${if (p.raca.visaoEscura > 0) "${p.raca.visaoEscura}m" else "Não"}")

                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                    Text(
                        text = "JOGADAS DE PROTEÇÃO & EQUIPAMENTOS",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    val jps = p.classe.jogadasProtecao.entries.joinToString("  |  ") { "${it.key}: ${it.value}" }
                    Text(text = jps)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Armas: ${p.classe.armasPermitidas.joinToString(", ")}", style = MaterialTheme.typography.bodySmall)
                    Text(text = "Armaduras: ${p.classe.armadurasPermitidas.joinToString(", ")}", style = MaterialTheme.typography.bodySmall)

                    if (!p.verificarValidade()) {
                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.errorContainer
                            )
                        ) {
                            Text(
                                text = "Aviso: o personagem possui ${p.classe.atributoPrincipal} abaixo do requisito recomendado (${p.classe.requisitoDescricao}).",
                                modifier = Modifier.padding(12.dp),
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onSalvar,
                enabled = !personagemSalvo,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = if (personagemSalvo) "Ficha Salva" else "Salvar Ficha")
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = onReiniciar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Criar Novo Personagem")
            }
        }
    }
}
