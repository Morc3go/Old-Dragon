package com.olddragon.app.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EtapaIndicator(etapaAtual: Int) {
    val totalEtapas = 5
    val nomesEtapas = listOf("Identificação", "Sistema", "Raça", "Classe", "Finalização")

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        for (numeroEtapa in 1..totalEtapas) {
            IndicadorEtapaIndividual(
                numero = numeroEtapa,
                nome = nomesEtapas[numeroEtapa - 1],
                ativa = numeroEtapa <= etapaAtual
            )
        }
    }
}

@Composable
private fun IndicadorEtapaIndividual(
    numero: Int,
    nome: String,
    ativa: Boolean
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            shape = MaterialTheme.shapes.small,
            color = if (ativa)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier.size(40.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = numero.toString(),
                    color = if (ativa)
                        MaterialTheme.colorScheme.onPrimary
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = nome,
            style = MaterialTheme.typography.labelSmall
        )
    }
}