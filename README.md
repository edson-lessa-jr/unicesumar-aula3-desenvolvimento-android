# Layouts Educacional - Projeto Android em Kotlin

Um projeto educacional completo para aprender sobre layouts no Android, desenvolvido em Kotlin com exemplos práticos de LinearLayout, RelativeLayout, ConstraintLayout e ListView com Adapter.

## 🎓 Informações Acadêmicas
- **Instituição**: UNICESUMAR
- **Disciplina**: Desenvolvimento de Aplicações Android
- **Ciclo**: 51
- **Professor**: Edson Orivaldo Lessa Junior

## 📱 Características

- ✅ **LinearLayout**: Organização sequencial de elementos (vertical/horizontal)
- ✅ **RelativeLayout**: Posicionamento relativo entre elementos
- ✅ **ConstraintLayout**: Restrições flexíveis e responsivas
- ✅ **ListView com Adapter**: Exibição de listas com dados dinâmicos
- ✅ **Internacionalização**: Suporte para Português (PT-BR) e Inglês (EN)
- ✅ **Comentários Didáticos**: Código totalmente comentado em português
- ✅ **Estrutura Educacional**: Exemplos claros e bem organizados

## 🎯 Objetivos de Aprendizado

Este projeto atende aos 4 pontos principais:

### 1. Estrutura Mínima
- `res/layout/activity_main.xml` - Layout principal
- `res/values/strings.xml` - Strings externalizadas
- Uso de `android:id` e referência com `@+id/...`
- `layout_width` / `layout_height` (match_parent, wrap_content)
- TextView e Button para validar fluxo

### 2. Tipos de Layouts
- **LinearLayout**: Sequência horizontal/vertical
- **RelativeLayout**: Relações "ao lado / abaixo / alinhado"
- **ConstraintLayout**: Restrições e alinhamento flexível

### 3. Foco em RelativeLayout
- Exemplos práticos de posicionamento relativo
- Atributos como `layout_below`, `layout_toRightOf`, `centerInParent`
- Demonstração visual com múltiplos elementos

### 4. Layouts e Listas
- ListView com ArrayAdapter
- Reutilização de views (view recycling)
- Listeners para interação com itens

## 📁 Estrutura do Projeto

```
LayoutsEducacional/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/layoutseducacional/
│   │   │   ├── MainActivity.kt
│   │   │   ├── LinearLayoutActivity.kt
│   │   │   ├── RelativeLayoutActivity.kt
│   │   │   ├── ConstraintLayoutActivity.kt
│   │   │   └── ListViewActivity.kt
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml
│   │   │   │   ├── activity_linear_layout.xml
│   │   │   │   ├── activity_relative_layout.xml
│   │   │   │   ├── activity_constraint_layout.xml
│   │   │   │   ├── activity_list_view.xml
│   │   │   │   └── list_item.xml
│   │   │   ├── values/
│   │   │   │   └── strings.xml (Português)
│   │   │   ├── values-pt/
│   │   │   │   └── strings.xml (Português)
│   │   │   └── values-en/
│   │   │       └── strings.xml (Inglês)
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
└── README.md
```

## 🚀 Como Usar

### Pré-requisitos
- Android Studio 4.0 ou superior
- SDK Android 24 (API 24) ou superior
- Kotlin 1.7 ou superior

### Instalação

1. Clone o repositório:
```bash
git clone https://github.com/seu-usuario/LayoutsEducacional.git
cd LayoutsEducacional
```

2. Abra o projeto no Android Studio:
   - File → Open → Selecione a pasta LayoutsEducacional

3. Sincronize o Gradle:
   - Android Studio sincronizará automaticamente
   - Ou use: Build → Make Project

4. Execute no emulador ou dispositivo:
   - Run → Run 'app'
   - Ou pressione Shift + F10

## 📚 Conteúdo Educacional

### MainActivity
- Navegação entre diferentes tipos de layouts
- Uso de Intent para iniciar Activities
- Listeners de clique em botões

### LinearLayoutActivity
- Orientação vertical e horizontal
- Uso de `layout_weight` para distribuição de espaço
- Gravity e layout_gravity

### RelativeLayoutActivity
- Posicionamento relativo ao pai
- Posicionamento relativo a outros elementos
- Centralização e alinhamento

