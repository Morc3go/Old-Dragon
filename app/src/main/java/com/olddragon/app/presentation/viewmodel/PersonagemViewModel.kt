package com.olddragon.app.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.olddragon.app.data.database.AppDatabase
import com.olddragon.app.data.entity.PersonagemEntity
import com.olddragon.app.data.repository.PersonagemRepository
import com.olddragon.app.domain.classe.*
import com.olddragon.app.domain.distribuicao.*
import com.olddragon.app.domain.model.*
import com.olddragon.app.domain.raca.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class PersonagemState(
    val nome: String = "",
    val metodoSelecionado: Int = 0,
    val racaSelecionada: Int = 0,
    val classeSelecionada: Int = 0,
    val atributos: AtributosPersonagem? = null,
    val atributoSelecionadoTroca: String? = null,
    val personagemCriado: Personagem? = null,
    val personagemSalvo: Boolean = false,
    val etapa: Int = 1,
    val personagensSalvos: List<PersonagemEntity> = emptyList(),
    val mensagemSucesso: String? = null
)

class PersonagemViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: PersonagemRepository
    private val _state = MutableStateFlow(PersonagemState())
    val state: StateFlow<PersonagemState> = _state.asStateFlow()

    private val metodos: List<SistemaAtributos> = listOf(
        SistemaTradicional(),
        SistemaHeroico(),
        SistemaDistribuivel()
    )
    private val racas: List<RacaBase> = listOf(Humano(), Elfo(), Anao(), Halfling())
    private val classes: List<ClassePersonagem> = listOf(Guerreiro(), Clerigo(), Mago(), Ladrao())

    init {
        val dao = AppDatabase.getDatabase(application).personagemDao()
        repository = PersonagemRepository(dao)

        viewModelScope.launch {
            repository.todosPersonagens.collect { personagens ->
                _state.update { it.copy(personagensSalvos = personagens) }
            }
        }
    }

    fun setNome(nome: String) {
        _state.update { it.copy(nome = nome) }
    }

    fun setMetodo(indice: Int) {
        _state.update {
            it.copy(
                metodoSelecionado = indice,
                atributoSelecionadoTroca = null
            )
        }
    }

    fun setRaca(indice: Int) {
        _state.update { it.copy(racaSelecionada = indice) }
    }

    fun setClasse(indice: Int) {
        _state.update { it.copy(classeSelecionada = indice) }
    }

    fun gerarAtributos() {
        val metodo = metodos[_state.value.metodoSelecionado]
        val atributos = metodo.criarAtributos()
        _state.update {
            it.copy(
                atributos = atributos,
                atributoSelecionadoTroca = null,
                personagemSalvo = false
            )
        }
    }

    fun selecionarAtributoParaTroca(chave: String) {
        val estadoAtual = _state.value
        if (estadoAtual.metodoSelecionado != 2) return
        val atributosAtuais = estadoAtual.atributos ?: return

        val selecionadoAnterior = estadoAtual.atributoSelecionadoTroca
        if (selecionadoAnterior == null) {
            _state.update { it.copy(atributoSelecionadoTroca = chave) }
        } else if (selecionadoAnterior == chave) {
            _state.update { it.copy(atributoSelecionadoTroca = null) }
        } else {
            val novosAtributos = atributosAtuais.trocarAtributos(selecionadoAnterior, chave)
            _state.update {
                it.copy(
                    atributos = novosAtributos,
                    atributoSelecionadoTroca = null
                )
            }
        }
    }

    fun obterAtributosComRacaAtual(): AtributosPersonagem? {
        val estadoAtual = _state.value
        val base = estadoAtual.atributos ?: return null
        return racas[estadoAtual.racaSelecionada].aplicarBonusRaciais(base)
    }

    fun criarPersonagem() {
        val estadoAtual = _state.value
        val atributosBase = estadoAtual.atributos ?: return

        val racaSelecionada = racas[estadoAtual.racaSelecionada]
        val atributosFinais = racaSelecionada.aplicarBonusRaciais(atributosBase)

        val personagem = Personagem(
            nome = estadoAtual.nome.trim().ifEmpty { "Aventureiro" },
            raca = racaSelecionada,
            classe = classes[estadoAtual.classeSelecionada],
            atributos = atributosFinais
        )

        _state.update {
            it.copy(
                personagemCriado = personagem,
                personagemSalvo = false,
                etapa = 5
            )
        }
    }

    fun salvarPersonagem() {
        val estadoAtual = _state.value
        val personagem = estadoAtual.personagemCriado ?: return
        if (estadoAtual.personagemSalvo) return

        viewModelScope.launch {
            try {
                repository.armazenarPersonagem(personagem)
                _state.update {
                    it.copy(
                        personagemSalvo = true,
                        mensagemSucesso = "Personagem salvo com sucesso!"
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(mensagemSucesso = "Erro ao salvar: ${e.message}")
                }
            }
        }
    }

    fun deletarPersonagem(personagem: PersonagemEntity) {
        viewModelScope.launch {
            try {
                repository.removerPersonagem(personagem)
                _state.update {
                    it.copy(mensagemSucesso = "Personagem excluído!")
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(mensagemSucesso = "Erro ao excluir: ${e.message}")
                }
            }
        }
    }

    fun limparMensagem() {
        _state.update { it.copy(mensagemSucesso = null) }
    }

    fun proximaEtapa() {
        if (_state.value.etapa < 5) {
            _state.update {
                it.copy(
                    etapa = it.etapa + 1,
                    atributoSelecionadoTroca = null
                )
            }
        }
    }

    fun etapaAnterior() {
        if (_state.value.etapa > 1) {
            _state.update {
                it.copy(
                    etapa = it.etapa - 1,
                    atributoSelecionadoTroca = null
                )
            }
        }
    }

    fun reiniciar() {
        _state.update {
            it.copy(
                nome = "",
                metodoSelecionado = 0,
                racaSelecionada = 0,
                classeSelecionada = 0,
                atributos = null,
                atributoSelecionadoTroca = null,
                personagemCriado = null,
                personagemSalvo = false,
                etapa = 1
            )
        }
    }

    fun getMetodos(): List<SistemaAtributos> = metodos
    fun getRacas(): List<RacaBase> = racas
    fun getClasses(): List<ClassePersonagem> = classes
}
