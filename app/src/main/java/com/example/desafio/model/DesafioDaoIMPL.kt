package br.unisanta.desafio.model

import br.unisanta.applista.model.Item

object FilmeDaoImpl : FilmeDao {

    private val items = ArrayList<Item>()

    override fun buscarTodos(): List<Item> {
        return ArrayList(items)
    }
    override fun salvar(item: Item) {

        items.add(item)

    }
    fun deletar(item: Item): Boolean {
        return items.remove(item)
    }
   fun limparTodos() {
        items.clear()
    }

}