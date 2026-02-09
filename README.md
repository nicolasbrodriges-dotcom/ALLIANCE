# ALLIANCE (Android nativo em Kotlin)

Aplicativo Android nativo para gestão de ministério/banda com autenticação, eventos/ensaios, repertório, chat em tempo real, painel administrativo e notificações. Projeto em **Kotlin + MVVM + Hilt + Firebase**.

## Stack e arquitetura
- Kotlin, Android SDK 34 (compile/target), minSdk 24.
- MVVM + Repositórios + UseCases (Clean-ish).
- Hilt para DI.
- Firebase: Auth, Firestore, Storage, FCM.
- WorkManager para lembretes locais (fallback quando Cloud Functions não estiver configurado).
- UI em XML, foco minimalista com paleta:
  - Preto `#000000`
  - Laranja `#FF6600`
  - Branco `#FFFFFF`

## Estrutura principal
- `app/src/main/java/br/alliance/app/data`: modelos e repositórios Firebase.
- `app/src/main/java/br/alliance/app/ui`: telas e ViewModels (`auth`, `event`, `songs`, `chat`, `admin`, `home`).
- `app/src/main/java/br/alliance/app/notifications`: FCM + worker de lembrete.
- `firestore.rules` e `storage.rules`: regras de segurança de exemplo.

## Setup rápido
1. Abra o projeto no Android Studio (Giraffe+).
2. Crie projeto Firebase e habilite:
   - Authentication (Email/Senha)
   - Firestore
   - Storage
   - Cloud Messaging
3. Copie o arquivo real para:
   - `app/google-services.json`
   - **INSERIR google-services.json real aqui** (não versionar credenciais).
4. Publique regras:
   - `firebase deploy --only firestore:rules`
   - `firebase deploy --only storage`
5. Rode o app:
   - `gradle assembleDebug` (ou pelo Android Studio)

## Modelo de dados Firestore
- `users/{uid}`: `{ email, role: "admin"|"membro", displayName }`
- `events/{id}` e `rehearsals/{id}`:
  - `id, title, datetime(ISO), location, songs[], pdfs[], createdBy`
  - `attendees.{uid} = {status:"confirmo"|"nao_vou", justification?, timestamp, viewed}`
- `songs/{id}`:
  - `title, author, audioUrl, pdfUrl, finished, createdBy, createdAt`
- `chats/{bandId}/messages/{id}`:
  - `senderUid, text, mediaUrl?, mediaType?, timestamp, readBy[]`
- `adminLogs/{id}`:
  - `action, actorUid, targetId, timestamp`

## Roles e permissões
- `admin`: cria/edita/exclui eventos/ensaios/repertório e gerencia usuários/notificações.
- `membro`: leitura e confirmação de presença.
- Cadastro restrito ao admin: tela admin registra pedido em `pendingUsers` e log em `adminLogs`.

## Upload e validações
- Áudio/PDF com limite de 20MB (frontend + `storage.rules`).
- Upload com Storage e URLs persistidas no Firestore.

## Notificações e lembretes
- FCM recebe payload com `type` (`event`, `ensaio`, `news`), remetente e mensagem.
- Fallback local com WorkManager para lembrete quando item não foi visto.
- Recomendado para produção: Cloud Functions para reenvio a cada 2h (até 3 vezes) validando `attendees.{uid}.viewed` no backend.

## Build de APK
- Debug: `gradle assembleDebug`
- Release: `gradle assembleRelease`
- Exportação: `./export-apk`

## Assinatura (exemplo)
1. Gere keystore:
   - `keytool -genkeypair -v -storetype PKCS12 -keystore keystore/alliance-release.jks -alias alliance -keyalg RSA -keysize 2048 -validity 10000`
2. Execute:
   - `./release-signing.sh`

## Testes
- Unit: `gradle test`
- UI (Espresso): `gradle connectedAndroidTest`

## CI opcional
Exemplo simples (GitHub Actions) pode executar `assembleDebug`, `test` e publicar artefatos APK.

## Mockups (telas principais)
- ![Login](docs/mockups/login.svg)
- ![Tela Inicial](docs/mockups/home.svg)
- ![Evento Detalhe](docs/mockups/evento.svg)
- ![Repertório](docs/mockups/repertorio.svg)
- ![Chat](docs/mockups/chat.svg)
- ![Painel Admin](docs/mockups/admin.svg)

## Segurança
- Não embutir chaves, segredos ou tokens no código.
- Use `google-services.sample.json` como referência estrutural sem dados reais.

