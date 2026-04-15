package com.example.cookbookwear

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout

class RecipesListActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipes_list)

        // Стрелка назад
        val backArrow = findViewById<ImageView>(R.id.backArrow)
        backArrow.setOnClickListener {
            finish()
        }

        // Borsch
        val borschItem = findViewById<LinearLayout>(R.id.borschItem)
        borschItem.setOnClickListener {
            val intent = Intent(this, RecipeDetailActivity::class.java)
            startActivity(intent)
        }
    }
}