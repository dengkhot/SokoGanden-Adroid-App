package com.example.sokogardenapp

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?, persistentState: PersistableBundle?) {
        super.onCreate(savedInstanceState, persistentState)
        enableEdgeToEdge()

        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { V, insets ->
            val sytemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            V.setPadding(sytemBars.left, sytemBars.top, sytemBars.right, sytemBars.bottom)
            insets
        }

        //retrieve/receive extras data the product_name and product_cost

        //this data is ongoing to be pass  via intent
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost", 0)

        //fine the name and the cost from the view that textview
        val txtname : TextView = findViewById(R.id.txtProductName)
        val txtcost : TextView = findViewById(R.id.txtProductCost)

        //update the view
        txtname.text = name
        txtcost.text = "ksh $cost"

        //find the batton pay
        val btnPay : Button = findViewById(R.id.Pay)

        //find namber
        val edtPhone : EditText = findViewById(R.id.phone)

        //find payment on click listener
        btnPay.setOnClickListener {
            //set api endpont
            val api = "https://juliet.alwaysdata.net/api/mpesa_payment"

            //gate the phone namber
            val phone = edtPhone.text.toString().trim()

            //create data using  RequestProrams ,put phone namber and cost as key-value pairs
            val data = RequestParams()
            data.put("amount", cost)
            data.put("phone", phone)

            //access the ApiHelper
            val helper = ApiHelper(applicationContext)

            //post the data to api endpont
            helper.post(api, data)
        }

    }
}