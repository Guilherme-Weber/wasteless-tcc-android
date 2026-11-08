<p align="center">
  <img src="docs/logo.png" alt="WasteLess" width="180">
</p>

<h1 align="center">WasteLess</h1>

<p align="center">
  Aplicativo Android que conecta panificadoras e padarias a consumidores para a venda de produtos excedentes a preços reduzidos.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&logoColor=white" alt="Android 8.0+">
  <img src="https://img.shields.io/badge/Java-17-007396?logo=openjdk&logoColor=white" alt="Java 17">
  <img src="https://img.shields.io/badge/Firebase-Backend-FFCA28?logo=firebase&logoColor=black" alt="Firebase">
  <img src="https://img.shields.io/badge/versão-1.0.1-informational" alt="Versão 1.0.1">
</p>

---

## Sobre o projeto

Trabalho de Conclusão de Curso (TCC) do curso de **Sistemas de Informação** do Centro Universitário **UNIFACEAR**.

Panificadoras e padarias lidam diariamente com produtos que não podem mais ser comercializados no dia seguinte e, por questões legais, também não podem ser doados, o que gera desperdício e perda de receita. O **WasteLess** propõe uma solução: os estabelecimentos anunciam seus excedentes em "pacotes" (*bags*) a preços reduzidos, e os clientes consultam a disponibilidade, fazem pedidos e retiram os produtos no horário definido pelo estabelecimento.

O resultado é menos desperdício de alimentos, receita adicional para os estabelecimentos e produtos mais acessíveis para os consumidores.

📄 O artigo completo está disponível em [`docs/artigo-tcc-wasteless.docx`](docs/artigo-tcc-wasteless.docx).

## Funcionalidades

**Cliente**
- Cadastro e login com e-mail e senha
- Listagem dos estabelecimentos cadastrados, com busca por nome ou bairro
- Visualização do cardápio, das informações e do horário de retirada dos produtos
- Carrinho de compras e pagamento integrado (Mercado Pago)
- Histórico de pedidos
- Estabelecimentos favoritos
- Contato com o estabelecimento (e-mail, endereço e WhatsApp)

**Empresa**
- Cadastro com preenchimento automático de endereço via CEP (ViaCEP) e chave Pix
- Cadastro, edição e remoção de produtos (nome, descrição, tipo, tamanho do pacote, preço, horário de retirada e imagem)
- Recebimento e confirmação de pedidos
- Configuração do perfil e da imagem exibida aos clientes

## Screenshots

| Login | Home (cliente) | Cardápio | Carrinho |
|:---:|:---:|:---:|:---:|
| <img src="docs/screenshots/01-login.png" width="180"> | <img src="docs/screenshots/04-home-cliente.png" width="180"> | <img src="docs/screenshots/06-cardapio.png" width="180"> | <img src="docs/screenshots/07-carrinho.png" width="180"> |

| Cadastro | Home (empresa) | Cadastro de produto | Configurações |
|:---:|:---:|:---:|:---:|
| <img src="docs/screenshots/02-cadastro-usuario.png" width="180"> | <img src="docs/screenshots/08-home-empresa.png" width="180"> | <img src="docs/screenshots/09-cadastro-produto.png" width="180"> | <img src="docs/screenshots/11-config-empresa.png" width="180"> |

Demais telas em [`docs/screenshots`](docs/screenshots). Os protótipos iniciais estão em [`docs/prototipos`](docs/prototipos).

## Tecnologias

| Categoria | Ferramentas |
|---|---|
| Linguagem / IDE | Java 17, Android Studio |
| Plataforma | Android (minSdk 26, targetSdk 34) |
| Backend | Firebase Authentication, Realtime Database, Storage, Cloud Messaging e Analytics |
| APIs externas | Mercado Pago (checkout), ViaCEP (consulta de endereço), Google Maps |
| Bibliotecas | Retrofit 2, Picasso, MaterialSearchView, CircleImageView, CurrencyEditText, MaskEditText, input-mask-android, Spots-dialog |
| Modelagem | Canva, Lucidchart |

## Modelagem

### Requisitos funcionais

