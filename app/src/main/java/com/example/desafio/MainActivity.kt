package com.example.desafio

import android.content.Intent // Necessário para iniciar outra Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.unisanta.applista.model.Item
// Importe o objeto Singleton FilmeDaoImpl diretamente
import br.unisanta.desafio.model.FilmeDaoImpl // Importa o Singleton

class MainActivity : AppCompatActivity() {

    private lateinit var edtNome: EditText
    private lateinit var edtValor: EditText
    private lateinit var edtImageUrl: EditText
    private lateinit var btnAdicionar: Button
    private lateinit var btnVerLista: Button
    private val filmeDao = FilmeDaoImpl

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        edtNome = findViewById(R.id.edt_nome)
        edtValor = findViewById(R.id.edt_valor)
        edtImageUrl = findViewById(R.id.edt_image_url)
        btnAdicionar = findViewById(R.id.btnAdicionar)
        btnVerLista = findViewById(R.id.btnVerLista)

        btnAdicionar.setOnClickListener {
            val nome = edtNome.text.toString().trim()
            val valor = edtValor.text.toString().trim()
            val url = edtImageUrl.text.toString().trim()

            if (nome.isNotEmpty() && valor.isNotEmpty()) {
                val novoItem = Item(nome, valor, url)
                filmeDao.salvar(novoItem)

                Toast.makeText(this, "${novoItem.nome} adicionado!", Toast.LENGTH_SHORT).show()

                edtNome.text.clear()
                edtValor.text.clear()
                edtImageUrl.text.clear()
                edtNome.requestFocus()
            } else {
                Toast.makeText(this, "Nome e Valor são obrigatórios", Toast.LENGTH_SHORT).show()
            }
        }

        btnVerLista.setOnClickListener {
            val intent = Intent(this, ListaItensActivity::class.java)
            startActivity(intent)
        }
    }
}