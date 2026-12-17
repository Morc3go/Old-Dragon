package com.olddragon.app.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.olddragon.app.data.entity.PersonagemEntity
import com.olddragon.app.domain.model.formatarModificador

@Composable
fun PersonagensSalvosScreen(
    personagens: List<PersonagemEntity>,
    onDeletar: (PersonagemEntity) -> Unit,
    onPersonagemClicado: (PersonagemEntity) -> Unit
) {
    var personagemParaExcluir by remember { mutableStateOf<PersonagemEntity?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Personagens Salvos",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (personagens.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Nenhum personagem salvo ainda.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(personagens, key = { it.id }) { personagem ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onPersonagemClicado(personagem) },
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = personagem.nome,
                                    style = MaterialTheme.typography.titleLarge
                                )
                                Text(text = "${personagem.racaNome} · ${personagem.classeNome}")
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "PV: ${personagem.pontosVida} | CA: ${personagem.classeArmadura} | ATQ: ${formatarModificador(personagem.baseAtaque)}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                            IconButton(onClick = { personagemParaExcluir = personagem }) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Excluir personagem"
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    personagemParaExcluir?.let { alvo ->
        AlertDialog(
            onDismissRequest = { personagemParaExcluir = null },
            title = { Text("Excluir personagem") },
            text = { Text("Tem certeza que deseja excluir \"${alvo.nome}\"?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeletar(alvo)
                        personagemParaExcluir = null
                    }
                ) {
                    Text("Excluir", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { personagemParaExcluir = null }) {
                    Text("Cancelar")
                }
            }
        )
    }
}
