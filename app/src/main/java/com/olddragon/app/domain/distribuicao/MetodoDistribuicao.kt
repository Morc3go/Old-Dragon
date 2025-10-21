package com.olddragon.app.domain.distribuicao

import com.olddragon.app.domain.model.Atributo
import com.olddragon.app.domain.model.AtributosPersonagem
import kotlin.random.Random

interface SistemaAtributos {
    fun criarAtributos(): AtributosPersonagem
    val titulo: String
    val explicacao: String
}

class SistemaTradicional : SistemaAtributos {
    override val titulo = "Tradicional"
    override val explicacao = "Rola 3 dados de 6 lados em ordem fixa"

    override fun criarAtributos() = AtributosPersonagem(
        forca = Atributo(rolarTresDados()),
        destreza = Atributo(rolarTresDados()),
        constituicao = Atributo(rolarTresDados()),
        inteligencia = Atributo(rolarTresDados()),
        sabedoria = Atributo(rolarTresDados()),
        carisma = Atributo(rolarTresDados())
    )

    private fun rolarTresDados() = (1..3).sumOf { Random.nextInt(1, 7) }
}

class SistemaHeroico : SistemaAtributos {
    override val titulo = "Heroico"
    override val explicacao = "Rola 4 dados de 6 lados e remove o menor"

    override fun criarAtributos(): AtributosPersonagem {
        val atributosGerados = List(6) { rolarQuatroDados() }.sortedDescending()
        return AtributosPersonagem(
            forca = Atributo(atributosGerados[3]),
            destreza = Atributo(atributosGerados[2]),
            constituicao = Atributo(atributosGerados[1]),
            inteligencia = Atributo(atributosGerados[0]),
            sabedoria = Atributo(atributosGerados[4]),
            carisma = Atributo(atributosGerados[5])
        )
    }

    private fun rolarQuatroDados(): Int {
        val resultados = (1..4).map { Random.nextInt(1, 7) }.sorted()
        return resultados.subList(1, 4).sum()
    }
}

class SistemaDistribuivel : SistemaAtributos {
    override val titulo = "Distribuível"
    override val explicacao = "Rola 3 dados de 6 lados seis vezes para distribuir"

    override fun criarAtributos(): AtributosPersonagem {
        val valoresAtributos = List(6) { rolarTresDados() }
        return AtributosPersonagem(
            forca = Atributo(valoresAtributos[0]),
            destreza = Atributo(valoresAtributos[1]),
            constituicao = Atributo(valoresAtributos[2]),
            inteligencia = Atributo(valoresAtributos[3]),
            sabedoria = Atributo(valoresAtributos[4]),
            carisma = Atributo(valoresAtributos[5])
        )
    }

    private fun rolarTresDados() = (1..3).sumOf { Random.nextInt(1, 7) }
}