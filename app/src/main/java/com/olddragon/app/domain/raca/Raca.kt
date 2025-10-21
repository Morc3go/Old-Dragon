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
        estatisticas.aplicarModificadoresRaciais(bonusAtributos)
        return estatisticas
    }
}

class Humano : RacaBase() {
    override val designacao = "Humano"
    override val deslocamento = 9
    override val visaoEscura = 0
    override val alinhamentosPermitidos = listOf("Ordem", "Neutral", "Caos")
    override val bonusAtributos = emptyMap<String, Int>()

    override fun obterTalentosRaciais() = listOf(
        "Versatilidade: +10% de experiência",
        "Flexibilidade: +1 ponto de habilidade",
        "Adaptabilidade: ajuste em um atributo"
    )
}

class Elfo : RacaBase() {
    override val designacao = "Elfo"
    override val deslocamento = 9
    override val visaoEscura = 18
    override val alinhamentosPermitidos = listOf("Ordem", "Caos")
    override val bonusAtributos = mapOf("destreza" to 1, "constituicao" to -1)

    override fun obterTalentosRaciais() = listOf(
        "Percepção Aguçada para passagens ocultas",
        "Defesa Mágica: +2 contra feitiços",
        "Especialização com arcos: +1 de acerto"
    )
}

class Anao : RacaBase() {
    override val designacao = "Anão"
    override val deslocamento = 6
    override val visaoEscura = 18
    override val alinhamentosPermitidos = listOf("Ordem", "Neutral")
    override val bonusAtributos = mapOf("constituicao" to 1, "carisma" to -1)

    override fun obterTalentosRaciais() = listOf(
        "Conhecimento de estruturas de pedra",
        "Resiliência Mágica: +4 contra magias",
        "Robustez: +4 contra toxinas e venenos"
    )
}

class Halfling : RacaBase() {
    override val designacao = "Halfling"
    override val deslocamento = 6
    override val visaoEscura = 0
    override val alinhamentosPermitidos = listOf("Ordem", "Neutral")
    override val bonusAtributos = mapOf("destreza" to 1, "forca" to -1)

    override fun obterTalentosRaciais() = listOf(
        "Habilidade natural para movimentos furtivos",
        "Precisão com armas de arremesso: +1",
        "Resistência inata a magias: +4"
    )
}