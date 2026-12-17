package com.olddragon.app.domain.model

data class AtributosPersonagem(
    val forca: Atributo,
    val destreza: Atributo,
    val constituicao: Atributo,
    val inteligencia: Atributo,
    val sabedoria: Atributo,
    val carisma: Atributo
) {
    fun aplicarModificadoresRaciais(modificadores: Map<String, Int>): AtributosPersonagem {
        var resultado = this
        modificadores.forEach { (atributo, modificador) ->
            resultado = when (atributo) {
                "forca" -> resultado.copy(forca = Atributo((resultado.forca.valor + modificador).coerceIn(3, 18)))
                "destreza" -> resultado.copy(destreza = Atributo((resultado.destreza.valor + modificador).coerceIn(3, 18)))
                "constituicao" -> resultado.copy(constituicao = Atributo((resultado.constituicao.valor + modificador).coerceIn(3, 18)))
                "inteligencia" -> resultado.copy(inteligencia = Atributo((resultado.inteligencia.valor + modificador).coerceIn(3, 18)))
                "sabedoria" -> resultado.copy(sabedoria = Atributo((resultado.sabedoria.valor + modificador).coerceIn(3, 18)))
                "carisma" -> resultado.copy(carisma = Atributo((resultado.carisma.valor + modificador).coerceIn(3, 18)))
                else -> resultado
            }
        }
        return resultado
    }

    fun obterPorChave(chave: String): Atributo = when (chave) {
        "forca" -> forca
        "destreza" -> destreza
        "constituicao" -> constituicao
        "inteligencia" -> inteligencia
        "sabedoria" -> sabedoria
        "carisma" -> carisma
        else -> Atributo(10)
    }

    fun definirPorChave(chave: String, novoAtributo: Atributo): AtributosPersonagem = when (chave) {
        "forca" -> copy(forca = novoAtributo)
        "destreza" -> copy(destreza = novoAtributo)
        "constituicao" -> copy(constituicao = novoAtributo)
        "inteligencia" -> copy(inteligencia = novoAtributo)
        "sabedoria" -> copy(sabedoria = novoAtributo)
        "carisma" -> copy(carisma = novoAtributo)
        else -> this
    }

    fun trocarAtributos(chaveA: String, chaveB: String): AtributosPersonagem {
        if (chaveA == chaveB) return this
        val valorA = obterPorChave(chaveA)
        val valorB = obterPorChave(chaveB)
        return definirPorChave(chaveA, valorB).definirPorChave(chaveB, valorA)
    }
}
