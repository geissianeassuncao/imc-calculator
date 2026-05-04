package com.stackmobile.imccalculator

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun calcularImc(view: View){
        val textResultado = findViewById<TextView>(R.id.textResultado)
        val editPeso = findViewById<EditText>(R.id.editPeso)
        val editAltura = findViewById<EditText>(R.id.editAltura)
        val textAvaliacao = findViewById<TextView>(R.id.textAvaliacao)

        textAvaliacao.text = ""

        val peso = editPeso.text.toString()
        val altura = editAltura.text.toString()

        if (peso.isBlank() || altura.isBlank()) {
            textResultado.text = "Preencha todos os campos!"
            return
        }

        val pesoConvertido = peso.toDoubleOrNull()
        val alturaConvertido = altura.toDoubleOrNull()

        if (pesoConvertido == null || alturaConvertido == null) {
            textResultado.text = "Digite valores válidos!"
            return
        }

        val resultadoIMC = pesoConvertido / (alturaConvertido * alturaConvertido)

        val imcFormatado = "%.2f".format(resultadoIMC)

        textResultado.text = "O seu IMC é: $imcFormatado"

        when {
            resultadoIMC < 18.5 -> textAvaliacao.text = "Você está abaixo do peso"
            resultadoIMC < 24.9 -> textAvaliacao.text = "Você está saudável (Peso normal)"
            resultadoIMC < 29.9 -> textAvaliacao.text = "Você está acima do peso (Sobrepeso)"
            else -> textAvaliacao.text = "Você está com obesidade"
        }

    }
}