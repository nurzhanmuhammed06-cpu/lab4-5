package com.example.labb45

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {


    lateinit var editTextQuery: EditText
    lateinit var buttonSearch: Button
    lateinit var buttonLike: Button
    lateinit var buttonDislike: Button
    lateinit var buttonOpenSite: Button
    lateinit var imageView: ImageView
    lateinit var textViewUrl: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        editTextQuery = findViewById(R.id.editTextQuery)
        buttonSearch = findViewById(R.id.buttonSearch)
        buttonLike = findViewById(R.id.buttonLike)
        buttonDislike = findViewById(R.id.buttonDislike)
        buttonOpenSite = findViewById(R.id.buttonOpenSite)
        imageView = findViewById(R.id.imageView)
        textViewUrl = findViewById(R.id.textViewUrl)


        buttonSearch.setOnClickListener {
            val query = editTextQuery.text.toString()
            Toast.makeText(this, "Поиск: $query", Toast.LENGTH_SHORT).show()
        }


        buttonLike.setOnClickListener {
            Toast.makeText(this, "Liked!", Toast.LENGTH_SHORT).show()
        }

        buttonDislike.setOnClickListener {
            Toast.makeText(this, "Disliked!", Toast.LENGTH_SHORT).show()
        }


        buttonOpenSite.setOnClickListener {
            val url = "https://pngtree.com/so/cat"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }
}