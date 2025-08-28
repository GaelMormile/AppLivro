package br.edu.fatecpg.applivros

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.content.Intent

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTitulo = findViewById<EditText>(R.id.edt_titulo)
        val etAutor = findViewById<EditText>(R.id.edt_autor)
        val btnCadastrar = findViewById<Button>(R.id.btn_cadastrar_livro)

        btnCadastrar.setOnClickListener {
            val titulo = etTitulo.text.toString()
            val autor = etAutor.text.toString()

            val intent = Intent(this, DetalhesLivroActivity::class.java)
            intent.putExtra("titulo", titulo)
            intent.putExtra("autor", autor)
            startActivity(intent)
        }
    }
}