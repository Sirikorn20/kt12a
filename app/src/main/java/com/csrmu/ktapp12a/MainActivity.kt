package com.csrmu.ktapp12a

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.csrmu.ktapp12a.R.id.BTCalc
import kotlin.math.pow

class MainActivity : AppCompatActivity() {
    var radioGroupGender: RadioGroup? = null
    lateinit var radioGender : RadioButton
    var editAge : EditText? = null
    var editWeight : EditText? = null
    var editHeight : EditText? = null
    lateinit var btnCalc : Button
    var textViewStatus : TextView? = null
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        btnCalc = findViewById(R.id.BTCalc)

        btnCalc.setOnClickListener {
            //Toast.makeText(applicationContext, "Hello CS", Toast.LENGTH_SHORT)
            val  status = listOf("ต่ำกว่าเกณฑ์", "ปกติ", "เกินเกณฑ์", "อ้วน")
            readForm()
            val w = editWeight?.text.toString().toDouble()
            val h = editHeight?.text.toString().toDouble()
            val bmi = w.div(h.div(100).pow(2.0))
            val bmiStatus = if (bmi < 18.5) status[0] else if (bmi < 23.0) status[1] else if (bmi < 30.0) status[2] else status[3]
            val bmiText = "${radioGender.text} อายุ ${editAge?.text} ปี ดัชนีมวลกาย ${String.format("%.1f", bmi)} $bmiStatus"
            textViewStatus?.text = bmiText
        }

    }
    private fun readForm() {
        radioGroupGender = findViewById(R.id.RGGender)
        radioGender = findViewById(radioGroupGender!!.checkedRadioButtonId)
        editAge = findViewById(R.id.EditAge)
        editWeight = findViewById(R.id.EditWeight)
        editHeight = findViewById(R.id.EditHeight)
        textViewStatus = findViewById(R.id.TVStatus)

    }
}