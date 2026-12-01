# Arquitetura do aplicativo

O WasteLess é um cliente Android nativo em Java 17 (5.714 linhas em 29 classes) apoiado em serviços gerenciados do Firebase como backend serverless e na API pública ViaCEP para consulta de endereços via Retrofit 2.

## Visão geral dos componentes

```mermaid
flowchart LR
    subgraph Android["Aplicativo Android (com.guilhermeweber.wasteless)"]
        Entrada["Entrada e Cadastro\nSplashActivity, AutentificacaoActivity\nCadastrosUsuariosActivity, CadastroEnderecoActivity"]
        Cliente["Fluxo Cliente (tipo U)\nHomeActivity, CardapioActivity, PagamentoActivity\nFavoritosActivity, PedidoUsuarioActivity, ConfigUsuarioActivity"]
        Empresa["Fluxo Empresa (tipo E)\nEmpresaActivity, NovoProdutoEmpresaActivity\nPedidoActivity, ConfigEmpresaActivity"]
        Helpers["Helpers e Serviço\nConfigFirebase, RESTService, Mascara\nPermissoes, MyFirebaseMessagingService"]
    end

    subgraph Cloud["Serviços externos"]
        Auth["Firebase Authentication\nE-mail e senha"]
        RTDB["Firebase Realtime Database\nÁrvore JSON em tempo real"]
        Storage["Firebase Storage\nFotos de perfil, loja e produtos"]
        FCM["Firebase Cloud Messaging\nNotificações push"]
        ViaCEP["ViaCEP REST API\nhttps://viacep.com.br/"]
    end

    Entrada --> Auth
    Entrada --> RTDB
    Entrada --> ViaCEP
    Cliente --> RTDB
    Cliente --> Storage
    Empresa --> RTDB
    Empresa --> Storage
    FCM --> Helpers
```

## Inventário das 14 Activities

### Autenticação e cadastro (detalhes em [autenticacao.md](autenticacao.md))

| Activity | Layout | Responsabilidade |
| --- | --- | --- |
| `SplashActivity` | `activity_splash.xml` | Tela de abertura (`3 s`); redireciona sessões ativas via `Usuario.redirectUser()` |
| `AutentificacaoActivity` | `activity_autentificacao.xml` | Login por e-mail/senha (`signInWithEmailAndPassword`) e atalho para cadastro |
| `CadastrosUsuariosActivity` | `activity_cadastros_usuarios.xml` | Etapa 1 do cadastro: validação de campos, termos e criação de conta no Firebase Auth |
| `CadastroEnderecoActivity` | `activity_cadastro_endereco.xml` | Etapa 2 do cadastro: busca de endereço por CEP (ViaCEP), chave Pix para empresas e gravação em `usuarios/{uid}` e `empresa/{uid}` |

### Fluxo do cliente (`tipo = "U"`)

| Activity | Layout | Responsabilidade |
| --- | --- | --- |
| `HomeActivity` | `activity_home.xml` | Lista empresas cadastradas (`AdapterEmpresa`) com busca por nome ou bairro via `MaterialSearchView` |
| `CardapioActivity` | `activity_cardapio.xml` | Exibe produtos da empresa (`AdapterProduto`), favoritos, dados de contato (e-mail, endereço, WhatsApp) e carrinho em `pedido_usuario` |
| `PagamentoActivity` | `activity_pagamento.xml` | Seleção de método (cartão ou Pix simulado), confirmação (`Pedido.confirmar()`) e remoção do rascunho (`Pedido.remover()`) |
| `FavoritosActivity` | `activity_favoritos.xml` | Lista estabelecimentos salvos em `usuarios/{uid}/empresasFavoritas` |
| `PedidoUsuarioActivity` | `activity_pedido.xml` | Histórico de pedidos concluídos em `pedido_usuario_terminado/{uid}` |
| `ConfigUsuarioActivity` | `activity_config_usuario.xml` | Edição de dados cadastrais e upload da foto de perfil para o Firebase Storage |

