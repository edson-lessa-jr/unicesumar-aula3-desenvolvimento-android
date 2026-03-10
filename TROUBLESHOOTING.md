# Guia de Troubleshooting - Layouts Educacional

Este documento fornece soluções para problemas comuns ao usar o projeto.

## 🔴 Erro: "Unable to find method 'org.gradle.api.artifacts.Dependency org.gradle.api.artifacts.dsl.DependencyHandler.module'"

### Causa
Versões incompatíveis do Gradle, plugins ou Kotlin.

### Solução

**Opção 1: Limpar Cache do Gradle (Recomendado)**

1. Feche o Android Studio completamente
2. Delete a pasta `.gradle` na sua máquina:
   - **Windows**: `C:\Users\[seu-usuario]\.gradle`
   - **Mac/Linux**: `~/.gradle`
3. Delete a pasta `build` do projeto:
   ```bash
   cd LayoutsEducacional
   rm -rf build
   rm -rf app/build
   ```
4. Abra o Android Studio novamente
5. Sincronize o Gradle: `Build → Sync Now`

**Opção 2: Reiniciar Gradle Daemon**

```bash
./gradlew --stop
./gradlew clean build
```

**Opção 3: Atualizar Gradle (se necessário)**

1. No Android Studio, vá para: `File → Project Structure`
2. Selecione `Project`
3. Mude `Gradle Version` para `8.0` ou superior
4. Clique `OK`

### Verificar Versões

Certifique-se de que você tem:
- **Android Studio**: 2022.3 ou superior
- **Gradle**: 8.0 ou superior
- **Kotlin**: 1.8.10 ou superior
- **Java**: 11 ou superior

---

## 🔴 Erro: "Gradle's dependency cache may be corrupt"

### Solução

```bash
# Parar todos os daemons Gradle
./gradlew --stop

# Limpar cache
./gradlew clean

# Sincronizar novamente
./gradlew sync
```

---

## 🔴 Erro: "Execution failed for task ':app:compileDebugKotlin'"

### Causa
Problema com compilação Kotlin ou versão incompatível.

### Solução

1. Verifique a versão do Kotlin em `build.gradle.kts`:
   ```kotlin
   kotlin("android") version "1.8.10" apply false
   ```

2. Limpe e reconstrua:
   ```bash
   ./gradlew clean build
   ```

3. Se persistir, atualize o Kotlin:
   - `File → Settings → Languages & Frameworks → Kotlin`
   - Clique `Update Kotlin Plugin`

---

## 🔴 Erro: "Unable to resolve dependency for ':app@debug/compileClasspath'"

### Causa
Dependências não encontradas ou versões incompatíveis.

### Solução

1. Verifique sua conexão com a internet
2. Sincronize o Gradle:
   ```bash
   ./gradlew --refresh-dependencies
   ```

3. Atualize o `build.gradle.kts` com versões compatíveis:
   ```kotlin
   implementation("androidx.core:core-ktx:1.10.1")
   implementation("androidx.appcompat:appcompat:1.6.1")
   ```

---

## 🔴 Erro: "Android resource linking failed"

### Causa
Problema com recursos XML (strings, layouts, etc.).

### Solução

1. Verifique se todos os IDs em XML são válidos:
   ```xml
   android:id="@+id/nome_valido"
   ```

2. Certifique-se de que não há caracteres especiais nos IDs

3. Limpe o projeto:
   ```bash
   ./gradlew clean
   ```

4. Reconstrua:
   ```bash
   ./gradlew build
   ```

---

## 🔴 Erro: "Manifest merger failed"

### Causa
Conflito no `AndroidManifest.xml`.

### Solução

1. Verifique se todas as Activities estão registradas:
   ```xml
   <activity
       android:name=".MainActivity"
       android:exported="true">
       <!-- ... -->
   </activity>
   ```

2. Certifique-se de que não há duplicatas

3. Sincronize o Gradle novamente

---

## 🟡 Aviso: "Deprecated API Usage"

### Solução

Atualize para as APIs mais recentes:

```kotlin
// ❌ Antigo
findViewById<Button>(R.id.btn).setOnClickListener { }

// ✅ Novo (com ViewBinding)
binding.btn.setOnClickListener { }
```

---

## 🟡 Aviso: "Kotlin Deprecation Warning"

### Solução

Atualize o Kotlin para a versão mais recente:

```bash
./gradlew wrapper --gradle-version 8.0
```

---

## 🔴 Erro: "Emulator won't start"

### Solução

1. Feche o Android Studio
2. Delete a pasta `.android`:
   - **Windows**: `C:\Users\[seu-usuario]\.android`
   - **Mac/Linux**: `~/.android`
3. Abra o Android Studio novamente
4. Crie um novo emulador: `Tools → Device Manager → Create Device`

---

## 🔴 Erro: "App crashes on startup"

### Causa
Problema na Activity ou layout.

### Solução

1. Verifique o Logcat:
   - `View → Tool Windows → Logcat`
   - Procure por `Exception` ou `Error`

2. Verifique se todos os IDs em `findViewById` existem:
   ```kotlin
   val btn = findViewById<Button>(R.id.btn_linear_layout)
   ```

3. Certifique-se de que o layout está correto:
   ```kotlin
   setContentView(R.layout.activity_main)
   ```

---

## 🔴 Erro: "Cannot resolve symbol 'R'"

### Causa
Recursos não foram compilados corretamente.

### Solução

1. Sincronize o Gradle:
   ```bash
   ./gradlew sync
   ```

2. Limpe o projeto:
   ```bash
   ./gradlew clean
   ```

3. Reconstrua:
   ```bash
   ./gradlew build
   ```

4. Se persistir, invalide o cache:
   - `File → Invalidate Caches → Invalidate and Restart`

---

## 📱 Problema: Layout não aparece corretamente no emulador

### Solução

1. Verifique o tamanho da tela do emulador
2. Teste em diferentes resoluções:
   - `Tools → Device Manager → Edit Device`
   - Mude o tamanho da tela

3. Use `match_parent` e `wrap_content` corretamente:
   ```xml
   android:layout_width="match_parent"
   android:layout_height="wrap_content"
   ```

---

## 📱 Problema: Strings não aparecem em outro idioma

### Solução

1. Verifique se o arquivo `strings.xml` existe:
   - `res/values-pt/strings.xml` (Português)
   - `res/values-en/strings.xml` (Inglês)

2. Mude o idioma do emulador:
   - `Settings → System → Languages & input → Languages`
   - Selecione o idioma desejado

3. Reinicie o app

---

## 🆘 Problema não listado aqui?

1. Verifique o Logcat para mensagens de erro
2. Consulte a [Documentação Android](https://developer.android.com/)
3. Abra uma issue no GitHub do projeto
4. Procure por soluções online com a mensagem de erro exata

---

## ✅ Checklist de Verificação

Se nada funcionar, verifique:

- [ ] Android Studio está atualizado
- [ ] SDK Android está instalado (API 24+)
- [ ] Java 11 ou superior está instalado
- [ ] Gradle 8.0 ou superior
- [ ] Kotlin 1.8.10 ou superior
- [ ] Conexão com internet está funcionando
- [ ] Espaço em disco disponível (>5GB)
- [ ] Nenhum antivírus bloqueando Gradle

---

**Última atualização**: 2026-03-09  
**Versão do Projeto**: 1.0
