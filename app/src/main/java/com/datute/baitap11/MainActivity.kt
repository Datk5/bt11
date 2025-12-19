package com.datute.baitap11

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.datute.baitap11.session.SessionManager
import com.datute.baitap11.ui.LoginActivity
import com.datute.baitap11.ui.TodoActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val session = SessionManager(this)
        val userId = session.getUserId()

        if (userId == -1) startActivity(Intent(this, LoginActivity::class.java))
        else startActivity(Intent(this, TodoActivity::class.java))

        finish()
    }
}
