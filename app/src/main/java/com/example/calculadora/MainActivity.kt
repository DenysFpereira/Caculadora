package com.example.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import java.util.Locale

class MainActivity : ComponentActivity() {

    private lateinit var edLarguraA: EditText
    private lateinit var edAlturaA: EditText
    private lateinit var edLarguraB: EditText
    private lateinit var edAlturaB: EditText
    private lateinit var tvPerimetro: TextView
    private lateinit var tvArea: TextView
    private lateinit var btCalcularArea: Button

    private lateinit var edTempo: EditText
    private lateinit var edVelocidade: EditText
    private lateinit var edMediaCombustivel: EditText
    private lateinit var tvDistancia: TextView
    private lateinit var tvCombustivel: TextView
    private lateinit var btCalcularCombustivel: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        edLarguraA = findViewById(R.id.edLarguraA)
        edAlturaA = findViewById(R.id.edAlturaA)
        edLarguraB = findViewById(R.id.edLarguraB)
        edAlturaB = findViewById(R.id.edAlturaB)
        tvPerimetro = findViewById(R.id.tvPerimetro)
        tvArea = findViewById(R.id.tvArea)
        btCalcularArea = findViewById(R.id.btCalcularArea)

        edTempo = findViewById(R.id.edTempo)
        edVelocidade = findViewById(R.id.edVelocidade)
        edMediaCombustivel = findViewById(R.id.edMediaCombustivel)
        tvDistancia = findViewById(R.id.tvDistancia)
        tvCombustivel = findViewById(R.id.tvCombustivel)
        btCalcularCombustivel = findViewById(R.id.btCalcularCombustivel)

        btCalcularArea.setOnClickListener {
            calcularAreaEPerimetro()
        }

        btCalcularCombustivel.setOnClickListener {
            calcularCombustivel()
        }
    }

    private fun calcularAreaEPerimetro() {
        val larguraA = edLarguraA.text.toString().toDoubleOrNull() ?: 0.0
        val alturaA = edAlturaA.text.toString().toDoubleOrNull() ?: 0.0
        val larguraB = edLarguraB.text.toString().toDoubleOrNull() ?: 0.0
        val alturaB = edAlturaB.text.toString().toDoubleOrNull() ?: 0.0

        val areaQuadrado = larguraA * larguraA
        val perimetroQuadrado = 4 * larguraA

        val areaRetangulo = larguraB * alturaB
        val perimetroRetangulo = 2 * (larguraB + alturaB)

        val areaTotal = areaQuadrado + areaRetangulo
        val perimetroTotal = perimetroQuadrado + perimetroRetangulo

        tvArea.text = formatar(areaTotal)
        tvPerimetro.text = formatar(perimetroTotal)
    }

    private fun calcularCombustivel() {
        val tempoMin = edTempo.text.toString().toDoubleOrNull() ?: 0.0
        val velocidade = edVelocidade.text.toString().toDoubleOrNull() ?: 0.0
        val media = edMediaCombustivel.text.toString().toDoubleOrNull() ?: 0.0

        if (media > 0) {
            val tempoHoras = tempoMin / 60
            val distancia = tempoHoras * velocidade
            val litros = distancia / media

            tvDistancia.text = formatar(distancia)
            tvCombustivel.text = formatar(litros)
        } else {
            tvDistancia.text = "Erro"
            tvCombustivel.text = "Erro"
        }
    }

    private fun formatar(valor: Double): String {
        return String.format(Locale.US, "%.2f", valor)
    }
}