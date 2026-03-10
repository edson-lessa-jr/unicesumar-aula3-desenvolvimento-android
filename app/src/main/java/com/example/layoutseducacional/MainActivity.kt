package com.example.layoutseducacional

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

/**
 * MainActivity - Tela Principal
 *
 * Esta é a Activity principal do aplicativo educacional de Layouts.
 * Aqui o usuário pode escolher qual tipo de layout deseja explorar.
 *
 * Conceitos abordados:
 * - Uso de IDs para referenciar elementos do layout
 * - Click listeners em botões
 * - Navegação entre Activities usando Intent
 * - Ciclo de vida da Activity (onCreate)
 *
 * @author Manus AI
 * @version 1.0
 */
class MainActivity : AppCompatActivity() {

    // Variáveis para armazenar referências aos botões
    private lateinit var btnLinearLayout: Button
    private lateinit var btnRelativeLayout: Button
    private lateinit var btnConstraintLayout: Button
    private lateinit var btnListView: Button

    /**
     * onCreate - Método chamado quando a Activity é criada
     *
     * Este é o primeiro método do ciclo de vida da Activity.
     * Aqui inicializamos a interface e configuramos os listeners dos botões.
     *
     * @param savedInstanceState Bundle contendo o estado anterior (se houver)
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Define qual layout XML será usado para esta Activity
        // activity_main.xml contém a interface visual
        setContentView(R.layout.activity_main)

        // Inicializa as referências aos botões usando findViewById
        // findViewById busca o elemento no layout pelo ID (@+id/...)
        initializeViews()

        // Configura os listeners para cada botão
        setupClickListeners()
    }

    /**
     * initializeViews - Inicializa as referências aos elementos da interface
     *
     * Usa findViewById para obter referências aos botões definidos no XML.
     * Estes IDs devem corresponder aos IDs definidos em activity_main.xml
     */
    private fun initializeViews() {
        // Encontra o botão LinearLayout pelo ID
        btnLinearLayout = findViewById(R.id.btn_linear_layout)

        // Encontra o botão RelativeLayout pelo ID
        btnRelativeLayout = findViewById(R.id.btn_relative_layout)

        // Encontra o botão ConstraintLayout pelo ID
        btnConstraintLayout = findViewById(R.id.btn_constraint_layout)

        // Encontra o botão ListView pelo ID
        btnListView = findViewById(R.id.btn_list_view)
    }

    /**
     * setupClickListeners - Configura os listeners de clique para os botões
     *
     * Cada botão, quando clicado, inicia uma nova Activity correspondente.
     * Usamos Intent para navegar entre Activities.
     */
    private fun setupClickListeners() {
        // Listener para o botão LinearLayout
        btnLinearLayout.setOnClickListener {
            // Cria um Intent para iniciar a Activity LinearLayoutActivity
            // Intent(contexto, classe destino)
            val intent = Intent(this, LinearLayoutActivity::class.java)

            // Inicia a Activity
            startActivity(intent)
        }

        // Listener para o botão RelativeLayout
        btnRelativeLayout.setOnClickListener {
            val intent = Intent(this, RelativeLayoutActivity::class.java)
            startActivity(intent)
        }

        // Listener para o botão ConstraintLayout
        btnConstraintLayout.setOnClickListener {
            val intent = Intent(this, ConstraintLayoutActivity::class.java)
            startActivity(intent)
        }

        // Listener para o botão ListView
        btnListView.setOnClickListener {
            val intent = Intent(this, ListViewActivity::class.java)
            startActivity(intent)
        }
    }

    /**
     * onResume - Método chamado quando a Activity volta a estar visível
     *
     * Útil para recarregar dados ou atualizar a interface
     */
    override fun onResume() {
        super.onResume()
        // Aqui você poderia atualizar a interface se necessário
    }

    /**
     * onPause - Método chamado quando a Activity perde o foco
     *
     * Útil para salvar dados ou pausar operações
     */
    override fun onPause() {
        super.onPause()
        // Aqui você poderia salvar dados ou pausar operações
    }
}
