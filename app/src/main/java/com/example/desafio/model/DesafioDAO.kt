package br.unisanta.desafio.model

import br.unisanta.applista.model.Item

interface FilmeDao {
    fun buscarTodos(): List<Item>
    fun salvar(item: Item)
}