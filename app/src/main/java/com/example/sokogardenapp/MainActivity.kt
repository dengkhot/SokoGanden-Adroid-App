package com.example.sokogardenapp

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java
import android.content.Intent
import android.widget.ProgressBar
import androidx.recyclerview.widget.RecyclerView


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        sign in
        val signin = findViewById<Button>(R.id.signin)
        signin.setOnClickListener{
            val intent= Intent(applicationContext, Signin ::class.java)
            startActivity(intent)
        }

//        sign up
        val signup = findViewById<Button>(R.id.signup)
        signup.setOnClickListener {
            val intent = Intent(applicationContext, Signup :: class.java)
            startActivity(intent)
        }

        //speech to text
        val speechtotext = findViewById<Button>(R.id.speech)
        speechtotext.setOnClickListener {
            val intent = Intent(applicationContext, Signup :: class.java)
            startActivity(intent)
        }

//        fetch recyclerview and progreebar
        val progressBar = findViewById<ProgressBar>(R.id.progressbar)
        val recyclerview =findViewById<RecyclerView>(R.id.recyclerview)

//        define  the api end point
        val url = "https://juliet.alwaysdata.net/api/get_product_details"

        //get the object of the class ApiHelper
        val helper = ApiHelper(this@MainActivity)

        //we call the funtion call load product it is found in the apihelper
        helper.loadProducts(url, recyclerview, progressBar)
    }
}