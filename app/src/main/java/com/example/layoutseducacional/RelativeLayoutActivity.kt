package com.example.layoutseducacional

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

/**
 * RelativeLayoutActivity - Demonstração de RelativeLayout
 *
 * RelativeLayout posiciona elementos em relação uns aos outros:
 * - Relação com o pai (alignParentTop, alignParentBottom, etc.)
 * - Relação com outros elementos (layout_below, layout_toRightOf, etc.)
 * - Centralização (centerInParent, centerHorizontal, centerVertical)
 *
 * Atributos principais:
 * - android:layout_alignParentTop: alinha ao topo do pai
 * - android:layout_alignParentBottom: alinha ao fundo do pai
 * - android:layout_alignParentLeft: alinha à esquerda do pai
 * - android:layout_alignParentRight: alinha à direita do pai
 * - android:layout_centerInParent: centraliza no pai
 * - android:layout_below: posiciona abaixo de outro elemento
 * - android:layout_toRightOf: posiciona à direita de outro elemento
 * - android:layout_above: posiciona acima de outro elemento
 * - android:layout_toLeftOf: posiciona à esquerda de outro elemento
 *
 * @author Manus AI
 * @version 1.0
 */
class RelativeLayoutActivity : AppCompatActivity() {

    // Referência ao botão de voltar
    private lateinit var btnBack: Button

    /**
     * onCreate - Inicializa a Activity
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Define o layout XML para esta Activity
        setContentView(R.layout.activity_relative_layout)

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
        btnBack = findViewById(R.id.btn_back_relative)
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
     * Notas sobre RelativeLayout:
     *
     * 1. POSICIONAMENTO RELATIVO AO PAI
     *    - alignParentTop: alinha ao topo
     *    - alignParentBottom: alinha ao fundo
     *    - alignParentLeft: alinha à esquerda
     *    - alignParentRight: alinha à direita
     *    - centerInParent: centraliza
     *
     * 2. POSICIONAMENTO RELATIVO A OUTROS ELEMENTOS
     *    - layout_below="@id/elemento": abaixo do elemento
     *    - layout_above="@id/elemento": acima do elemento
     *    - layout_toRightOf="@id/elemento": à direita do elemento
     *    - layout_toLeftOf="@id/elemento": à esquerda do elemento
     *    - layout_alignTop="@id/elemento": alinha o topo
     *    - layout_alignBottom="@id/elemento": alinha o fundo
     *
     * 3. MARGENS
     *    - android:layout_margin: margem em todos os lados
     *    - android:layout_marginLeft: margem à esquerda
     *    - android:layout_marginRight: margem à direita
     *    - android:layout_marginTop: margem acima
     *    - android:layout_marginBottom: margem abaixo
     *
     * 4. VANTAGENS
     *    - Fácil de entender visualmente
     *    - Bom para layouts com poucos elementos
     *    - Permite posicionamento preciso
     *
     * 5. DESVANTAGENS
     *    - Pode ser complexo com muitos elementos
     *    - Difícil de manter em layouts grandes
     *    - Menos responsivo que ConstraintLayout
     *
     * 6. PERFORMANCE
     *    - Uma passagem de medição (melhor que LinearLayout aninhado)
     *    - Mas mais lento que ConstraintLayout
     */
}
