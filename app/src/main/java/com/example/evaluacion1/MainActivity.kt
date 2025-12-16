package com.example.evaluacion1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import java.util.Calendar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombreCompleto = findViewById<EditText>(R.id.etNombreCompleto)
        val etDiaNacimiento = findViewById<EditText>(R.id.etDiaNacimiento)
        val etMesNacimiento = findViewById<EditText>(R.id.etMesNacimiento)
        val etAnioNacimiento = findViewById<EditText>(R.id.etAnioNacimiento)
        val btnSiguiente = findViewById<Button>(R.id.btnSiguiente)

        btnSiguiente.setOnClickListener {
            var formIsValid = true
            // Reset errors
            etNombreCompleto.error = null
            etDiaNacimiento.error = null
            etMesNacimiento.error = null
            etAnioNacimiento.error = null

            val nombreCompleto = etNombreCompleto.text.toString()
            val diaStr = etDiaNacimiento.text.toString()
            val mesStr = etMesNacimiento.text.toString()
            val anioStr = etAnioNacimiento.text.toString()

            if (nombreCompleto.isBlank()) {
                etNombreCompleto.error = "Este campo es obligatorio"
                formIsValid = false
            }

            if (diaStr.isBlank()) {
                etDiaNacimiento.error = "Este campo es obligatorio"
                formIsValid = false
            }
            if (mesStr.isBlank()) {
                etMesNacimiento.error = "Este campo es obligatorio"
                formIsValid = false
            }
            if (anioStr.isBlank()) {
                etAnioNacimiento.error = "Este campo es obligatorio"
                formIsValid = false
            }

            if (!formIsValid) return@setOnClickListener // Stop if any field is blank

            val dia = diaStr.toInt()
            val mes = mesStr.toInt()
            val anio = anioStr.toInt()

            // Validate Year
            val anioActual = Calendar.getInstance().get(Calendar.YEAR)
            if (anio > anioActual || anio < 1900) {
                etAnioNacimiento.error = "Año inválido"
                formIsValid = false
            }

            // Validate Month
            if (mes < 1 || mes > 12) {
                etMesNacimiento.error = "Mes inválido (1-12)"
                formIsValid = false
            }

            // Validate Day (only if month and year seem valid)
            if (formIsValid) {
                val diasDelMes = when (mes) {
                    1, 3, 5, 7, 8, 10, 12 -> 31
                    4, 6, 9, 11 -> 30
                    2 -> if (esBisiesto(anio)) 29 else 28
                    else -> 0
                }
                if (dia < 1 || dia > diasDelMes) {
                    etDiaNacimiento.error = "Día inválido para este mes"
                    formIsValid = false
                }
            } else {
                // Still, do a basic check for the day
                if (dia < 1 || dia > 31) {
                    etDiaNacimiento.error = "Día inválido (1-31)"
                    formIsValid = false
                }
            }

            if (!formIsValid) return@setOnClickListener // Stop if any validation failed

            // If all is valid, proceed
            val intent = Intent(this, MainActivity2::class.java)
            intent.putExtra("nombreCompleto", nombreCompleto)
            intent.putExtra("diaNacimiento", diaStr)
            intent.putExtra("mesNacimiento", mesStr)
            intent.putExtra("anioNacimiento", anioStr)
            startActivity(intent)
        }
    }

    private fun esBisiesto(anio: Int): Boolean {
        return (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)
    }
}