package br.edu.iftm.pdm_formulario_boas_vindas

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.ImageView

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

        val editTextNome = findViewById<EditText>(R.id.textBox_nome)
        val buttonEnviar = findViewById<Button>(R.id.bot_enviar)
        val textBoasVindas = findViewById<TextView>(R.id.text_boasvindas)
        val imageAvatar = findViewById<ImageView>(R.id.img_avatar)

        textBoasVindas.visibility = android.view.View.GONE
        imageAvatar.visibility = android.view.View.GONE

        // Configurar o listener de clique do botão
        buttonEnviar.setOnClickListener {
            val nome = editTextNome.text.toString().trim()

            if (nome.isNotEmpty()) {
                // Exibir a mensagem de boas-vindas com o nome digitado
                textBoasVindas.text = "Olá, $nome!"

                // Tornar os elementos visíveis
                textBoasVindas.visibility = android.view.View.VISIBLE
                imageAvatar.visibility = android.view.View.VISIBLE
            } else {
                // Se não houver nome digitado, mostrar mensagem padrão
                textBoasVindas.text = "Olá, visitante!"

                // Tornar os elementos visíveis
                textBoasVindas.visibility = android.view.View.VISIBLE
                imageAvatar.visibility = android.view.View.VISIBLE
            }
        }
    }
}