### Fluxo da empresa (`tipo = "E"`)

| Activity | Layout | Responsabilidade |
| --- | --- | --- |
| `EmpresaActivity` | `activity_empresa.xml` | Painel principal da loja: lista o próprio cardápio (`produto/{idEmpresa}`) e permite remover itens |
| `NovoProdutoEmpresaActivity` | `activity_novo_produto_empresa.xml` | Cadastro de produto com nome, descrição, preço, tipo/tamanho do pacote, janela de retirada e upload de foto |
| `PedidoActivity` | `activity_pedido.xml` | Fila de pedidos recebidos (`pedido/{idEmpresa}`) com atualização de status via `Pedido.atualizarStatus()` |
| `ConfigEmpresaActivity` | `activity_config_empresa.xml` | Edição dos dados da loja, endereço, chave Pix e imagem exibida aos clientes |

## Camada de apoio (`helper`, `adapter`, `listener`)

- **`ConfigFirebase`:** fornece instâncias singleton de `DatabaseReference`, `FirebaseAuth` e `StorageReference`.
- **`RESTService`:** interface Retrofit (`@GET("{cep}/json/")`) que desserializa respostas do ViaCEP no modelo `CEP`.
- **`MyFirebaseMessagingService`:** subclasse de `FirebaseMessagingService` (`directBootAware="true"`) que exibe notificações recebidas em um `NotificationChannel` e abre `SplashActivity` ao toque.
- **`Mascara` e `Permissoes`:** aplicação de máscaras em campos de entrada e solicitação de permissões em tempo de execução (`READ_EXTERNAL_STORAGE` / `READ_MEDIA_IMAGES` / `POST_NOTIFICATIONS`).
- **`AdapterEmpresa`, `AdapterProduto`, `AdapterPedido` e `RecyclerItemClickListener`:** vinculação das listas de estabelecimentos, produtos e pedidos aos `RecyclerView` com tratamento de clique simples e longo.

## Ciclo de vida de um pedido

```mermaid
sequenceDiagram
    participant C as Cliente (CardapioActivity / PagamentoActivity)
    participant DB as Firebase Realtime Database
    participant E as Empresa (PedidoActivity)

    C->>DB: Pedido.salvar() -> pedido_usuario/{idEmpresa}/{idUsuario}
    C->>DB: Pedido.confirmar() -> pedido/{idEmpresa}/{idPedido}
    C->>DB: Pedido.confirmar() -> pedido_usuario_terminado/{idUsuario}/{idPedido}
    C->>DB: Pedido.remover() -> remove pedido_usuario/{idEmpresa}/{idUsuario}
    E->>DB: Lê pedido/{idEmpresa} em tempo real
    E->>DB: Pedido.atualizarStatus() -> atualiza campo status em pedido/{idEmpresa}/{idPedido}
```

## Pontos de atenção técnicos

Além das observações específicas de sessão listadas em [autenticacao.md](autenticacao.md#pontos-de-atenção):

- **Activity declarada sem arquivo-fonte:** `AndroidManifest.xml` declara `.activity.activity.MapsActivity`, classe não presente no diretório `java/` na versão entregue (a busca por localização utiliza o filtro por bairro em `HomeActivity`).
- **Atualização de status apenas no nó da empresa:** `Pedido.atualizarStatus()` atualiza o campo `status` em `pedido/{idEmpresa}/{idPedido}`, mas não replica a alteração para `pedido_usuario_terminado/{idUsuario}/{idPedido}`.
- **Canais de notificação e strings de exemplo no FCM:** `MyFirebaseMessagingService` mantém identificadores de canal e título padrão (`"My channel ID"`, `"My new notification"`) do exemplo oficial do Firebase Messaging e dispara um `Toast` na thread principal ao receber mensagens em primeiro plano.
- **Regras de segurança do Firebase:** o repositório não versiona `database.rules.json` nem `storage.rules`; ao configurar um projeto Firebase próprio, defina regras que restrinjam escrita por `auth.uid`.
