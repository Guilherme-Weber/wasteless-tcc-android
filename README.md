<div align="center">
  <img src="docs/logo.png" alt="Logo do WasteLess" width="160" />
  <h1>WasteLess</h1>
  <p><strong>Aplicativo Android em Java com Firebase que conecta panificadoras e padarias a consumidores para a venda de produtos excedentes a preços reduzidos.</strong></p>

  <p>
    <a href="https://github.com/Guilherme-Weber/wasteless-tcc-android/releases/latest"><img src="https://img.shields.io/github/v/release/Guilherme-Weber/wasteless-tcc-android?style=flat-square&label=vers%C3%A3o" alt="Última versão" /></a>
    <img src="https://img.shields.io/badge/Android-8.0%2B%20(API%2026%E2%80%9334)-3DDC84?style=flat-square" alt="Android 8.0+" />
    <img src="https://img.shields.io/badge/Java-17-007396?style=flat-square" alt="Java 17" />
    <img src="https://img.shields.io/badge/Firebase-Auth%20%7C%20RTDB%20%7C%20Storage%20%7C%20FCM-FFCA28?style=flat-square" alt="Firebase" />
    <img src="https://img.shields.io/badge/UNIFACEAR-TCC%20(2023)-2E7D32?style=flat-square" alt="UNIFACEAR TCC 2023" />
  </p>
</div>

Desenvolvido como Trabalho de Conclusão de Curso (TCC) em Sistemas de Informação no Centro Universitário UNIFACEAR (2023), o WasteLess permite que panificadoras anunciem excedentes diários em pacotes (*bags*) com preço reduzido e horário de retirada definido, enquanto clientes pesquisam estabelecimentos por nome ou bairro, montam o carrinho e acompanham seus pedidos. A base soma 29 arquivos Java (5.714 linhas), 14 `Activities`, 19 layouts XML, 10 menus e integração com Firebase (Auth, Realtime Database, Storage, Messaging e Analytics) e ViaCEP, empacotados no APK `WasteLess-v1.0.1.apk` (`8,21 MiB`).

## Telas do aplicativo

| Login | Home (cliente) | Cardápio | Carrinho |
| :---: | :---: | :---: | :---: |
| <img src="docs/screenshots/01-login.png" alt="Tela de login do WasteLess" width="180" /> | <img src="docs/screenshots/04-home-cliente.png" alt="Tela inicial do cliente" width="180" /> | <img src="docs/screenshots/06-cardapio.png" alt="Cardápio da panificadora" width="180" /> | <img src="docs/screenshots/07-carrinho.png" alt="Carrinho de compras" width="180" /> |

<details>
<summary><strong>Mais capturas de tela: cadastro, perfil empresa, cadastro de produto e configurações</strong></summary>

| Cadastro | Endereço (empresa) | Menu do cliente | Home (empresa) |
| :---: | :---: | :---: | :---: |
| <img src="docs/screenshots/02-cadastro-usuario.png" alt="Cadastro de usuário" width="180" /> | <img src="docs/screenshots/03-cadastro-endereco-empresa.png" alt="Cadastro de endereço da empresa" width="180" /> | <img src="docs/screenshots/05-home-cliente-menu.png" alt="Menu lateral do cliente" width="180" /> | <img src="docs/screenshots/08-home-empresa.png" alt="Tela inicial da empresa" width="180" /> |

| Cadastro de produto | Configuração (cliente) | Configuração (empresa) |
| :---: | :---: | :---: |
| <img src="docs/screenshots/09-cadastro-produto.png" alt="Cadastro de produto pela empresa" width="180" /> | <img src="docs/screenshots/10-config-usuario.png" alt="Configurações do cliente" width="180" /> | <img src="docs/screenshots/11-config-empresa.png" alt="Configurações da empresa" width="180" /> |

Os protótipos iniciais de interface criados no Canva permanecem disponíveis em [docs/prototipos/](docs/prototipos/).

</details>

## Proposta e comparativo de mercado

