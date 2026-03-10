package com.example.layoutseducacional

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

/**
 * ConstraintLayoutActivity - Demonstração de ConstraintLayout
 *
 * ConstraintLayout usa restrições (constraints) para posicionar elementos:
 * - Mais flexível e responsivo que RelativeLayout
 * - Melhor performance que layouts aninhados
 * - Ideal para layouts complexos
 *
 * Atributos principais (namespace app):
 * - app:layout_constraintTop_toTopOf: restrição ao topo
 * - app:layout_constraintBottom_toBottomOf: restrição ao fundo
 * - app:layout_constraintLeft_toLeftOf: restrição à esquerda
 * - app:layout_constraintRight_toRightOf: restrição à direita
 * - app:layout_constraintStart_toStartOf: restrição ao início (RTL-aware)
 * - app:layout_constraintEnd_toEndOf: restrição ao fim (RTL-aware)
 * - app:layout_constraintHorizontal_bias: bias horizontal (0.0 a 1.0)
 * - app:layout_constraintVertical_bias: bias vertical (0.0 a 1.0)
 *
 * @author Manus AI
 * @version 1.0
 */
class ConstraintLayoutActivity : AppCompatActivity() {

    // Referência ao botão de voltar
    private lateinit var btnBack: Button

    /**
     * onCreate - Inicializa a Activity
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Define o layout XML para esta Activity
        setContentView(R.layout.activity_constraint_layout)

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
        btnBack = findViewById(R.id.btn_back_constraint)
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
     * Notas sobre ConstraintLayout:
     *
     * 1. RESTRIÇÕES BÁSICAS
     *    - Cada elemento precisa de pelo menos 2 restrições (horizontal e vertical)
     *    - Restrições definem a posição relativa ao pai ou a outros elementos
     *    - Exemplo: Top_toTopOf(parent) + Bottom_toBottomOf(parent) = centralizado verticalmente
     *
     * 2. BIAS (VIÉS)
     *    - Controla a posição dentro das restrições
     *    - Varia de 0.0 (início) a 1.0 (fim)
     *    - Exemplo: horizontalBias=0.3 posiciona 30% do início
     *
     * 3. CHAINS (CORRENTES)
     *    - Conecta múltiplos elementos com restrições bidirecionais
     *    - Distribui espaço entre elementos
     *    - Estilos: spread, spread_inside, packed
     *
     * 4. VANTAGENS
     *    - Layouts responsivos e flexíveis
     *    - Melhor performance que layouts aninhados
     *    - Fácil de usar com Android Studio visual editor
     *    - Suporta RTL (Right-to-Left) nativamente
     *
     * 5. DESVANTAGENS
     *    - Pode ser confuso para iniciantes
     *    - Requer namespace app: para atributos
     *    - Precisa da dependência androidx.constraintlayout
     *
     * 6. PERFORMANCE
     *    - Uma passagem de medição (muito eficiente)
     *    - Melhor que LinearLayout aninhado
     *    - Recomendado para layouts complexos
     *
     * 7. QUANDO USAR
     *    - Layouts complexos com muitos elementos
     *    - Layouts que precisam ser responsivos
     *    - Quando performance é crítica
     *    - Layouts que precisam suportar RTL
     */
}
