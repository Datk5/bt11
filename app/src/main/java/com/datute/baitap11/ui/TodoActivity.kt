package com.datute.baitap11.ui

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.datute.baitap11.R
import com.datute.baitap11.data.entity.Todo
import com.datute.baitap11.databinding.ActivityTodoBinding
import com.datute.baitap11.session.SessionManager
import com.datute.baitap11.viewmodel.TodoViewModel

class TodoActivity : AppCompatActivity() {

    private lateinit var b: ActivityTodoBinding
    private val vm: TodoViewModel by viewModels()
    private lateinit var adapter: TodoAdapter
    private lateinit var session: SessionManager
    private var userId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityTodoBinding.inflate(layoutInflater)
        setContentView(b.root)

        session = SessionManager(this)
        userId = session.getUserId()
        if (userId == -1) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        adapter = TodoAdapter(
            onToggle = { todo, checked -> vm.toggleCompleted(todo, checked) },
            onEdit = { todo -> showEditDialog(todo) { newTitle -> vm.edit(todo, newTitle) } },
            onDelete = { todo -> vm.delete(todo) }
        )

        b.recyclerTodo.layoutManager = LinearLayoutManager(this)
        b.recyclerTodo.adapter = adapter

        vm.todos(userId).observe(this) { adapter.submitList(it) }

        b.fabAdd.setOnClickListener { showAddDialog() }

        b.btnLogout.setOnClickListener {
            session.clear()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun showAddDialog() {
        val view = layoutInflater.inflate(R.layout.dialog_add_edit_todo, null)
        val edtTitle = view.findViewById<EditText>(R.id.edtTitle)

        AlertDialog.Builder(this)
            .setTitle("Thêm công việc mới")
            .setView(view)
            .setPositiveButton("Thêm") { _, _ ->
                val title = edtTitle.text.toString()
                if (title.isNotBlank()) vm.add(title, userId)
            }
            .setNegativeButton("Hủy", null)
            .show()
    }

    private fun showEditDialog(todo: Todo, onSave: (String) -> Unit) {
        val view = layoutInflater.inflate(R.layout.dialog_add_edit_todo, null)
        val edtTitle = view.findViewById<EditText>(R.id.edtTitle)
        edtTitle.setText(todo.title)

        AlertDialog.Builder(this)
            .setTitle("Sửa công việc")
            .setView(view)
            .setPositiveButton("Lưu") { _, _ ->
                val newTitle = edtTitle.text.toString()
                if (newTitle.isNotBlank()) onSave(newTitle)
            }
            .setNegativeButton("Hủy", null)
            .show()
    }
}
