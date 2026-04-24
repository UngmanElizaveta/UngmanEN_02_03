package com.example.ungmanen_03_03

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import com.google.android.material.snackbar.Snackbar
import kotlin.math.log

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
    fun go_next(view: View)
    {

        val log = findViewById<EditText>(R.id.login_main).text.toString().trim()

        val password = findViewById<EditText>(R.id.password).text.toString().trim()

        if(log.isEmpty() && password.isEmpty())
        {
            Snackbar.make(view,"Заполните поля",Snackbar.LENGTH_SHORT).show()
        }
        val pref = getSharedPreferences("mY_pref", MODE_PRIVATE)
        val savelogin = pref.getString("key_login","")
        val savepass = pref.getString("key_pass","")
        if(savepass.isNullOrEmpty()&&savelogin.isNullOrEmpty()) {
            pref.edit().putString("key_log", log)
                .putString("key_pass", password)
                .apply()

            val intent = Intent(this, RaschetStoimostiKvartir::class.java)
            startActivity(intent)
            finish()
        }
        else{
            if(savepass == password && savelogin == log) {
                val intent = Intent(this, RaschetStoimostiKvartir::class.java)
                startActivity(intent)
                finish()
            }
            else{
                Snackbar.make(view,"неверный логин или пароль",Snackbar.LENGTH_SHORT).show()
            }

        }

    }

}