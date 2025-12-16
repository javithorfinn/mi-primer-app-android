package com.example.evaluacion1

import android.graphics.Typeface
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.RelativeSizeSpan
import android.text.style.StyleSpan
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.Normalizer

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        // Get views from layout
        val tvResultadoTitulo = findViewById<TextView>(R.id.tvResultadoTitulo)
        val ivZodiacoImagen = findViewById<ImageView>(R.id.ivZodiacoImagen)
        val tvZodiacoNombre = findViewById<TextView>(R.id.tvZodiacoNombre)
        val ivChinoImagen = findViewById<ImageView>(R.id.ivChinoImagen)
        val tvChinoNombre = findViewById<TextView>(R.id.tvChinoNombre)

        // Get data from intent
        val nombreCompleto = intent.getStringExtra("nombreCompleto") ?: ""
        val diaNacimiento = intent.getStringExtra("diaNacimiento")?.toIntOrNull() ?: 0
        val mesNacimiento = intent.getStringExtra("mesNacimiento")?.toIntOrNull() ?: 0
        val anioNacimiento = intent.getStringExtra("anioNacimiento")?.toIntOrNull() ?: 0

        // --- Set Styled Title ---
        val saludo = "¡Hola, "
        val resto = "!\nEste es tu perfil astral:"
        val fullText = saludo + nombreCompleto + resto

        val spannable = SpannableString(fullText.replace("\\n", "\n"))

        val startIndex = saludo.length
        val endIndex = startIndex + nombreCompleto.length

        // Apply Bold and larger size span to the name
        spannable.setSpan(
            StyleSpan(Typeface.BOLD),
            startIndex,
            endIndex,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        spannable.setSpan(
            RelativeSizeSpan(1.2f), // Makes text 20% larger
            startIndex,
            endIndex,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        tvResultadoTitulo.text = spannable

        // --- Zodiac Sign ---
        val signoZodiacal = getSignoZodiacal(diaNacimiento, mesNacimiento)
        tvZodiacoNombre.text = signoZodiacal
        val zodiacoImagenNombre = normalizarNombre(signoZodiacal)
        val zodiacoDrawableId = resources.getIdentifier(zodiacoImagenNombre, "drawable", packageName)
        if (zodiacoDrawableId != 0) {
            ivZodiacoImagen.setImageResource(zodiacoDrawableId)
        }

        // --- Chinese Sign ---
        val signoChino = getSignoChino(anioNacimiento)
        tvChinoNombre.text = signoChino
        val chinoImagenNombre = normalizarNombre(signoChino)
        val chinoDrawableId = resources.getIdentifier(chinoImagenNombre, "drawable", packageName)
        if (chinoDrawableId != 0) {
            ivChinoImagen.setImageResource(chinoDrawableId)
        }
    }

    // Utility function to convert a string to a safe filename format (lowercase, no accents)
    private fun normalizarNombre(nombre: String): String {
        val normalized = Normalizer.normalize(nombre, Normalizer.Form.NFD)
        return normalized.replace("\\p{InCombiningDiacriticalMarks}+".toRegex(), "").toLowerCase()
    }

    private fun getSignoZodiacal(dia: Int, mes: Int): String {
        return when (mes) {
            1 -> if (dia < 20) "Capricornio" else "Acuario"
            2 -> if (dia < 19) "Acuario" else "Piscis"
            3 -> if (dia < 21) "Piscis" else "Aries"
            4 -> if (dia < 20) "Aries" else "Tauro"
            5 -> if (dia < 21) "Tauro" else "Géminis"
            6 -> if (dia < 21) "Géminis" else "Cáncer"
            7 -> if (dia < 23) "Cáncer" else "Leo"
            8 -> if (dia < 23) "Leo" else "Virgo"
            9 -> if (dia < 23) "Virgo" else "Libra"
            10 -> if (dia < 23) "Libra" else "Escorpio"
            11 -> if (dia < 22) "Escorpio" else "Sagitario"
            12 -> if (dia < 22) "Sagitario" else "Capricornio"
            else -> ""
        }
    }

    private fun getSignoChino(anio: Int): String {
        if (anio < 1900) return ""
        val animales = arrayOf("Rata", "Buey", "Tigre", "Conejo", "Dragón", "Serpiente", "Caballo", "Cabra", "Mono", "Gallo", "Perro", "Cerdo")
        val anioBase = 1900 // Año de la Rata
        val anioNormalizado = anio - anioBase
        val indiceAnimal = anioNormalizado % 12
        return animales[indiceAnimal]
    }
}