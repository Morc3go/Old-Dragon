package com.olddragon.app.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EtapaMetodo(
    metodoSelecionado: Int,
    onMetodoSelect: (Int) -> Unit,
    onProximo: () -> Unit,
    onVoltar: () -> Unit
) {
    val opcoesMetodos = listOf(
        "Sistema Tradicional" to "Rola 3 dados de 6 lados em ordem fixa",
        "Sistema Heroico" to "Rola 4 dados de 6 lados e remove o menor",
        "Sistema Livre" to "Rola 3 dados de 6 lados e distribui como quiser"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Escolha o Sistema de Atributos",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        opcoesMetodos.forEachIndexed { indice, (titulo, descricao) ->
            CardMetodo(
                titulo = titulo,
                descricao = descricao,
                selecionado = metodoSelecionado == indice,
                onClick = { onMetodoSelect(indice) }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedButton(onClick = onVoltar) {
                Text(text = "Retornar")
            }
            Button(onClick = onProximo) {
                Text(text = "Criar Atributos")
            }
        }
    }
}

@Composable
private fun CardMetodo(
    titulo: String,
    descricao: String,
    selecionado: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = if (selecionado)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = titulo,
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = descricao,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}