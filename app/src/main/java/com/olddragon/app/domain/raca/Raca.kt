package com.olddragon.app.domain.raca

import com.olddragon.app.domain.model.AtributosPersonagem

abstract class RacaBase {
    abstract val designacao: String
    abstract val deslocamento: Int
    abstract val visaoEscura: Int
    abstract val alinhamentosPermitidos: List<String>
    abstract val bonusAtributos: Map<String, Int>

    abstract fun obterTalentosRaciais(): List<String>

    fun aplicarBonusRaciais(estatisticas: AtributosPersonagem): AtributosPersonagem {
        return estatisticas.aplicarModificadoresRaciais(bonusAtributos)
    }
}

class Humano : RacaBase() {
    override val designacao = "Humano"
    override val deslocamento = 9
    override val visaoEscura = 0
    override val alinhamentosPermitidos = listOf("Ordem", "Neutralidade", "Caos")
    override val bonusAtributos = emptyMap<String, Int>()

    override fun obterTalentosRaciais() = listOf(
        "Aprendizado: +10% de experiência recebida",
        "Adaptabilidade: +1 em uma Jogada de Proteção à escolha"
    )
}

class Elfo : RacaBase() {
    override val designacao = "Elfo"
    override val deslocamento = 9
    override val visaoEscura = 18
    override val alinhamentosPermitidos = listOf("Neutralidade", "Caos")
    override val bonusAtributos = mapOf("destreza" to 1, "constituicao" to -1)

    override fun obterTalentosRaciais() = listOf(
        "Percepção Natural: detecta portas secretas",
        "Graciosos: +1 em testes de JPD",
        "Arma Racial: +1 nos danos com arcos",
        "Imunidades: imune a sono mágico e paralisia de Ghoul"
    )
}

class Anao : RacaBase() {
    override val designacao = "Anão"
    override val deslocamento = 6
    override val visaoEscura = 18
    override val alinhamentosPermitidos = listOf("Ordem", "Neutralidade")
    override val bonusAtributos = mapOf("constituicao" to 1, "carisma" to -1)

    override fun obterTalentosRaciais() = listOf(
        "Mineradores: detecta anomalias em pedras",
        "Vigoroso: +1 em testes de JPC",
        "Inimigos Naturais: ataques fáceis contra Orcs, Ogros e Hobgoblins"
    )
}

class Halfling : RacaBase() {
    override val designacao = "Halfling"
    override val deslocamento = 6
    override val visaoEscura = 0
    override val alinhamentosPermitidos = listOf("Ordem", "Neutralidade")
    override val bonusAtributos = mapOf("destreza" to 1, "forca" to -1)

    override fun obterTalentosRaciais() = listOf(
        "Furtivos: chance aprimorada de esconder-se",
        "Destemidos: +1 em testes de JPS",
        "Bons de Mira: ataques fáceis com armas de arremesso",
        "Pequenos: ataques difíceis para criaturas grandes ou maiores"
    )
}
