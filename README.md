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
- Carrinho de compras e tela de pagamento (cartão ou Pix, com pagamento simulado)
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
| APIs externas | ViaCEP (consulta de endereço), Google Maps |
| Bibliotecas | Retrofit 2, Picasso, MaterialSearchView, CircleImageView, CurrencyEditText, MaskEditText, input-mask-android, Spots-dialog |
| Modelagem | Canva, Lucidchart |

## Estrutura do repositório

```
wasteless-tcc-android/
├── app/                            # Módulo Android
│   └── src/main/java/com/guilhermeweber/wasteless/activity/
│       ├── activity/               # Telas (Activities)
│       ├── adapter/                # Adapters dos RecyclerViews
│       ├── helper/                 # Firebase, permissões, máscaras, Retrofit (ViaCEP)
│       ├── listener/               # Listeners de clique
│       └── model/                  # Modelos (Usuario, Empresa, Produto, Pedido...)
├── docs/
│   ├── artigo-tcc-wasteless.docx   # Artigo do TCC
│   ├── autenticacao.md             # Fluxo de login, cadastro e sessão
│   ├── apresentacao-wasteless.pptx # Apresentação inicial
│   ├── business-model-canvas.pdf
│   ├── diagramas/                  # Casos de uso, árvore do banco e BM Canvas
│   ├── prototipos/                 # Protótipos iniciais (Canva)
│   └── screenshots/                # Telas do aplicativo
├── build.gradle
└── settings.gradle
```

## Download

O APK pronto para instalação está na página de [Releases](https://github.com/Guilherme-Weber/wasteless-tcc-android/releases). Ele é assinado com a chave de debug e serve para demonstração; é preciso permitir a instalação de apps de fontes desconhecidas.

## Como executar

**Pré-requisitos:** Android Studio (versão recente), JDK 17 e um dispositivo ou emulador com Android 8.0 (API 26) ou superior.

```bash
git clone https://github.com/Guilherme-Weber/wasteless-tcc-android.git
```

1. Abra o projeto no Android Studio e aguarde a sincronização do Gradle.
2. O arquivo de configuração do Firebase não fica no repositório. Crie um projeto no [Firebase Console](https://console.firebase.google.com/), habilite Authentication (e-mail/senha), Realtime Database e Storage, registre um app Android com o pacote `com.guilhermeweber.wasteless` e salve o `google-services.json` gerado em `app/`. O arquivo [`app/google-services.json.example`](app/google-services.json.example) mostra o formato esperado.
3. Execute o módulo `app` em um dispositivo ou emulador.

Ou, pela linha de comando:

```bash
./gradlew assembleDebug
```

## Documentação do código

As classes do aplicativo têm comentários Javadoc, com destaque para o fluxo de autenticação (`ConfigFirebase`, `Usuario`, `SplashActivity`, `AutentificacaoActivity` e as telas de cadastro). O funcionamento do login, do cadastro, da sessão e do logout está descrito em [`docs/autenticacao.md`](docs/autenticacao.md).

## Autores

- **Francyane Bárbara de Campos Viana**: graduanda em Sistemas de Informação (UNIFACEAR)
- **Guilherme da Luz Weber**: graduando em Sistemas de Informação (UNIFACEAR)

**Orientador:** Prof. Rafael do Carmo Kerneski (UNIFACEAR)

---

<sub>Projeto acadêmico desenvolvido em 2023 como Trabalho de Conclusão de Curso.</sub>
