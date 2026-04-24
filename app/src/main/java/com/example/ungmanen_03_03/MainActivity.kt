package com.example.ungmanen_03_03

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import kotlin.math.log

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
    fun go_next(view: View)
    {

      /*  val log = findViewById<EditText>(login_main).text.toString().trim()

        val password = findViewById<EditText>(password).text.toString().trim()

        if(log.isEmpty() && password.isEmpty())
        {

        }
        val pref = getSharedPreferences("mY_pref", MODE_PRIVATE)
        pref.edit().putString("key_log",log)
            .putString("key_pass",password)
            .apply()
*/
        val intent = Intent(this,RaschetStoimostiKvartir::class.java)
        startActivity(intent)
        finish()

    }

}