package com.example.desafio.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.applista.model.Item
import coil.load
import com.example.desafio.R

class DesafioAdapter(
    private val items: MutableList<Item>,
    private val onItemClicked: (Item) -> Unit,
    private val onDeleteClicked: (Item) -> Unit
) : RecyclerView.Adapter<DesafioAdapter.DesafioViewHolder>() {

    inner class DesafioViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val itemNome: TextView = itemView.findViewById(R.id.tv_item_nome)
        val itemValor: TextView = itemView.findViewById(R.id.tv_item_valor)
        val itemImage: ImageView = itemView.findViewById(R.id.iv_item_image)
        val deleteButton: ImageButton = itemView.findViewById(R.id.btn_delete_item)

        fun bind(item: Item) {
            itemNome.text = item.nome
            itemValor.text = item.valor

            if (item.imageUrl.isNotBlank()) {
                itemImage.load(item.imageUrl) {
                    crossfade(true)
                    placeholder(R.drawable.ic_launcher_background)
                    error(R.drawable.ic_broken_image)
                }
            } else {
                itemImage.setImageResource(R.drawable.ic_image_plaholder)
            }

            itemView.setOnClickListener {
                onItemClicked(item)
            }

            deleteButton.setOnClickListener {
                onDeleteClicked(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DesafioViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_desafio, parent, false)
        return DesafioViewHolder(view)
    }

    override fun onBindViewHolder(holder: DesafioViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun addItem(item: Item) {
        items.add(item)
        notifyItemInserted(items.size - 1)
    }

    fun removeItem(item: Item) {
        val position = items.indexOf(item)
        if (position > -1) {
            items.removeAt(position)
            notifyItemRemoved(position)
        }
    }

    fun updateData(newItems: List<Item>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}