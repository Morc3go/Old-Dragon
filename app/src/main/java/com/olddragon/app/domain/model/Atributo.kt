package com.olddragon.app.domain.model

fun formatarModificador(valor: Int): String = if (valor >= 0) "+$valor" else "$valor"

data class Atributo(
    val valor: Int
) {
    val modificador: Int
        get() = when (valor) {
            in 3..8 -> -1
            in 9..12 -> 0
            in 13..15 -> 1
            in 16..17 -> 2
            18 -> 3
            else -> if (valor < 3) -2 else 3
        }

    override fun toString(): String = "$valor (${formatarModificador(modificador)})"
}
