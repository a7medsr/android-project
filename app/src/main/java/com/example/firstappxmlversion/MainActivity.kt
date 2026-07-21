package com.example.firstappxmlversion
import android.view.Menu
import android.view.MenuItem
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random
import kotlin.random.nextInt

class MainActivity : AppCompatActivity() {
    lateinit var dic:ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var rollButton: Button=findViewById(R.id.roll_button)
        rollButton.text="Let's roll"
        rollButton.setOnClickListener {
            Toast.makeText(this,"this thing is called toast", Toast.LENGTH_SHORT).show()
            rollDice()
        }
        dic=findViewById(R.id.dice_img)

        //el task
        val chessButton: Button = findViewById(R.id.chess_button)
        chessButton.setOnClickListener {
            startActivity(Intent(this, ChessActivity::class.java))
        }
    }
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.share_item) {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "I rolled a dice on my app!")
            }
            startActivity(Intent.createChooser(intent, "Share via"))
            return true
        }
        return super.onOptionsItemSelected(item)
    }
    fun rollDice(){
        var rand= Random.nextInt(6)+1
        val drw=when(rand){
            1->R.drawable.dice_1
            2->R.drawable.dice_2
            3->R.drawable.dice_3
            4->R.drawable.dice_4
            5->R.drawable.dice_5
            else ->  R.drawable.dice_6
        }
        dic.setImageResource(drw)

    }
}