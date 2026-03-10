# Contribuindo para o Projeto Layouts Educacional

Este documento fornece diretrizes para estudantes que desejam contribuir com melhorias, correções ou novos exemplos ao projeto.

## 🎯 Como Contribuir

### 1. Reportar Bugs

Se encontrar um bug, abra uma issue com:
- Descrição clara do problema
- Passos para reproduzir
- Comportamento esperado vs. atual
- Screenshots ou logs (se aplicável)

### 2. Sugerir Melhorias

Sugestões são bem-vindas! Descreva:
- O que você gostaria de adicionar/melhorar
- Por que seria útil
- Exemplos de como seria usado

### 3. Enviar Código

#### Preparação
1. Faça um fork do repositório
2. Crie uma branch para sua feature: `git checkout -b feature/sua-feature`
3. Faça commits com mensagens claras: `git commit -m "Adiciona exemplo de..."`
4. Push para a branch: `git push origin feature/sua-feature`
5. Abra um Pull Request

#### Padrões de Código

**Kotlin:**
```kotlin
// Use nomes descritivos
private lateinit var btnExample: Button

// Adicione comentários em português
// Explique o "porquê", não apenas o "o quê"
override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_example)
}
```

**XML:**
```xml
<!-- Use comentários para explicar layouts complexos -->
<LinearLayout
    android:id="@+id/main_container"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical">
    <!-- Conteúdo aqui -->
</LinearLayout>
```

#### Checklist Antes de Enviar

- [ ] Código segue os padrões do projeto
- [ ] Comentários estão em português
- [ ] Strings estão externalizadas em `strings.xml`
- [ ] Testou em pelo menos um dispositivo/emulador
- [ ] Sem erros de compilação
- [ ] Sem warnings desnecessários
- [ ] Atualizou a documentação se necessário

### 4. Adicionar Novos Exemplos

Se quiser adicionar um novo exemplo de layout:

1. **Crie uma nova Activity**
   ```kotlin
   class ExemploActivity : AppCompatActivity() {
       // Implemente com comentários didáticos
   }
   ```

2. **Crie o layout XML**
   ```xml
   <!-- res/layout/activity_exemplo.xml -->
   ```

3. **Adicione strings**
   ```xml
   <!-- res/values/strings.xml -->
   <!-- res/values-pt/strings.xml -->
   <!-- res/values-en/strings.xml -->
   ```

4. **Registre no AndroidManifest.xml**
   ```xml
   <activity
       android:name=".ExemploActivity"
       android:exported="false"
       android:label="@string/exemplo_title" />
   ```

5. **Adicione botão na MainActivity**
   ```xml
   <Button
       android:id="@+id/btn_exemplo"
       android:text="@string/btn_exemplo" />
   ```

6. **Atualize o README.md**

## 📋 Estrutura de Commits

Use mensagens claras e descritivas:

```
Adiciona exemplo de [tipo de layout]

- Descreve o que foi adicionado
- Explica a utilidade educacional
- Menciona qualquer dependência ou requisito
```

Exemplos:
- `Adiciona exemplo de ConstraintLayout com chains`
- `Corrige bug no RelativeLayout`
- `Melhora comentários em LinearLayoutActivity`

## 🌍 Tradução

Se quiser adicionar um novo idioma:

1. Crie `res/values-[código_idioma]/strings.xml`
2. Copie todas as strings de `res/values/strings.xml`
3. Traduza para o novo idioma
4. Atualize o README.md

Exemplo para Espanhol:
```xml
<!-- res/values-es/strings.xml -->
<resources>
    <string name="app_name">Layouts Educativo</string>
    <!-- Mais strings... -->
</resources>
```

## 🧪 Testando

Antes de enviar um Pull Request:

1. **Compile o projeto**
   ```bash
   ./gradlew build
   ```

2. **Execute em um emulador**
   - Teste todas as Activities
   - Teste a navegação
   - Teste em diferentes tamanhos de tela

3. **Teste a internacionalização**
   - Mude o idioma do dispositivo
   - Verifique se as strings aparecem corretamente

## 📚 Recursos para Contribuidores

- [Documentação Android](https://developer.android.com/)
- [Kotlin Documentation](https://kotlinlang.org/docs/)
- [Material Design Guidelines](https://material.io/design/)
- [Git Documentation](https://git-scm.com/doc)

## ❓ Dúvidas?

- Abra uma issue com a tag `[Dúvida]`
- Consulte a documentação do projeto
- Revise exemplos existentes

## 📝 Licença

Ao contribuir, você concorda que suas contribuições serão licenciadas sob a mesma licença do projeto.

---

**Obrigado por contribuir!** 🎉

Suas contribuições ajudam a tornar este material educacional melhor para todos os estudantes.
