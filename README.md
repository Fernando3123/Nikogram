# Nikogram

**Nikogram** é um cliente Android de código aberto baseado no **[Nekogram](https://github.com/Nekogram/Nekogram)** (que por sua vez é baseado no cliente oficial do **[Telegram para Android](https://github.com/DrKLO/Telegram)**).

Todos os créditos originais de arquitetura, recursos base e identidade visual pertencem ao **Telegram** e ao **Nekogram** (`@Duang` e colaboradores).

## Recursos Adicionados no Nikogram

- **Bloqueio Absoluto (`Configurações Nikogram > Conversa > Bloqueio absoluto`)**:
  Quando ativado, usuários bloqueados desaparecem por completo do aplicativo:
  - Mensagens enviadas ou encaminhadas por usuários bloqueados são removidas em grupos e chats.
  - Pré-visualizações de respostas (incluindo citações, respostas externas e stories), mensagens fixadas e pré-visualizações na lista de chats/arquivados não exibem conteúdo de usuários bloqueados.
  - Conversas diretas com usuários bloqueados ficam ocultas da lista de chats.
  - Usuários bloqueados e suas mensagens são filtrados das buscas locais, buscas em chats, buscas globais, buscas recentes e sugestões de menção (`@`).
  - Notificações e downloads automáticos de mídia desses usuários são bloqueados.

- **Bloquear Busca Global (`Configurações Nikogram > Geral > Bloquear busca global`)**:
  Oculta resultados de descoberta global (canais públicos, grupos públicos, bots globais, postagens públicas por hashtag, sugestões patrocinadas e usuários fora dos seus chats), mantendo a busca local nos seus chats e contatos.

## Créditos e Projeto Base

- **Base do fork**: [Nekogram](https://github.com/Nekogram/Nekogram) (licenciado sob GNU GPL v2+)
- **Cliente base**: [Telegram for Android](https://github.com/DrKLO/Telegram)
- **Site oficial do Nekogram**: https://nekogram.app
- **Canal do Nekogram**: https://t.me/nekoupdates

## Como hospedar no GitHub e compilar via GitHub Actions

1. Crie um novo repositório no seu GitHub (ex: `https://github.com/<seu-usuario>/Nikogram.git`).
2. Configure o remoto `origin` no seu repositório local (o remoto `upstream` já aponta para o Nekogram):
   ```bash
   git remote add origin https://github.com/<seu-usuario>/Nikogram.git
   git add -A
   git commit -m "Nikogram initial fork setup"
   git push -u origin main
   ```
3. No GitHub, vá em **Settings > Secrets and variables > Actions** do seu repositório e adicione os segredos necessários:
   - **Obrigatórios para funcionar na API do Telegram** (obtenha em https://my.telegram.org):
     - `API_ID`
     - `API_HASH`
   - **Opcionais** (para assinatura de release própria, Firebase push e Sentry; se omitidos, o workflow compila normalmente com assinatura de debug e stub do `google-services.json`):
     - `KEYSTORE_JKS` (keystore `.jks` codificado em base64)
     - `KEYSTORE_PASSWORD`
     - `KEY_ALIAS`
     - `KEY_PASSWORD`
     - `GOOGLE_SERVICES_JSON` (`google-services.json` para `app.nikogram.messenger` codificado em base64)
     - `SENTRY_DSN`, `SENTRY_PROPERTIES`, `MAPS_API_KEY`, `HELPER_BOT_ID`, `HELPER_BOT_USERNAME`
4. A compilação é iniciada automaticamente ao fazer `push` na branch `main` ou manualmente na aba **Actions > Build > Run workflow**. Os APKs gerados ficam disponíveis nos artefatos da execução (ou em **Releases** ao enviar uma tag `v*`).

## Compilação Local (opcional)

1. Inicialize os submódulos: `git submodule update --init --recursive --depth=1`
2. Preencha `apiId` e `apiHash` (e dados de assinatura, se desejar) no arquivo `local.properties` na raiz.
3. Forneça `TMessagesProj_App/google-services.json` para o package `app.nikogram.messenger` (e `app.nikogram.messenger.beta` para debug).
4. Execute `./gradlew :TMessagesProj_App:assembleRelease`.
