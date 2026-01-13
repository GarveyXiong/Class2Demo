package com.kozen.garveyclass2demo

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ShowImageTextActivity : AppCompatActivity() , View.OnClickListener{
    private lateinit var bt_ok: Button
    private lateinit var et_content: EditText
    private lateinit var tv_content: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_show_image_text)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        bt_ok = findViewById<Button>(R.id.bt_ok)
        bt_ok.setOnClickListener(this)
        tv_content = findViewById<TextView>(R.id.tv_content)
        et_content = findViewById<EditText>(R.id.et_content)
        
    }

    override fun onClick(v: View?) {
        if (v != null) {
            when(v.id){
                R.id.bt_ok->{
                    if (!et_content.text.isEmpty()) {
                        tv_content.setText(et_content.text)
                        et_content.setText("")
                    }
                }
            }
        }
    }
}