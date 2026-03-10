package com.example.layoutseducacional

import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * ListViewActivity - Demonstração de ListView com Adapter
 *
 * ListView exibe uma lista de itens usando um Adapter:
 * - O Adapter fornece os dados e o layout para cada item
 * - ListView reutiliza as views para melhor performance
 * - Ideal para listas grandes de dados
 *
 * Tipos de Adapter:
 * - ArrayAdapter: para arrays simples
 * - CursorAdapter: para dados de banco de dados
 * - BaseAdapter: classe base para adapters customizados
 *
 * @author Manus AI
 * @version 1.0
 */
class ListViewActivity : AppCompatActivity() {

    // Referências aos elementos da interface
    private lateinit var listView: ListView
    private lateinit var btnBack: Button
    private lateinit var adapter: ArrayAdapter<String>

    // Lista de dados para a ListView
    private val disciplinas = arrayOf(
        "Análise Preditiva",
        "Classificação de Dados",
        "Machine Learning",
        "Estatística Aplicada",
        "Visualização de Dados",
        "Banco de Dados"
    )

    /**
     * onCreate - Inicializa a Activity
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Define o layout XML para esta Activity
        setContentView(R.layout.activity_list_view)

        // Inicializa as views
        initializeViews()

        // Configura o adapter
        setupAdapter()

        // Configura os listeners
        setupClickListeners()
    }

    /**
     * initializeViews - Encontra as referências aos elementos
     */
    private fun initializeViews() {
        // Encontra a ListView pelo ID
        listView = findViewById(R.id.lv_items)

        // Encontra o botão de voltar pelo ID
        btnBack = findViewById(R.id.btn_back_list)
    }

    /**
     * setupAdapter - Configura o Adapter para a ListView
     *
     * O Adapter é responsável por:
     * 1. Fornecer os dados (array de disciplinas)
     * 2. Criar as views para cada item
     * 3. Atualizar as views com os dados
     */
    private fun setupAdapter() {
        // Cria um ArrayAdapter com:
        // - this: contexto (Activity)
        // - android.R.layout.simple_list_item_1: layout padrão para cada item
        // - disciplinas: array de dados
        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            disciplinas
        )

        // Define o adapter para a ListView
        // Agora a ListView exibe os itens do array
        listView.adapter = adapter
    }

    /**
     * setupClickListeners - Configura os listeners de clique
     */
    private fun setupClickListeners() {
        // Listener para clique em um item da ListView
        listView.setOnItemClickListener { parent, view, position, id ->
            // position: índice do item clicado (0, 1, 2, ...)
            // id: ID do item (geralmente igual a position)

            // Obtém o item clicado do array
            val selectedItem = disciplinas[position]

            // Exibe uma mensagem com o item selecionado
            Toast.makeText(
                this,
                "Selecionado: $selectedItem",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Listener para o botão de voltar
        btnBack.setOnClickListener {
            // finish() encerra a Activity e volta à anterior
            finish()
        }
    }

    /**
     * Notas sobre ListView e Adapter:
     *
     * 1. O QUE É UM ADAPTER?
     *    - Intermediário entre dados e ListView
     *    - Converte dados em views visíveis
     *    - Reutiliza views para performance
     *
     * 2. TIPOS DE ADAPTER
     *    - ArrayAdapter: para arrays simples (String, Integer, etc.)
     *    - CursorAdapter: para dados de banco de dados
     *    - BaseAdapter: classe base para adapters customizados
     *    - RecyclerView.Adapter: para RecyclerView (mais moderno)
     *
     * 3. COMO FUNCIONA
     *    1. Adapter recebe os dados (array)
     *    2. Adapter cria views usando o layout especificado
     *    3. Adapter popula as views com dados
     *    4. ListView exibe as views
     *    5. Quando o usuário rola, ListView reutiliza as views
     *
     * 4. PERFORMANCE
     *    - ListView reutiliza views (view recycling)
     *    - Apenas as views visíveis são criadas
     *    - Ideal para listas grandes
     *
     * 5. ALTERNATIVAS MODERNAS
     *    - RecyclerView: mais flexível e eficiente
     *    - Compose: nova forma de criar interfaces
     *
     * 6. CUSTOMIZAÇÃO
     *    - Para layouts customizados, crie um adapter que estende BaseAdapter
     *    - Implemente getView() para customizar cada item
     *    - Use ViewHolder pattern para melhor performance
     */
}
