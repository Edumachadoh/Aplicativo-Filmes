package com.example.appfilmes.ViewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.appfilmes.validation.Validacao
import com.example.appfilmes.data.Filme
import kotlin.String

class FilmeViewModel: ViewModel() {

    var listaFilmes = mutableStateOf(listOf<Filme>())
        private set

    fun salvarFilme(titulo: String, diretor: String, duracao: String, personagem_principal: String) : String {
        if (Validacao.haCamposEmBranco(titulo, diretor, duracao, personagem_principal)) {
            return "Preencha todos os campos!"
        }

        var filme = Filme(
            Validacao.getId(),
            titulo,
            diretor,
            duracao,
            personagem_principal
        )

        listaFilmes.value += filme

        return "Filme salvo com sucesso!"
    }

    fun excluirFilme(id: Int) {
        listaFilmes.value = listaFilmes.value.filter { it.id != id }
    }

    fun atualizarFilme(id: Int, titulo: String, diretor: String, duracao: String, personagem_principal: String) : String {
        if (Validacao.haCamposEmBranco(titulo, diretor, duracao, personagem_principal)) {
            return ("Ao editar, preencha todos os dados do filme!")
        }

        val filmesAtualizados = listaFilmes.value.map { filme ->
            if (filme.id == id) {
                filme.copy(titulo = titulo, diretor = diretor, duracao = duracao, personagem_principal = personagem_principal)
            } else {
                filme
            }
        }

        listaFilmes.value = filmesAtualizados

        return "Filme atualizado!"
    }
}
