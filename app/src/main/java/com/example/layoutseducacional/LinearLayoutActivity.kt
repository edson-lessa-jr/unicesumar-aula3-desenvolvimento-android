package com.example.layoutseducacional

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

/**
 * LinearLayoutActivity - Demonstração de LinearLayout
 *
 * LinearLayout organiza os elementos em uma sequência:
 * - Vertical: um embaixo do outro
 * - Horizontal: um ao lado do outro
 *
 * Atributos importantes:
 * - android:orientation: "vertical" ou "horizontal"
 * - android:layout_weight: distribui espaço disponível
 * - android:gravity: alinha conteúdo dentro do layout
 * - android:layout_gravity: alinha o próprio layout
 *
 * @author Manus AI
 * @version 1.0
 */
class LinearLayoutActivity : AppCompatActivity() {

    // Referência ao botão de voltar
    private lateinit var btnBack: Button

    /**
     * onCreate - Inicializa a Activity
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Define o layout XML para esta Activity
        setContentView(R.layout.activity_linear_layout)

        // Inicializa as views
        initializeViews()

        // Configura os listeners
        setupClickListeners()
    }

    /**
     * initializeViews - Encontra as referências aos elementos
     */
    private fun initializeViews() {
        // Encontra o botão de voltar pelo ID
        btnBack = findViewById(R.id.btn_back_linear)
    }

    /**
     * setupClickListeners - Configura os listeners de clique
     */
    private fun setupClickListeners() {
        // Quando o botão de voltar é clicado, finaliza esta Activity
        btnBack.setOnClickListener {
            // finish() encerra a Activity e volta à anterior
            finish()
        }
    }

    /**
     * Notas sobre LinearLayout:
     *
     * 1. ORIENTAÇÃO VERTICAL (android:orientation="vertical")
     *    - Os elementos são empilhados de cima para baixo
     *    - Exemplo: layout_height="wrap_content" para cada elemento
     *
     * 2. ORIENTAÇÃO HORIZONTAL (android:orientation="horizontal")
     *    - Os elementos são colocados lado a lado
     *    - Use layout_weight para distribuir espaço
     *
     * 3. LAYOUT_WEIGHT
     *    - Distribui espaço disponível proporcionalmente
     *    - Exemplo: 3 elementos com weight=1 cada ocupam 1/3 do espaço
     *    - Deve-se usar layout_width="0dp" ou layout_height="0dp"
     *
     * 4. GRAVITY vs LAYOUT_GRAVITY
     *    - gravity: alinha os filhos dentro do LinearLayout
     *    - layout_gravity: alinha o elemento em relação ao pai
     *
     * 5. PERFORMANCE
     *    - LinearLayout é simples e rápido
     *    - Evite aninhamentos profundos
     *    - Use ConstraintLayout para layouts complexos
     */
}
