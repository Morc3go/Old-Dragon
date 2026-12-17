package com.olddragon.app.data.repository

import com.olddragon.app.data.dao.PersonagemDao
import com.olddragon.app.data.entity.PersonagemEntity
import com.olddragon.app.domain.model.Personagem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PersonagemRepository(private val acessoDados: PersonagemDao) {

    val todosPersonagens: Flow<List<PersonagemEntity>> = acessoDados.getAllPersonagens()

    suspend fun armazenarPersonagem(personagem: Personagem): Long {
        val entidade = converterParaEntidade(personagem)
        return acessoDados.insertPersonagem(entidade)
    }

    suspend fun obterPersonagemPorId(identificador: Long): PersonagemEntity? {
        return acessoDados.getPersonagemById(identificador)
    }

    suspend fun removerPersonagem(personagem: PersonagemEntity) {
        acessoDados.deletePersonagem(personagem)
    }

    suspend fun removerPersonagemPorId(identificador: Long) {
        acessoDados.deletePersonagemById(identificador)
    }

    suspend fun obterQuantidadePersonagens(): Int {
        return acessoDados.getPersonagensCount()
    }

    private fun converterParaEntidade(personagem: Personagem): PersonagemEntity {
        return PersonagemEntity(
            nome = personagem.nome,
            racaNome = personagem.raca.designacao,
            classeNome = personagem.classe.nome,
            forca = personagem.atributos.forca.valor,
            destreza = personagem.atributos.destreza.valor,
            constituicao = personagem.atributos.constituicao.valor,
            inteligencia = personagem.atributos.inteligencia.valor,
            sabedoria = personagem.atributos.sabedoria.valor,
            carisma = personagem.atributos.carisma.valor,
            pontosVida = personagem.pontosVida,
            classeArmadura = personagem.classeArmadura,
            baseAtaque = personagem.bonusAtaque,
            movimento = personagem.raca.deslocamento
        )
    }
}