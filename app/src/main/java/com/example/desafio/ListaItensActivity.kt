package com.example.desafio

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.applista.model.Item
import br.unisanta.desafio.model.FilmeDaoImpl // Usando FilmeDaoImpl para acesso ao deletar
import com.example.desafio.adapter.DesafioAdapter

class ListaItensActivity : AppCompatActivity() {

    private lateinit var recyclerViewLista: RecyclerView
    private lateinit var itemAdapter: DesafioAdapter
    private val filmeDao: FilmeDaoImpl = FilmeDaoImpl

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_itens)

        recyclerViewLista = findViewById(R.id.recycler_view_lista)
        setupRecyclerView()

    }

    override fun onResume() {
        super.onResume()

        loadItems()
    }

    private fun setupRecyclerView() {
        itemAdapter = DesafioAdapter(
            items = mutableListOf(),
            onItemClicked = { item ->
                Toast.makeText(this, "Item clicado: ${item.nome}", Toast.LENGTH_SHORT).show()
            },onDeleteClicked = { item ->
                val removidoDoDao = filmeDao.deletar(item)
                if (removidoDoDao) {
                    itemAdapter.removeItem(item)
                    Toast.makeText(this, "${item.nome} removido", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Erro ao remover ${item.nome}", Toast.LENGTH_SHORT).show()
                }
            }
        )
        recyclerViewLista.adapter = itemAdapter
        recyclerViewLista.layoutManager = LinearLayoutManager(this)
    }

    private fun loadItems() {
        val itemsDoDao = filmeDao.buscarTodos()
        itemAdapter.updateData(itemsDoDao)
    }
}