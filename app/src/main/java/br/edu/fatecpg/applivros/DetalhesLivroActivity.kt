package br.edu.fatecpg.applivros

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class DetalhesLivroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes_livro)

        val tvTitulo = findViewById<TextView>(R.id.tv_titulo_detalhe)
        val tvAutor = findViewById<TextView>(R.id.tv_autor_detalhe)

        val titulo = intent.getStringExtra("titulo")
        val autor = intent.getStringExtra("autor")

        tvTitulo.text = "Título: $titulo"
        tvAutor.text = "Autor: $autor"
    }
}