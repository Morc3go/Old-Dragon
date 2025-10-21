package com.olddragon.app.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.olddragon.app.domain.model.Personagem

@Composable
fun EtapaFicha(
    personagem: Personagem?,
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
                style = MaterialTheme.typography.headlineLarge
            )
            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = p.nome,
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text(
                        text = "${p.raca.designacao} ${p.classe.nome}",
                        style = MaterialTheme.typography.titleLarge
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))

                    Text(
                        text = "ATRIBUTOS",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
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

                    HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))

                    Text(
                        text = "INFORMAÇÕES",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Pontos de Vida: ${p.pontosVida}")
                    Text(text = "Classe de Armadura: ${p.classeArmadura}")
                    Text(text = "Ataque Base: +${p.bonusAtaque}")
                    Text(text = "Movimento: ${p.raca.deslocamento}m")

                    if (!p.verificarValidade()) {
                        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.errorContainer
                            )
                        ) {
                            Text(
                                text = "AVISO: Personagem não atende aos requisitos!",
                                modifier = Modifier.padding(12.dp),
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onSalvar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Salvar")
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = onReiniciar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Novo Personagem")
            }
        }
    }
}