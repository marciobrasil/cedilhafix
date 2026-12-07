# Play Store — CedilhaFix

## Ficha do app

- **Nome:** CedilhaFix
- **Pacote:** `com.marci.cedilha`
- **Versão:** 1.0.0 (versionCode 1)
- **Categoria:** Ferramentas
- **Preço:** grátis
- **Anúncios:** não
- **Compras no app:** não
- **Login:** não
- **E-mail de contato:** marciobrasil@gmail.com
- **Política de privacidade:** https://marciobrasil.github.io/cedilhafix/privacy.html

## Descrição curta (até 80 caracteres)

Corrige o ç no teclado físico do Android. Sem root.

## Descrição completa

O CedilhaFix corrige o ç no teclado físico do Android.

Em teclados com layout Inglês (EUA), estilo internacional, o Android
transforma `' + c` em `ć` (c com acento agudo). No Windows, a mesma
sequência produz `ç`. O CedilhaFix usa um serviço de acessibilidade mínimo
para trocar `ć` por `ç` nos campos de texto, sem mexer no resto da
acentuação.

- Funciona com teclado físico Bluetooth ou USB.
- Mantém á, é, ã, ê e as aspas simples funcionando.
- Não tem permissão de internet.
- Não coleta, armazena nem compartilha dados.
- Ignora campos de senha.

Como ativar:

1. Abra o CedilhaFix.
2. Leia o aviso e marque o consentimento.
3. Toque em “Abrir acessibilidade” e ative o serviço CedilhaFix.

Limitações: alguns editores, terminais e campos de senha bloqueiam ações de
acessibilidade; nesses casos a troca pode não acontecer.

Privacidade: o app não coleta dados. Veja a política completa no link abaixo.

## Declaração de AccessibilityService (Play Console)

- **O app é uma ferramenta de acessibilidade para deficiência?** Não.
- **Não marcar `isAccessibilityTool=true`.**
- **Recurso principal que usa a API:** corrigir o caractere `ć` para `ç`
  em campos de texto, para usuários de teclado físico com layout EUA
  internacional.
- **Por que a API é necessária:** o keymap do Android compõe `ć` por Unicode e
  não permite a exceção `agudo + c = ç` sem quebrar `agudo + a = á`. A API de
  acessibilidade é usada para observar mudanças de texto e fazer uma
  substituição determinística, local e sem transmissão de dados.
- **Vídeo de demonstração:** mostrar o app abrindo, o aviso, a ativação em
  Acessibilidade e a digitação de `' + c` em um campo de texto.

## Data safety

- Nenhum dado coletado.
- Nenhum dado compartilhado.
- Nenhum dado processado fora do dispositivo.

## Recursos da ficha

- Ícone: 512 x 512 PNG.
- Gráfico de destaque: 1024 x 500 PNG/JPG.
- Capturas de tela: pelo menos 2, mostrando a tela inicial e o app funcionando.
- Não usar capturas falsas; mostrar a interface real.

## Checklist de publicação

- [ ] Configurar os secrets do GitHub Actions (`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`).
- [ ] Criar a tag `v1.0.0` e o Release com o APK.
- [ ] Ativar o GitHub Pages em **Settings > Pages > Source: main /docs**.
- [ ] Criar o app no Play Console com o pacote `com.marci.cedilha`.
- [ ] Enviar o AAB `CedilhaFix-1.0.0.aab`.
- [ ] Preencher a declaração de AccessibilityService e anexar o vídeo.
- [ ] Preencher Data safety, classificação de conteúdo e público-alvo.
- [ ] Rodar o teste fechado (12 testadores por 14 dias, se a conta for nova).
- [ ] Promover para produção.
