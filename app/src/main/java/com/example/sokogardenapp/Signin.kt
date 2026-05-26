package com.example.sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signin : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)){V, insets ->
            val sytemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            V.setPadding(sytemBars.left,sytemBars.top,sytemBars.right ,sytemBars.bottom)
            insets
        }
//        variable to store user input
        val user_email =findViewById<EditText>(R.id.email)
        val user_password = findViewById< EditText>(R.id.password)
        val signin_button = findViewById<Button>(R.id.signin)

//        set the on-click linear on button
        signin_button.setOnClickListener {
//            set API end point
            val api = "https://juliet.alwaysdata.net/api/signin"

//            add the user input

            val data = RequestParams()
            data.put("email",user_email.text.toString().trim())
            data.put("password",user_password.text.toString().trim())

//            access api helper
            val helper = ApiHelper(applicationContext)
            helper.post_login(api,data)
        }
    }
}