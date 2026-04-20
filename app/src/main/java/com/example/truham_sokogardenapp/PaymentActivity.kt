package com.example.truham_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        Retriving product data that has been passed by the intent by the single_item
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost",0)
        val photo = intent.getStringExtra("product_photo")

//        fetching the name, cost and imageview by id
        val txtname : TextView = findViewById(R.id.txtproductname)
        val txtcost : TextView = findViewById(R.id.textproductcost)
        val imgproduct : ImageView = findViewById(R.id.imgproduct)

//        updating the text view with the data retrivied by the intent
        txtname.text = name
        txtcost.text = "ksh $cost"

//        Load image using Glide
        val imageUrl = "https://johnson.alwaysdata.net/static/images/$photo"
        Glide.with(this)
            .load(imageUrl)
            .placeholder(R.drawable.ic_launcher_background)
            .into(imgproduct)

//        fetch the paynow button
        val btnpay = findViewById<Button>(R.id.pay)
//        fetch the phone number edit text
        val phone = findViewById<EditText>(R.id.phone)
//        setting the onclick listener to the paynow button
        btnpay.setOnClickListener {
//            setting the mpesa api endpoint
            val api = "http://johnson.alwaysdata.net/api/mpesa_payment"

//            adding the phone and cost to the params variable
            val params = RequestParams()
            params.put("amount",cost)
            params.put("phone",phone.text.toString())

//            using the api helper to post data to the mpesa api endpoint
            val helper = ApiHelper(applicationContext)
            helper.post(api,params)


        }



    }
}