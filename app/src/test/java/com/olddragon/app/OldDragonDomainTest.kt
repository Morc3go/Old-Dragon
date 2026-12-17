package com.olddragon.app

import com.olddragon.app.domain.classe.Guerreiro
import com.olddragon.app.domain.classe.Mago
import com.olddragon.app.domain.distribuicao.SistemaDistribuivel
import com.olddragon.app.domain.distribuicao.SistemaHeroico
import com.olddragon.app.domain.distribuicao.SistemaTradicional
import com.olddragon.app.domain.model.Atributo
import com.olddragon.app.domain.model.AtributosPersonagem
import com.olddragon.app.domain.model.Personagem
import com.olddragon.app.domain.model.formatarModificador
import com.olddragon.app.domain.raca.Elfo
import com.olddragon.app.domain.raca.Humano
import org.junit.Assert.*
import org.junit.Test

class OldDragonDomainTest {

    @Test
    fun modificadoresDeAtributoSeguemTabelaOldDragon() {
        assertEquals(-1, Atributo(3).modificador)
        assertEquals(-1, Atributo(8).modificador)
        assertEquals(0, Atributo(9).modificador)
        assertEquals(0, Atributo(12).modificador)
        assertEquals(1, Atributo(13).modificador)
        assertEquals(2, Atributo(16).modificador)
        assertEquals(3, Atributo(18).modificador)
        assertEquals("+2", formatarModificador(2))
        assertEquals("-1", formatarModificador(-1))
    }

    @Test
    fun bonusRaciaisNaoMutamAtributosOriginais() {
        val base = AtributosPersonagem(
            forca = Atributo(12),
            destreza = Atributo(14),
            constituicao = Atributo(12),
            inteligencia = Atributo(10),
            sabedoria = Atributo(10),
            carisma = Atributo(10)
        )
        val elfo = Elfo()
        val aplicadosUmaVez = elfo.aplicarBonusRaciais(base)
        val aplicadosNovamente = elfo.aplicarBonusRaciais(base)

        assertEquals(14, base.destreza.valor)
        assertEquals(15, aplicadosUmaVez.destreza.valor)
        assertEquals(11, aplicadosUmaVez.constituicao.valor)
        assertEquals(aplicadosUmaVez, aplicadosNovamente)
    }

    @Test
    fun trocaDeAtributosNoSistemaDistribuivelPermutaValores() {
        val base = AtributosPersonagem(
            forca = Atributo(8),
            destreza = Atributo(16),
            constituicao = Atributo(12),
            inteligencia = Atributo(10),
            sabedoria = Atributo(11),
            carisma = Atributo(9)
        )
        val trocado = base.trocarAtributos("forca", "destreza")

        assertEquals(16, trocado.forca.valor)
        assertEquals(8, trocado.destreza.valor)
        assertEquals(12, trocado.constituicao.valor)
    }

    @Test
    fun calculosDeFichaRespeitamClasseERaca() {
        val atributos = AtributosPersonagem(
            forca = Atributo(16),       // +2
            destreza = Atributo(14),    // +1
            constituicao = Atributo(13),// +1
            inteligencia = Atributo(8), // -1
            sabedoria = Atributo(10),
            carisma = Atributo(10)
        )
        val guerreiro = Personagem("Thorin", Humano(), Guerreiro(), atributos)
        assertEquals(11, guerreiro.pontosVida) // d10 (10) + CON (+1)
        assertEquals(11, guerreiro.classeArmadura) // 10 + DES (+1)
        assertEquals(3, guerreiro.bonusAtaque) // base 1 + FOR (+2)
        assertTrue(guerreiro.verificarValidade())

        val magoInvalido = Personagem("Merlin", Humano(), Mago(), atributos)
        assertFalse(magoInvalido.verificarValidade()) // INT 8 < 9
    }

    @Test
    fun sistemasDeRolagemGeramValoresEntre3e18() {
        val sistemas = listOf(SistemaTradicional(), SistemaHeroico(), SistemaDistribuivel())
        repeat(20) {
            sistemas.forEach { sistema ->
                val attr = sistema.criarAtributos()
                listOf(
                    attr.forca.valor,
                    attr.destreza.valor,
                    attr.constituicao.valor,
                    attr.inteligencia.valor,
                    attr.sabedoria.valor,
                    attr.carisma.valor
                ).forEach { valor ->
                    assertTrue("Valor fora do intervalo 3..18: $valor", valor in 3..18)
                }
            }
        }
    }
}
