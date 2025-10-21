package com.olddragon.app.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.olddragon.app.domain.raca.RacaBase
import com.olddragon.app.domain.model.AtributosPersonagem

@Composable
fun EtapaRaca(
    racaSelecionada: Int,
    racas: List<RacaBase>,
    atributos: AtributosPersonagem?,
    onRacaSelect: (Int) -> Unit,
    onProximo: () -> Unit,
    onVoltar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Escolha sua Raça",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        atributos?.let { atributosPersonagem ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Atributos Gerados:",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(text = "FOR: ${atributosPersonagem.forca.valor}")
                            Text(text = "DES: ${atributosPersonagem.destreza.valor}")
                            Text(text = "CON: ${atributosPersonagem.constituicao.valor}")
                        }
                        Column {
                            Text(text = "INT: ${atributosPersonagem.inteligencia.valor}")
                            Text(text = "SAB: ${atributosPersonagem.sabedoria.valor}")
                            Text(text = "CAR: ${atributosPersonagem.carisma.valor}")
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
                    .padding(vertical = 8.dp)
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
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Movimento: ${raca.deslocamento}m")
                    Text(text = "Infravisão: ${if (raca.visaoEscura > 0) "${raca.visaoEscura}m" else "Não"}")

                    if (raca.bonusAtributos.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Modificadores:",
                            style = MaterialTheme.typography.labelMedium
                        )
                        raca.bonusAtributos.forEach { (attr, mod) ->
                            Text(text = "  ${attr}: ${if (mod >= 0) "+" else ""}$mod")
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Habilidades:",
                        style = MaterialTheme.typography.labelMedium
                    )
                    raca.obterTalentosRaciais().take(3).forEach {
                        Text(
                            text = "  • $it",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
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