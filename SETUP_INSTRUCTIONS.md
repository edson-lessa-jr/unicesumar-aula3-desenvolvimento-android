# Instruções de Configuração - Layouts Educacional

## ✅ Versão Atualizada para Java 21 e Gradle 9.0.0

Este projeto agora é compatível com:
- **Java 21** (versão mais recente)
- **Gradle 9.0.0** (versão mais recente)
- **Android Gradle Plugin 8.2.0**
- **Kotlin 1.9.20**

## 🚀 Instruções Rápidas

### Passo 1: Extraia o Projeto
Descompacte o arquivo `LayoutsEducacional_v4.zip`

### Passo 2: Abra no Android Studio
1. Abra o Android Studio
2. Clique em `File → Open`
3. Selecione a pasta `LayoutsEducacional`
4. Clique `OK`

### Passo 3: Sincronize o Gradle
1. Aguarde o Android Studio carregar completamente
2. Clique em `File → Sync Now`
3. **Aguarde COMPLETAMENTE** (pode levar 5-15 minutos na primeira vez)
4. Você verá "Gradle sync finished" na parte inferior

### Passo 4: Execute o App
1. Crie um emulador (se não tiver):
   - `Tools → Device Manager → Create Device`
   - Selecione "Pixel 4" ou similar
   - Selecione "Android 12" ou superior
   - Clique `Finish`

2. Execute o app:
   - `Run → Run 'app'`
   - Selecione o emulador
   - Clique `OK`

## ✅ Se Funcionou

Você verá a tela principal do app com 4 botões:
- LinearLayout
- RelativeLayout
- ConstraintLayout
- ListView com Adapter

## ❌ Se Receber Erro de Gradle

### Erro: "Cannot sync the project"

**Solução:**
1. Clique em `File → Invalidate Caches`
2. Selecione `Invalidate and Restart`
3. Aguarde reiniciar
4. Clique em `File → Sync Now` novamente

### Erro: "Gradle download failed"

**Solução:**
1. Verifique sua conexão com a internet
2. Clique em `File → Sync Now` novamente
3. Se persistir, delete a pasta `.gradle`:
   - **Windows**: `C:\Users\[seu-usuario]\.gradle`
   - **Mac/Linux**: `~/.gradle`

### Erro: "Cannot find symbol 'R'"

**Solução:**
1. Clique em `Build → Clean Project`
2. Clique em `Build → Rebuild Project`
3. Aguarde terminar

## 📋 Requisitos

- **Android Studio**: 2023.1 ou superior
- **Java**: 21 (incluído no Android Studio)
- **Android SDK**: API 24 (Android 7.0) ou superior
- **Gradle**: 9.0.0 (incluído no projeto)

## 🌐 Configuração de Proxy (se necessário)

Se você está atrás de um proxy corporativo:

1. `File → Settings → Appearance & Behavior → System Settings → HTTP Proxy`
2. Selecione `Manual proxy configuration`
3. Configure com os dados do seu proxy
4. Clique `OK`

## 📞 Dúvidas Frequentes

### P: Preciso instalar Java separadamente?
**R:** Não! O Android Studio já inclui Java 21. Você não precisa instalar nada adicional.

### P: Quanto tempo leva a primeira sincronização?
**R:** Geralmente 5-15 minutos, dependendo da sua internet. Seja paciente!

### P: Posso usar em um dispositivo real?
**R:** Sim! Conecte o dispositivo via USB e selecione-o em `Run → Run 'app'`.

### P: Como mudo o idioma do app?
**R:** Mude o idioma do emulador em `Settings → System → Languages & input → Languages`.

### P: Posso adicionar novos layouts?
**R:** Sim! Veja o arquivo `CONTRIBUTING.md` para instruções.

## 🎯 Próximos Passos

1. **Explore os exemplos** de cada layout
2. **Modifique o código** para aprender
3. **Adicione novos exemplos** (veja CONTRIBUTING.md)
4. **Compartilhe no GitHub** com seus colegas

## 📚 Recursos Adicionais

- [Documentação Android](https://developer.android.com/)
- [Kotlin Documentation](https://kotlinlang.org/docs/)
- [Material Design](https://material.io/design/)
- [Gradle Documentation](https://gradle.org/documentation/)

## 🆘 Ainda Precisa de Ajuda?

1. Verifique o arquivo `TROUBLESHOOTING.md`
2. Consulte a [Documentação Android](https://developer.android.com/)
3. Procure por "Android Gradle Plugin 8.2.0" online
4. Abra uma issue no GitHub

---

**Última atualização**: 2026-03-09  
**Versão**: 4.0  
**Java**: 21  
**Gradle**: 9.0.0
