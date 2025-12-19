package com.datute.baitap11.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.datute.baitap11.databinding.ActivityLoginBinding
import com.datute.baitap11.session.SessionManager
import com.datute.baitap11.viewmodel.AuthViewModel

class LoginActivity : AppCompatActivity() {

    private lateinit var b: ActivityLoginBinding
    private val vm: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnLogin.setOnClickListener {
            vm.login(b.edtEmail.text.toString(), b.edtPassword.text.toString())
        }

        b.txtRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        vm.message.observe(this) { Toast.makeText(this, it, Toast.LENGTH_SHORT).show() }

        vm.loginUserId.observe(this) { userId ->
            SessionManager(this).saveUserId(userId)
            startActivity(Intent(this, TodoActivity::class.java))
            finish()
        }
    }
}
