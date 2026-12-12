# Nikogram

**Nikogram** é um cliente customizado do Telegram para Android, baseado no **[Nekogram](https://github.com/Nekogram/Nekogram)**, pensado para acabar com a dor de cabeça de lidar com trolls, spam e pessoas indesejadas na internet.

No cliente padrão do Telegram, bloquear alguém não impede que você continue esbarrando na pessoa o tempo todo em grupos — seja em mensagens, citações, prévias de conversa ou resultados de busca. O foco do Nikogram é devolver a tranquilidade ao seu uso diário: quem você bloqueia simplesmente **deixa de existir** no aplicativo.

---

## O que o Nikogram adiciona

### Bloqueio Absoluto
Ativado em **Configurações Nikogram > Conversa > Bloqueio absoluto**:
- **Silêncio total em grupos e chats:** mensagens enviadas ou encaminhadas por usuários bloqueados são completamente removidas.
- **Zero prévias ou citações:** respostas e citações de terceiros a mensagens de bloqueados não exibem bloco de prévia nem abrem ao tocar.
- **Mensagens fixadas inteligentes:** se a mensagem fixada atual for de um usuário bloqueado, a barra exibe automaticamente a mensagem fixada anterior.
- **Lista de conversas limpa:** chats diretos com bloqueados ficam ocultos e prévias da última mensagem na lista de grupos/arquivados não mostram conteúdo deles.
- **Sem rastros:** filtra usuários bloqueados e suas mensagens de buscas locais e em grupos, buscas recentes, menções (`@`), lista de membros, mídia compartilhada, indicadores de *"digitando..."*, notificações e downloads automáticos.

### Bloquear Busca Global
Ativado em **Configurações Nikogram > Geral > Bloquear busca global**:
- Desativa resultados de descoberta global (canais públicos, grupos, bots, postagens por hashtag e resultados patrocinados), mantendo apenas a busca nos seus próprios chats e contatos.

### Base Nekogram
Inclui todos os recursos originais do **Nekogram** (tradutor integrado, personalização de interface e menus, melhorias de chat e privacidade) com identidade visual preservada.

---

## Compilação

1. Clone com submódulos: `git clone --recursive --shallow-submodules https://github.com/Fernando3123/Nikogram.git`
2. Defina `apiId` e `apiHash` (obtidos em https://my.telegram.org) em `local.properties` na raiz do projeto.
3. Adicione `TMessagesProj_App/google-services.json` para o pacote `app.nikogram.messenger`.
4. Compile com `./gradlew :TMessagesProj_App:assembleRelease`.

---

## Créditos e Licença

- **Fork baseado em:** [Nekogram](https://github.com/Nekogram/Nekogram) (criado por `@Duang` — [nekogram.app](https://nekogram.app))
- **Cliente original:** [Telegram for Android](https://github.com/DrKLO/Telegram)
- **Licença:** GNU GPL v2 ou posterior (veja [LICENSE](LICENSE)).