### ConstraintLayoutActivity
- Restrições (constraints) básicas
- Bias para posicionamento fino
- Vantagens de performance

### ListViewActivity
- ArrayAdapter para dados simples
- Listeners para clique em itens
- View recycling e performance

## 🌍 Internacionalização

O projeto suporta dois idiomas:

- **Português (PT-BR)**: Padrão
  - `res/values-pt/strings.xml`
  - `res/values/strings.xml`

- **Inglês (EN)**:
  - `res/values-en/strings.xml`

Para alterar o idioma do dispositivo:
- Configurações → Idioma e região → Selecione o idioma

## 💡 Conceitos-Chave

### IDs e Referências
```xml
<!-- Definindo um ID -->
<Button
    android:id="@+id/btn_exemplo"
    ... />

<!-- Referenciando em Kotlin -->
val btn = findViewById<Button>(R.id.btn_exemplo)

<!-- Referenciando em XML -->
<TextView
    android:layout_below="@id/btn_exemplo"
    ... />
```

### Layout Width/Height
```xml
<!-- match_parent: ocupa todo o espaço disponível -->
android:layout_width="match_parent"

<!-- wrap_content: ajusta ao conteúdo -->
android:layout_height="wrap_content"

<!-- Valor fixo em dp (density-independent pixels) -->
android:layout_width="100dp"
```

### LinearLayout Weight
```xml
<!-- Distribui espaço proporcionalmente -->
<LinearLayout
    android:orientation="horizontal">
    <View
        android:layout_width="0dp"
        android:layout_height="match_parent"
        android:layout_weight="1" />
    <View
        android:layout_width="0dp"
        android:layout_height="match_parent"
        android:layout_weight="2" />
</LinearLayout>
```

### RelativeLayout Positioning
```xml
<!-- Relativo ao pai -->
android:layout_alignParentTop="true"
android:layout_centerInParent="true"

<!-- Relativo a outro elemento -->
android:layout_below="@id/outro_elemento"
android:layout_toRightOf="@id/outro_elemento"
```

### ConstraintLayout Constraints
```xml
<!-- Restrições básicas -->
app:layout_constraintTop_toTopOf="parent"
app:layout_constraintBottom_toBottomOf="parent"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintEnd_toEndOf="parent"

<!-- Bias para posicionamento fino -->
app:layout_constraintHorizontal_bias="0.3"
app:layout_constraintVertical_bias="0.7"
```

## 🎓 Exercícios Propostos

1. **Modifique o LinearLayout**
   - Altere a orientação de vertical para horizontal
   - Experimente diferentes valores de weight

2. **Customize o RelativeLayout**
   - Adicione mais elementos
   - Posicione-os em diferentes relações

3. **Crie um ConstraintLayout Customizado**
   - Implemente um layout mais complexo
   - Use chains para distribuir espaço

4. **Estenda o ListView**
   - Crie um adapter customizado
   - Adicione mais dados e funcionalidades

## 📖 Recursos Adicionais

- [Documentação Android Layouts](https://developer.android.com/guide/topics/ui/declaring-layout)
- [LinearLayout Documentation](https://developer.android.com/reference/android/widget/LinearLayout)
- [RelativeLayout Documentation](https://developer.android.com/reference/android/widget/RelativeLayout)
- [ConstraintLayout Guide](https://developer.android.com/training/constraint-layout)
- [ListView Documentation](https://developer.android.com/reference/android/widget/ListView)

## 🤝 Contribuindo

Sugestões e melhorias são bem-vindas! Sinta-se livre para:
- Reportar bugs
- Sugerir novos exemplos
- Melhorar a documentação
- Adicionar mais idiomas

## 📄 Licença

Este projeto é fornecido como material educacional. Sinta-se livre para usar, modificar e compartilhar com fins educacionais.

## 👨‍🏫 Autor

**Prof. Edson Orivaldo Lessa Junior**
Desenvolvido como material educacional para a disciplina de Desenvolvimento de Aplicações Android na UniCesumar.

---

**Versão**: 1.0  
**Última atualização**: 2026-03-09  
**Linguagem**: Kotlin + XML  
**Nível**: Iniciante/Intermediário