Panificadoras e padarias acumulam excedentes diários que perdem janela comercial no dia seguinte e enfrentam restrições sanitárias para doação. No estudo de concorrência do TCC ([docs/requisitos.md](docs/requisitos.md)), o WasteLess foi posicionado especificamente para panificadoras com transparência sobre os itens ofertados:

| Critério | WasteLess | B4Waste | Food To Save | Refood |
| --- | --- | --- | --- | --- |
| Segmento principal | Panificadoras e padarias | Supermercados e hortifrutis | Padarias, restaurantes, hotéis e mercados | Restaurantes |
| Visibilidade do conteúdo do pacote | Exibe nome, descrição, tipo e tamanho do pacote | Produtos próximos ao vencimento | Sacola surpresa (conteúdo oculto) | Informa apenas tipo de proteína |
| Retirada e contato | Horário de retirada, e-mail, endereço e WhatsApp | Retirada ou entrega | Retirada ou entrega | Retirada ou entrega |
| Pagamento na versão TCC | Cartão ou Pix simulado no app | Gateway integrado | Gateway integrado | Gateway integrado |

## Funcionalidades por perfil

| Perfil (`usuarios/{uid}/tipo`) | Capacidades implementadas |
| --- | --- |
| **Cliente (`"U"`)** | Cadastro e login com Firebase Authentication; listagem de estabelecimentos com busca por nome ou bairro (`HomeActivity`); visualização de cardápio e horário de retirada (`CardapioActivity`); carrinho e pagamento simulado em cartão ou Pix (`PagamentoActivity`); histórico de pedidos (`PedidoUsuarioActivity`); estabelecimentos favoritos (`FavoritosActivity`); contato por e-mail, endereço e WhatsApp; edição de perfil e foto (`ConfigUsuarioActivity`) |
| **Empresa (`"E"`)** | Cadastro com preenchimento automático de endereço via ViaCEP e chave Pix (`CadastroEnderecoActivity`); cadastro, edição e remoção de produtos com nome, descrição, tipo, tamanho do pacote, preço, janela de retirada e imagem (`NovoProdutoEmpresaActivity` e `EmpresaActivity`); recebimento e confirmação de pedidos (`PedidoActivity`); edição do perfil público e foto da loja (`ConfigEmpresaActivity`) |

## Requisitos

| Componente | Requisito | Observações |
| --- | --- | --- |
| Dispositivo / Emulador | Android 8.0 (API 26) ou superior | `compileSdk 34`, `targetSdk 34`, `buildToolsVersion '35.0.0 rc3'`. |
| IDE / JDK | Android Studio e JDK 17 | Compatibilidade configurada em `JavaVersion.VERSION_17`. |
| Backend Firebase | Projeto próprio no Firebase Console | Requer Authentication (e-mail/senha), Realtime Database e Storage configurados via `app/google-services.json`. |

## Instalação e compilação

### APK pronto (demonstração)

