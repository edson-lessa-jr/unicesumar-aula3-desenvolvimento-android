# 🔧 Solução Rápida - Erro de Gradle

## Se você recebeu erro: "Unable to load class 'org.gradle.api.internal.HasConvention'"

Siga **EXATAMENTE** estes passos:

## ✅ Solução em 3 Passos

### Passo 1: Feche TUDO
- Feche o Android Studio completamente
- Aguarde 10 segundos

### Passo 2: Limpe o Cache (CRÍTICO)

**Windows (Command Prompt como Admin):**
```bash
rmdir /s /q %USERPROFILE%\.gradle
rmdir /s /q %USERPROFILE%\.android
cd LayoutsEducacional
rmdir /s /q build
rmdir /s /q app\build
```

**Mac/Linux (Terminal):**
```bash
rm -rf ~/.gradle
rm -rf ~/.android
cd LayoutsEducacional
rm -rf build
rm -rf app/build
```

### Passo 3: Abra Novamente
1. Abra o Android Studio
2. Abra o projeto `LayoutsEducacional`
3. Clique em `File → Sync Now`
4. **Aguarde completamente** (pode levar 10-20 minutos)

## ✨ Se Funcionar

Você verá "Gradle sync finished" sem erros.

## ❌ Se Ainda Não Funcionar

### Opção A: Invalidar Cache do Android Studio

1. Feche o Android Studio
2. Delete a pasta `.android`:
   - **Windows**: `C:\Users\[seu-usuario]\.android`
   - **Mac/Linux**: `~/.android`
3. Abra o Android Studio novamente
4. Clique em `File → Sync Now`

### Opção B: Reiniciar o Computador

Às vezes o Gradle fica travado na memória. Reiniciar resolve:

1. Feche o Android Studio
2. **Reinicie o computador**
3. Abra o Android Studio novamente
4. Clique em `File → Sync Now`

### Opção C: Usar Gradle Command Line

Abra um terminal/prompt na pasta do projeto e execute:

```bash
./gradlew clean
./gradlew build
```

## 📋 Versões Atualizadas (v6)

- **Gradle**: 8.5 (estável com Java 21)
- **Android Gradle Plugin**: 8.1.2
- **Kotlin**: 1.8.22
- **Java**: 21

---

**Se nada funcionar, tente a Opção B (reiniciar o computador).**

Geralmente resolve 99% dos problemas de Gradle! 🎉
