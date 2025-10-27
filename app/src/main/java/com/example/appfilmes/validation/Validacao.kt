package com.example.appfilmes.validation

abstract class Validacao {

    companion object {

        private var id = 0

        fun getId() : Int {
            return id++
        }

        fun haCamposEmBranco(titulo: String, diretor: String, duracao: String, personagem_principal: String) : Boolean {
            return titulo.isBlank() || diretor.isBlank() || duracao.isBlank() || personagem_principal.isBlank()
        }
    }
}
