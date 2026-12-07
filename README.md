# CedilhaFix

Corrige o cedilha em teclados físicos com layout **Inglês (EUA), estilo
internacional** no Android.

- Repositório: <https://github.com/marciobrasil/cedilhafix>
- Política de privacidade: <https://marciobrasil.github.io/cedilhafix/privacy.html>
- Downloads: <https://github.com/marciobrasil/cedilhafix/releases>

No Android, a tecla morta de apóstrofo + `c` produz `ć` (c com acento
agudo). No Windows, a mesma sequência produz `ç`. Este app usa um
`AccessibilityService` para trocar automaticamente `ć` por `ç` nos campos
de texto, sem mexer no resto da acentuação.

## O que ele faz

- `'` + `a` = `á`, `'` + `e` = `é` (o layout original continua igual)
- `'` + `c` = `ç` (o app troca o `ć` por `ç`)
- `~` + `a` = `ã`, `^` + `e` = `ê`
- `'` + espaço = `'`

O app não tem permissão de internet e não coleta, armazena nem envia dados.
Ele lê apenas o texto que muda no campo focado para fazer a troca.

## Limitações

- Funciona em campos de texto comuns (navegador, mensagens, configurações,
  notas).
- Alguns editores, terminais e campos de senha bloqueiam ações de
  acessibilidade; nesses casos a troca pode não acontecer.
- O app não altera o keymap do sistema; ele corrige o resultado depois que o
  caractere é inserido.

## Como compilar

Requisitos:

- JDK 17
- Android SDK com `platforms;android-35` e `build-tools;35.0.0`
- Gradle Wrapper incluído no repositório

```bash
./gradlew :app:assembleDebug
./gradlew :app:assembleRelease
./gradlew :app:bundleRelease
```

O AAB para a Play Store fica em:

`app/build/outputs/bundle/release/app-release.aab`

## Assinatura

Crie uma keystore de upload (guarde o arquivo e a senha; sem ela não dá para
publicar atualizações):

```bash
keytool -genkeypair -v   -keystore cedilha-release.keystore   -alias cedilha   -keyalg RSA -keysize 4096 -validity 10000
```

Copie `keystore.properties.example` para `keystore.properties` e preencha:

```properties
storeFile=/caminho/absoluto/cedilha-release.keystore
storePassword=...
keyAlias=cedilha
keyPassword=...
```

`keystore.properties` e a keystore **não** são versionados (veja
`.gitignore`). Para CI, o `app/build.gradle` também aceita as variáveis
`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS` e `KEY_PASSWORD`.

## GitHub Actions

- `android.yml`: compila o APK de debug em pushes e pull requests.
- `release.yml`: em tags `v*`, gera AAB e APK assinados usando os secrets
  `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS` e `KEY_PASSWORD`.

Para criar o `KEYSTORE_BASE64`:

```bash
base64 -w0 cedilha-release.keystore
```

## Play Store

Requisitos e observações:

- O app precisa **targetSdk 36** (Android 16) para novos envios desde 31/08/2026.
- O AAB assinado é o arquivo de upload.
- Como usa `AccessibilityService`, é obrigatório:
  - declarar o uso no Play Console (Policy > App content > Accessibility API);
  - mostrar o aviso de privacidade e consentimento **dentro do app** (a tela
    inicial já faz isso);
  - **não** marcar `isAccessibilityTool=true`, porque o app não é uma
    ferramenta para deficiência;
  - explicar no formulário por que a API é necessária e enviar um vídeo curto
    mostrando o app, a ativação do serviço e a digitação.
- A política do Google pode rejeitar usos de acessibilidade que não sejam
  claramente assistivos; mantenha a descrição honesta e o escopo mínimo.
- Contas pessoais novas podem precisar de um teste fechado com 12 testadores
  por 14 dias antes da produção.
- Alternativa sem risco de política: distribuir APK assinado pelo GitHub
  Releases e/ou F-Droid.

## Privacidade

Veja [PRIVACY.md](PRIVACY.md). Para a Play Store, publique uma URL de
política de privacidade (por exemplo, GitHub Pages usando `docs/privacy.html`).

## Licença

MIT. Veja [LICENSE](LICENSE).
