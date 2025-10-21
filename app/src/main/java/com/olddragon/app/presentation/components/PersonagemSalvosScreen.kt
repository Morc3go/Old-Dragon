package com.olddragon.app.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.olddragon.app.data.entity.PersonagemEntity

@Composable
fun PersonagensSalvosScreen(
    personagens: List<PersonagemEntity>,
    onDeletar: (PersonagemEntity) -> Unit,
    onPersonagemClicado: (PersonagemEntity) -> Unit  // Adicione este parâmetro
) {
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
                    text = "Nenhum personagem salvo",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(personagens) { personagem ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onPersonagemClicado(personagem) },  // Adicione este clickable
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
                                Text(text = "${personagem.racaNome} ${personagem.classeNome}")
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "PV: ${personagem.pontosVida} | CA: ${personagem.classeArmadura} | ATQ: +${personagem.baseAtaque}"
                                )
                            }
                            IconButton(onClick = { onDeletar(personagem) }) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Excluir"
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}