package com.olddragon.app.domain.classe

import com.olddragon.app.domain.model.AtributosPersonagem

abstract class ClassePersonagem {
    abstract val nome: String
    abstract val dadoVida: String
    abstract val baseAtaque: Int
    abstract val atributoPrincipal: String
    abstract val requisitoDescricao: String
    abstract val armadurasPermitidas: List<String>
    abstract val armasPermitidas: List<String>
    abstract val jogadasProtecao: Map<String, Int>

    abstract fun obterHabilidadesEspeciais(): List<String>
    abstract fun atendeRequisitos(atributos: AtributosPersonagem): Boolean

    fun calcularPontosVidaIniciais(modificadorConstituicao: Int): Int {
        val dadoBase = when (dadoVida) {
            "d4" -> 4
            "d6" -> 6
            "d8" -> 8
            "d10" -> 10
            "d12" -> 12
            else -> 6
        }
        return (dadoBase + modificadorConstituicao).coerceAtLeast(1)
    }
}

class Guerreiro : ClassePersonagem() {
    override val nome = "Guerreiro"
    override val dadoVida = "d10"
    override val baseAtaque = 1
    override val atributoPrincipal = "Força"
    override val requisitoDescricao = "Força 9+"
    override val armadurasPermitidas = listOf("Todas as armaduras e escudos")
    override val armasPermitidas = listOf("Todas as armas")
    override val jogadasProtecao = mapOf(
        "JPD" to 5, "JPC" to 6, "JPS" to 5
    )

    override fun obterHabilidadesEspeciais() = listOf(
        "Aparar: sacrifica escudo/arma para absorver dano",
        "Maestria em Arma: bônus progressivo de dano",
        "Ataque Extra em níveis avançados"
    )

    override fun atendeRequisitos(atributos: AtributosPersonagem) =
        atributos.forca.valor >= 9
}

class Clerigo : ClassePersonagem() {
    override val nome = "Clérigo"
    override val dadoVida = "d8"
    override val baseAtaque = 1
    override val atributoPrincipal = "Sabedoria"
    override val requisitoDescricao = "Sabedoria 9+"
    override val armadurasPermitidas = listOf("Todas as armaduras e escudos")
    override val armasPermitidas = listOf("Apenas armas impactantes")
    override val jogadasProtecao = mapOf(
        "JPD" to 5, "JPC" to 5, "JPS" to 6
    )

    override fun obterHabilidadesEspeciais() = listOf(
        "Magias Divinas diárias",
        "Afastar Mortos-Vivos",
        "Cura Milagrosa: converte magia memorizada em cura"
    )

    override fun atendeRequisitos(atributos: AtributosPersonagem) =
        atributos.sabedoria.valor >= 9
}

class Mago : ClassePersonagem() {
    override val nome = "Mago"
    override val dadoVida = "d4"
    override val baseAtaque = 0
    override val atributoPrincipal = "Inteligência"
    override val requisitoDescricao = "Inteligência 9+"
    override val armadurasPermitidas = listOf("Nenhuma armadura ou escudo")
    override val armasPermitidas = listOf("Apenas armas pequenas (adaga, cajado, dardo)")
    override val jogadasProtecao = mapOf(
        "JPD" to 5, "JPC" to 4, "JPS" to 6
    )

    override fun obterHabilidadesEspeciais() = listOf(
        "Magias Arcanas e Grimório",
        "Ler Magias",
        "Detectar Magias"
    )

    override fun atendeRequisitos(atributos: AtributosPersonagem) =
        atributos.inteligencia.valor >= 9
}

class Ladrao : ClassePersonagem() {
    override val nome = "Ladrão"
    override val dadoVida = "d6"
    override val baseAtaque = 1
    override val atributoPrincipal = "Destreza"
    override val requisitoDescricao = "Destreza 9+"
    override val armadurasPermitidas = listOf("Apenas armaduras leves (couro)")
    override val armasPermitidas = listOf("Armas pequenas ou médias")
    override val jogadasProtecao = mapOf(
        "JPD" to 6, "JPC" to 5, "JPS" to 5
    )

    override fun obterHabilidadesEspeciais() = listOf(
        "Ataque Furtivo (dano multiplicado pelas costas)",
        "Ouvir Ruídos",
        "Talentos de Ladrão (armadilhas, fechaduras, furtividade)"
    )

    override fun atendeRequisitos(atributos: AtributosPersonagem) =
        atributos.destreza.valor >= 9
}
