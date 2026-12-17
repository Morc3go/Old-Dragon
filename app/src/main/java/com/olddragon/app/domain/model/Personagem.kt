package com.olddragon.app.domain.model

import com.olddragon.app.domain.classe.ClassePersonagem
import com.olddragon.app.domain.raca.RacaBase

data class Personagem(
    val nome: String,
    val raca: RacaBase,
    val classe: ClassePersonagem,
    val atributos: AtributosPersonagem
) {
    val pontosVida: Int = classe.calcularPontosVidaIniciais(atributos.constituicao.modificador)
    val classeArmadura: Int = 10 + atributos.destreza.modificador
    val bonusAtaque: Int = classe.baseAtaque + when (classe.atributoPrincipal) {
        "Força" -> atributos.forca.modificador
        "Destreza" -> atributos.destreza.modificador
        else -> 0
    }

    fun verificarValidade(): Boolean = classe.atendeRequisitos(atributos)
}
