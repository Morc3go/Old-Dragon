package com.olddragon.app.presentation.components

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
import com.olddragon.app.domain.classe.ClassePersonagem
import com.olddragon.app.domain.model.AtributosPersonagem

@Composable
fun EtapaClasse(
    classeSelecionada: Int,
    classes: List<ClassePersonagem>,
    atributosComRaca: AtributosPersonagem?,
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
            val atende = atributosComRaca?.let { classe.atendeRequisitos(it) } ?: true
            CardClasse(
                classe = classe,
                selecionada = classeSelecionada == indice,
                atendeRequisitos = atende,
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
    atendeRequisitos: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = if (selecionada)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = classe.nome,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = if (atendeRequisitos) "Requisito OK (${classe.requisitoDescricao})" else "Requer ${classe.requisitoDescricao}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = if (atendeRequisitos)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(text = "Dado de Vida: ${classe.dadoVida}  |  Atributo Chave: ${classe.atributoPrincipal}")

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Habilidades de Classe:",
                style = MaterialTheme.typography.labelMedium
            )

            classe.obterHabilidadesEspeciais().forEach { habilidade ->
                Text(
                    text = "  • $habilidade",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
