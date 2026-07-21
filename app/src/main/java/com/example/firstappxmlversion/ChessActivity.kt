package com.example.firstappxmlversion

import android.os.Bundle
import android.view.View
import android.widget.GridLayout
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class ChessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chess)
        val board: GridLayout = findViewById(R.id.board)
        for (row in 0 until 8) {
            for (col in 0 until 8) {
                val square = View(this)
                val params = GridLayout.LayoutParams()
                params.width = 0
                params.height = 0
                params.columnSpec = GridLayout.spec(col, 1f)
                params.rowSpec = GridLayout.spec(row, 1f)
                square.layoutParams = params
                square.setBackgroundResource(
                    if ((row + col) % 2 == 0) R.drawable.square_light
                    else R.drawable.square_dark
                )
                board.addView(square)
            }
        }
        val backButton: Button = findViewById(R.id.back_button)
        backButton.setOnClickListener {
            finish()
        }
    }
}