package com.example.sokogardenapp
import android.os.Bundle
import android.os.PersistableBundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams


class Signup : AppCompatActivity (){
    override fun onCreate(savedInstanceState: Bundle?, persistentState: PersistableBundle?) {
        super.onCreate(savedInstanceState, persistentState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)){v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right , systemBars.bottom)
            insets
        }

//        variable to used to store user input
        val username= findViewById<EditText>(R.id.username)
        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val phone = findViewById<EditText>(R.id.phone_number)

        val signup_button =findViewById<Button>(R.id.signup)


//        what happen when button onclick
        signup_button.setOnClickListener {
            val api = "https://juliet.alwaydata.net/api/api/signup"
            val data = RequestParams()

//            add the data for submmition
            data.put("username",username.text.toString().trim())
            data.put("email", email.text.toString().trim())
            data.put("passwd",password.text.toString().trim())
            data.put("phone",phone.text.toString().trim())

//            api helper to assise in submmition
            val apiHelper = ApiHelper(applicationContext)

            apiHelper.post(api, data)
        }
    }
}