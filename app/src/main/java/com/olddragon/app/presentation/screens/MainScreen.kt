package com.olddragon.app.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.outlined.Create
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.olddragon.app.data.entity.PersonagemEntity
import com.olddragon.app.presentation.components.PersonagemDetalhesScreen
import com.olddragon.app.presentation.components.PersonagensSalvosScreen
import com.olddragon.app.presentation.viewmodel.PersonagemViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: PersonagemViewModel) {
    var abaAtual by remember { mutableStateOf(0) }
    var personagemSelecionado by remember { mutableStateOf<PersonagemEntity?>(null) }
    val estado by viewModel.state.collectAsState()

    val selecionado = personagemSelecionado
    if (selecionado != null) {
        PersonagemDetalhesScreen(
            personagem = selecionado,
            onVoltar = { personagemSelecionado = null }
        )
    } else {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = if (abaAtual == 0) "Old Dragon · Criar Ficha" else "Old Dragon · Fichas Salvas",
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    },
                    navigationIcon = {
                        if (abaAtual == 0 && estado.etapa > 1) {
                            IconButton(onClick = viewModel::etapaAnterior) {
                                Icon(
                                    imageVector = Icons.Default.ArrowBack,
                                    contentDescription = "Voltar etapa",
                                    tint = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                )
            },
            bottomBar = {
                BarraNavegacaoPrincipal(
                    abaSelecionada = abaAtual,
                    quantidadePersonagens = estado.personagensSalvos.size,
                    onAbaMudar = { novaAba -> abaAtual = novaAba }
                )
            }
        ) { espacamento ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(espacamento)
            ) {
                when (abaAtual) {
                    0 -> CriacaoPersonagemScreen(viewModel)
                    1 -> PersonagensSalvosScreen(
                        personagens = estado.personagensSalvos,
                        onDeletar = viewModel::deletarPersonagem,
                        onPersonagemClicado = { personagem ->
                            personagemSelecionado = personagem
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BarraNavegacaoPrincipal(
    abaSelecionada: Int,
    quantidadePersonagens: Int,
    onAbaMudar: (Int) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surfaceVariant,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
    ) {
        NavigationBarItem(
            selected = abaSelecionada == 0,
            onClick = { onAbaMudar(0) },
            icon = {
                Icon(
                    imageVector = if (abaSelecionada == 0) Icons.Filled.Create else Icons.Outlined.Create,
                    contentDescription = "Criar Personagem"
                )
            },
            label = {
                Text(
                    "Novo Personagem",
                    fontWeight = if (abaSelecionada == 0) FontWeight.Bold else FontWeight.Normal
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            )
        )
        NavigationBarItem(
            selected = abaSelecionada == 1,
            onClick = { onAbaMudar(1) },
            icon = {
                BadgedBox(
                    badge = {
                        if (quantidadePersonagens > 0) {
                            Badge {
                                Text(
                                    quantidadePersonagens.toString(),
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                        }
                    }
                ) {
                    Icon(
                        imageVector = if (abaSelecionada == 1) Icons.Filled.Folder else Icons.Outlined.Folder,
                        contentDescription = "Personagens Salvos"
                    )
                }
            },
            label = {
                Text(
                    "Meus Personagens",
                    fontWeight = if (abaSelecionada == 1) FontWeight.Bold else FontWeight.Normal
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            )
        )
    }
}
