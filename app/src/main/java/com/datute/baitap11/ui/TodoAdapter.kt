package com.datute.baitap11.ui

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.datute.baitap11.data.entity.Todo
import com.datute.baitap11.databinding.ItemTodoBinding

class TodoAdapter(
    private val onToggle: (Todo, Boolean) -> Unit,
    private val onEdit: (Todo) -> Unit,
    private val onDelete: (Todo) -> Unit
) : ListAdapter<Todo, TodoAdapter.VH>(TodoDiffCallback()) {

    class VH(val b: ItemTodoBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemTodoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = getItem(position)
        holder.b.txtTitle.text = item.title

        holder.b.cbDone.setOnCheckedChangeListener(null)
        holder.b.cbDone.isChecked = item.completed

        // Gạch ngang nếu đã hoàn thành
        if (item.completed) {
            holder.b.txtTitle.paintFlags = holder.b.txtTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            holder.b.txtTitle.paintFlags = holder.b.txtTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }

        holder.b.cbDone.setOnCheckedChangeListener { _, checked -> onToggle(item, checked) }
        holder.b.btnEdit.setOnClickListener { onEdit(item) }
        holder.b.btnDelete.setOnClickListener { onDelete(item) }
    }
}

class TodoDiffCallback : DiffUtil.ItemCallback<Todo>() {
    override fun areItemsTheSame(oldItem: Todo, newItem: Todo): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Todo, newItem: Todo): Boolean {
        return oldItem == newItem
    }
}