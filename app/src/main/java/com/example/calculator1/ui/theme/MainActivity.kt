package com.example.calculator1.ui.theme

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.calculator1.R

class MainActivity : AppCompatActivity() {
    private var firstValue: Int = 0
    var secondValue: Int = 0
    var operation: String = ""
    var opClicked: Boolean = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

    }

    fun perClicked(view: View) {}
    fun ceClicked(view: View) {
        val outputText: TextView = findViewById(R.id.outputText)
        outputText.setText("")
        firstValue = 0
        secondValue = 0
        operation = ""
        opClicked = false

    }

    fun cClicked(view: View) {}
    fun backClicked(view: View) {}
    fun sevenClicked(view: View) {
        val outputText: TextView = findViewById(R.id.outputText)
        val output: String = outputText.text as String
        outputText.setText(output + "7")
    }

    fun eightClicked(view: View) {
        val outputText: TextView = findViewById(R.id.outputText)
        val output: String = outputText.text as String
        outputText.setText(output + "8")
    }

    fun nineClicked(view: View) {
        val outputText: TextView = findViewById(R.id.outputText)
        val output: String = outputText.text as String
        outputText.setText(output + "9")
    }

    fun fourClicked(view: View) {
        val outputText: TextView = findViewById(R.id.outputText)
        val output: String = outputText.text as String
        outputText.setText(output + "4")
    }

    fun fiveClicked(view: View) {
        val outputText: TextView = findViewById(R.id.outputText)
        val output: String = outputText.text as String
        outputText.setText(output + "5")
    }

    fun sixClicked(view: View) {
        val outputText: TextView = findViewById(R.id.outputText)
        val output: String = outputText.text as String
        outputText.setText(output + "6")
    }

    fun oneClicked(view: View) {
        val outputText: TextView = findViewById(R.id.outputText)
        val output: String = outputText.text as String
        outputText.setText(output + "1")
    }

    fun twoClicked(view: View) {
        val outputText: TextView = findViewById(R.id.outputText)
        val output: String = outputText.text as String
        outputText.setText(output + "2")
    }

    fun threeClicked(view: View) {
        val outputText: TextView = findViewById(R.id.outputText)
        val output: String = outputText.text as String
        outputText.setText(output + "3")
    }

    fun plusClicked(view: View) {
        val outputText: TextView = findViewById(R.id.outputText)
        val output: String = outputText.text as String
        firstValue = output.toInt()

        operation = "+"
        outputText.setText("")
    }

    fun dividClicked(view: View) {
        val outputText: TextView = findViewById(R.id.outputText)
        val output: String = outputText.text as String
        firstValue = output.toInt()

        operation = "/"
        outputText.setText("")
    }

    fun zeroClicked(view: View) {}
    fun dotClicked(view: View) {}
    fun equalClicked(view: View) {
        val outputText: TextView = findViewById(R.id.outputText)
        val output: String = outputText.text as String
        secondValue = output.toInt()

        if (operation.equals("+")) {
            var finalValue: Int = firstValue + secondValue
            outputText.setText("" + finalValue)

        } else if (operation.equals("-")) {
            var finalValue: Int = firstValue + secondValue
            outputText.setText("" + finalValue)

        } else if (operation.equals("*")) {
            var finalValue: Int = firstValue + secondValue
            outputText.setText("" + finalValue)
        } else if (operation.equals("/")) {
            var finalValue: Int = firstValue + secondValue
            outputText.setText("" + finalValue)

        }
        fun subClicked(view: View) {
            val outputText: TextView = findViewById(R.id.outputText)
            val output: String = outputText.text as String
            firstValue = output.toInt()
            operation = "-"
            outputText.setText("")
        }

        fun multiClicked(view: View) {
            val outputText: TextView = findViewById(R.id.outputText)
            val output: String = outputText.text as String
            firstValue = output.toInt()

            operation = "*"
            outputText.setText("")
        }
    }
}