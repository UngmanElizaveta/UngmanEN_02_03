package com.example.ungmanen_03_03

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View

class RaschetStoimostiKvartir : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_raschet_stoimosti_kvartir)
    }
    fun go_next2(view: View) {
        val intent = Intent(this, Raschet::class.java)
        startActivity(intent)
        finish()
    }
    fun go_back(view: View) {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}