| ID | Descrição |
|---|---|
| RF01 | Permitir que usuários e empresas se cadastrem e realizem login. |
| RF02 | Exibir a lista de alimentos disponíveis para pedido. |
| RF04 | Permitir selecionar itens, adicioná-los ao carrinho, escolher a forma de pagamento e efetuar o pedido. |
| RF05 | Disponibilizar o e-mail e o endereço da empresa ao cliente. |
| RF06 | Permitir visualizar os estabelecimentos cadastrados. |
| RF07 | Permitir visualizar o histórico de pedidos. |
| RF08 | Permitir visualizar o horário de retirada definido pelo estabelecimento. |
| RF09 | Permitir marcar estabelecimentos como favoritos. |
| RF10 | Permitir buscar por estabelecimento ou por bairro. |
| RF11 | O estabelecimento confirma o pedido realizado pelo usuário. |
| RF12 | O estabelecimento cadastra, gerencia e modifica seu cardápio. |

### Requisitos não funcionais

| ID | Descrição |
|---|---|
| RNF01 | Back-end desenvolvido em Java. |
| RNF02 | Banco de dados Firebase. |
| RNF03 | IDE Android Studio. |
| RNF04 | O sistema deve estar conectado à internet. |
| RNF05 | Recursos de localização para encontrar estabelecimentos próximos. |
| RNF06 | Integração com serviços externos, como plataformas de pagamento. |

### Regras de negócio

| ID | Descrição |
|---|---|
| RN01 | O mesmo e-mail não pode ser usado para cadastro de cliente e de empresa. |
| RN02 | Os usuários reservam produtos antes de retirá-los pessoalmente. |
| RN03 | Canais de comunicação eficazes entre usuários e estabelecimentos. |
| RN04 | Integração com serviços de pagamento online seguros (crédito, débito, entre outros). |

### Diagramas

| Casos de uso | Estrutura do banco de dados (NoSQL) |
|:---:|:---:|
| <img src="docs/diagramas/casos-de-uso.png" width="420"> | <img src="docs/diagramas/arvore-banco-de-dados.png" width="380"> |

O modelo de negócio foi definido com o [Business Model Canvas](docs/diagramas/business-model-canvas.jpg).

## Estrutura do repositório

```
tcc-wasteless/
├── app/                            # Módulo Android
│   └── src/main/java/com/guilhermeweber/wasteless/activity/
│       ├── activity/               # Telas (Activities)
│       ├── adapter/                # Adapters dos RecyclerViews
│       ├── helper/                 # Firebase, permissões, máscaras, Retrofit (ViaCEP)
│       ├── listener/               # Listeners de clique
│       └── model/                  # Modelos (Usuario, Empresa, Produto, Pedido...)
├── docs/
│   ├── artigo-tcc-wasteless.docx   # Artigo do TCC
│   ├── apresentacao-wasteless.pptx # Apresentação inicial
│   ├── business-model-canvas.pdf
│   ├── diagramas/                  # Casos de uso, árvore do banco e BM Canvas
│   ├── prototipos/                 # Protótipos iniciais (Canva)
│   └── screenshots/                # Telas do aplicativo
├── build.gradle
└── settings.gradle
```

## Como executar

**Pré-requisitos:** Android Studio (versão recente), JDK 17 e um dispositivo ou emulador com Android 8.0 (API 26) ou superior.

```bash
git clone https://github.com/Guilherme-Weber/tcc-wasteless.git
```

1. Abra o projeto no Android Studio e aguarde a sincronização do Gradle.
2. O projeto usa o arquivo `app/google-services.json` do Firebase original. Para usar um backend próprio, crie um projeto no [Firebase Console](https://console.firebase.google.com/), habilite Authentication (e-mail/senha), Realtime Database e Storage, e substitua esse arquivo pelo gerado para o pacote `com.guilhermeweber.wasteless`.
3. Execute o módulo `app` em um dispositivo ou emulador.

Ou, pela linha de comando:

```bash
./gradlew assembleDebug
```

## Autores

- **Francyane Bárbara de Campos Viana**: graduanda em Sistemas de Informação (UNIFACEAR)
- **Guilherme da Luz Weber**: graduando em Sistemas de Informação (UNIFACEAR)

**Orientador:** Prof. Rafael do Carmo Kerneski (UNIFACEAR)

---

<sub>Projeto acadêmico desenvolvido em 2023 como Trabalho de Conclusão de Curso.</sub>