Baixe `WasteLess-v1.0.1.apk` (`8,21 MiB`) na página de [Releases](https://github.com/Guilherme-Weber/wasteless-tcc-android/releases/latest). O pacote é assinado com a chave de debug e requer permissão para instalar aplicativos de fontes desconhecidas.

### Compilação a partir do código-fonte

```powershell
git clone https://github.com/Guilherme-Weber/wasteless-tcc-android.git
cd wasteless-tcc-android
```

1. Crie um projeto no [Firebase Console](https://console.firebase.google.com/), ative **Authentication** (provedor E-mail/Senha), **Realtime Database** e **Storage**.
2. Registre um aplicativo Android com o pacote `com.guilhermeweber.wasteless`, baixe o `google-services.json` e salve em `app/google-services.json` (use [app/google-services.json.example](app/google-services.json.example) como referência; o arquivo real fica fora do versionamento).
3. Abra o projeto no Android Studio ou compile o APK pelo terminal:

```powershell
.\gradlew.bat assembleDebug
```

## Tecnologias

| Categoria | Bibliotecas e versões (`app/build.gradle`) |
| --- | --- |
| Plataforma e linguagem | Java 17, AndroidX AppCompat `1.7.0`, Material Components `1.12.0`, ConstraintLayout `2.1.4`, CardView `1.0.0` |
| Backend Firebase | Firebase BoM `33.1.2`: Auth `23.0.0`, Realtime Database `21.0.0`, Storage `21.0.0`, Messaging `24.0.0`, Analytics `22.0.2` |
| Rede, imagens e mapas | Retrofit `2.11.0` + `converter-gson:2.11.0` (ViaCEP), Picasso `2.71828`, Google Play Services Maps `19.0.0` |
| Componentes de UI | MaterialSearchView `v1.2.0`, CircleImageView `3.1.0`, CurrencyEditText `2.0.2`, MaskEditText `1.1.1`, `input-mask-android:7.2.4`, `spots-dialog:1.1` |

## Documentação

| Documento | Conteúdo |
| --- | --- |
| [docs/arquitetura.md](docs/arquitetura.md) | Arquitetura Android + Firebase + ViaCEP, inventário das 14 `Activities`, fluxo de pedidos e pontos de atenção técnicos |
| [docs/autenticacao.md](docs/autenticacao.md) | Fluxo detalhado de login, cadastro em duas etapas, redirecionamento por perfil, exceções do Firebase e pontos de atenção |
| [docs/modelo-de-dados.md](docs/modelo-de-dados.md) | Estrutura NoSQL em árvore do Firebase Realtime Database (`usuarios`, `empresa`, `produto`, `pedido*`, `empresasFavoritas`) e Firebase Storage |
| [docs/requisitos.md](docs/requisitos.md) | Síntese do TCC: comparativo de mercado, requisitos (RF01–RF12, RNF01–RNF06), regras de negócio (RN01–RN04) e rastreabilidade |
| [docs/artigo-tcc-wasteless.docx](docs/artigo-tcc-wasteless.docx) | Artigo original do TCC completo (UNIFACEAR, 2023) |
| [docs/apresentacao-wasteless.pptx](docs/apresentacao-wasteless.pptx) | Apresentação inicial do projeto |
| [docs/business-model-canvas.pdf](docs/business-model-canvas.pdf) | Business Model Canvas em PDF (também em [docs/diagramas/](docs/diagramas/)) |

## Estrutura do repositório

```text
wasteless-tcc-android/
├── app/
│   ├── google-services.json.example            Modelo do arquivo de configuração do Firebase
│   └── src/main/
│       ├── java/com/guilhermeweber/wasteless/activity/
│       │   ├── activity/                       14 Activities (fluxo de entrada, cliente e empresa)
│       │   ├── adapter/                        3 Adapters de RecyclerView (Empresa, Produto, Pedido)
│       │   ├── helper/                         ConfigFirebase, Mascara, MyFirebaseMessagingService, Permissoes, RESTService
│       │   ├── listener/                       RecyclerItemClickListener
│       │   └── model/                          6 modelos (Usuario, Empresa, Produto, Pedido, ItemPedido, CEP)
│       ├── res/                                19 layouts XML, 10 menus XML, drawables e ícones
│       └── AndroidManifest.xml
├── docs/
│   ├── arquitetura.md                          Arquitetura, Activities e integrações
│   ├── autenticacao.md                         Fluxo de autenticação e sessão (preservado)
│   ├── modelo-de-dados.md                      Árvore NoSQL do Realtime Database e Storage
│   ├── requisitos.md                           Requisitos, concorrência e rastreabilidade
│   ├── artigo-tcc-wasteless.docx               Artigo completo do TCC (UNIFACEAR, 2023)
│   ├── apresentacao-wasteless.pptx             Slides originais
│   ├── business-model-canvas.pdf               Business Model Canvas original
│   ├── diagramas/                              Casos de uso, árvore do banco e BM Canvas
│   ├── prototipos/                             9 telas de protótipo (Canva)
│   └── screenshots/                            11 capturas reais do aplicativo
├── build.gradle
└── README.md
```

## Créditos acadêmicos

- **Autores:** Francyane Bárbara de Campos Viana e Guilherme da Luz Weber (Sistemas de Informação)
- **Orientador:** Prof. Rafael do Carmo Kerneski
- **Instituição:** Centro Universitário UNIFACEAR — Trabalho de Conclusão de Curso (2023)
