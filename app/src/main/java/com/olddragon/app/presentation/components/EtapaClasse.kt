package com.olddragon.app.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.olddragon.app.domain.classe.ClassePersonagem

@Composable
fun EtapaClasse(
    classeSelecionada: Int,
    classes: List<ClassePersonagem>,
    onClasseSelect: (Int) -> Unit,
    onCriar: () -> Unit,
    onVoltar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Selecione sua Classe",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        classes.forEachIndexed { indice, classe ->
            CardClasse(
                classe = classe,
                selecionada = classeSelecionada == indice,
                onClick = { onClasseSelect(indice) }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedButton(onClick = onVoltar) {
                Text(text = "Anterior")
            }
            Button(onClick = onCriar) {
                Text(text = "Finalizar Criação")
            }
        }
    }
}

@Composable
private fun CardClasse(
    classe: ClassePersonagem,
    selecionada: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = if (selecionada)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = classe.nome,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Dado de Vida: d${classe.dadoVida}")
            Text(text = "Atributo Chave: ${classe.atributoPrincipal}")

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Habilidades Iniciais:",
                style = MaterialTheme.typography.labelMedium
            )

            classe.obterHabilidadesEspeciais().take(3).forEach { habilidade ->
                Text(
                    text = "  • $habilidade",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}