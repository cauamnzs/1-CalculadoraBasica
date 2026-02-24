package com.example.a1calculadora

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.a1calculadora.databinding.ActivityMainBinding
import java.text.NumberFormat // Import necessário para formatação
import kotlin.text.isNotEmpty
import kotlin.text.toDouble

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Infla o layout usando Data Binding
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)

        binding.btnSomar.setOnClickListener { calcular("+") }
        binding.btnSubtrair.setOnClickListener { calcular("-") }
        binding.btnMultiplicar.setOnClickListener { calcular("*") }
        binding.btnDividir.setOnClickListener { calcular("/") }
    }

    private fun calcular(operacao: String) {
        val num1Str = binding.etNumero1.text.toString()
        val num2Str = binding.etNumero2.text.toString()

        if (num1Str.isNotEmpty() && num2Str.isNotEmpty()) {
            val n1: Double
            val n2: Double

            // Bloco try-catch para evitar crash com números inválidos
            try {
                n1 = num1Str.toDouble()
                n2 = num2Str.toDouble()
            } catch (e: NumberFormatException) {
                binding.tvResultado.text = "Erro: Número inválido"
                return // Encerra a função se o número for inválido
            }

            val resultado: Double

            when (operacao) {
                "+" -> resultado = n1 + n2
                "-" -> resultado = n1 - n2
                "*" -> resultado = n1 * n2
                "/" -> {
                    if (n2 != 0.0) {
                        resultado = n1 / n2
                    } else {
                        binding.tvResultado.text = "Erro: Divisão por zero"
                        return // Encerra a função em caso de divisão por zero
                    }
                }
                // Adicionado um 'else' para o 'when' ser exaustivo
                else -> {
                    binding.tvResultado.text = "Erro: Operação inválida"
                    return
                }
            }
            // Formata o número para uma melhor apresentação e remove zeros desnecessários
            val nf = NumberFormat.getInstance()
            nf.maximumFractionDigits = 4 // Define o máximo de 4 casas decimais
            binding.tvResultado.text = "Resultado: ${nf.format(resultado)}"
        } else {
            binding.tvResultado.text = "Preencha os dois campos!"
        }
    }
}
