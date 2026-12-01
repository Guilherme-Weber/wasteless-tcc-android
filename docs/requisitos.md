# Requisitos, concorrência e rastreabilidade

Este documento consolida os requisitos, regras de negócio e o estudo de mercado registrados no artigo original do TCC em [artigo-tcc-wasteless.docx](artigo-tcc-wasteless.docx) (UNIFACEAR, 2023), relacionando cada item ao que está implementado no código-fonte.

## Artefatos acadêmicos preservados

- Artigo completo: [artigo-tcc-wasteless.docx](artigo-tcc-wasteless.docx)
- Business Model Canvas: [business-model-canvas.pdf](business-model-canvas.pdf) e [diagramas/business-model-canvas.jpg](diagramas/business-model-canvas.jpg)
- Diagramas: [diagramas/casos-de-uso.png](diagramas/casos-de-uso.png) e [diagramas/arvore-banco-de-dados.png](diagramas/arvore-banco-de-dados.png)
- Apresentação: [apresentacao-wasteless.pptx](apresentacao-wasteless.pptx)
- Protótipos iniciais: [prototipos/](prototipos/) (9 telas)

## Análise de concorrência

O TCC comparou três aplicativos brasileiros voltados à redução de desperdício de alimentos:

| Aplicativo | Público-alvo principal | Modelo de oferta identificado no estudo |
| --- | --- | --- |
| **B4Waste** | Grandes redes de supermercados e hortifrutis | Amplia o alcance digital das gôndolas de produtos próximos ao vencimento |
| **Food To Save** | Padarias, restaurantes, lanchonetes, hotéis, supermercados e hortifrutis | Pacotes surpresa nos quais o cliente conhece o valor original e o descontado, mas não os itens exatos |
| **Refood** | Restaurantes | Informa apenas o tipo de proteína (animal ou vegetal) enviada no pedido |
| **WasteLess** | Panificadoras e padarias | Exibe nome, descrição, tipo/tamanho do pacote, preço e janela de retirada antes da compra |

## Requisitos funcionais (Quadro 1 do TCC)

| ID | Descrição no artigo | Situação no aplicativo |
| --- | --- | --- |
| **RF01** | Cadastro e login de usuários e empresas | Atendido em `AutentificacaoActivity`, `CadastrosUsuariosActivity` e `CadastroEnderecoActivity` (ver [autenticacao.md](autenticacao.md)) |
| **RF02** | Exibição da lista de alimentos disponíveis para pedidos | Atendido em `CardapioActivity` (`produto/{idEmpresa}`) |
| **RF04** | Seleção de itens, carrinho, escolha da forma de pagamento e envio do pedido | Atendido em `CardapioActivity` e `PagamentoActivity` *(a numeração original do Quadro 1 salta de RF02 para RF04)* |
| **RF05** | Disponibilização de e-mail e endereço da empresa para contato | Atendido em `CardapioActivity` (inclui e-mail, endereço e atalho de WhatsApp) |
| **RF06** | Visualização dos estabelecimentos cadastrados | Atendido em `HomeActivity` (`empresa/`) |
| **RF07** | Visualização do histórico de pedidos realizados pelo usuário | Atendido em `PedidoUsuarioActivity` (`pedido_usuario_terminado/{uid}`) |
| **RF08** | Visualização do horário de retirada definido pelo estabelecimento | Atendido nos campos `tempoDe` e `tempoAte` de `Produto` exibidos no cardápio |
| **RF09** | Marcação de estabelecimentos como favoritos | Atendido em `CardapioActivity` e `FavoritosActivity` (`usuarios/{uid}/empresasFavoritas`) |
| **RF10** | Busca por estabelecimento ou por bairro | Atendido via `MaterialSearchView` em `HomeActivity` |
| **RF11** | Confirmação do pedido pelo estabelecimento | Atendido em `PedidoActivity` (`Pedido.atualizarStatus()`) |
| **RF12** | Cadastro, edição e remoção de itens do cardápio pela empresa | Atendido em `NovoProdutoEmpresaActivity` e `EmpresaActivity` |

## Requisitos não funcionais (Quadro 2 do TCC)

| ID | Restrição no artigo | Situação no aplicativo |
| --- | --- | --- |
| **RNF01** | Uso da linguagem Java | Atendido (`Java 17` em `app/build.gradle`) |
| **RNF02** | Uso do banco de dados Firebase | Atendido (Firebase Authentication, Realtime Database, Storage, Messaging e Analytics) |
| **RNF03** | Desenvolvimento no Android Studio | Atendido (projeto Gradle Android) |
| **RNF04** | Funcionamento conectado à internet | Atendido (`INTERNET` e `ACCESS_NETWORK_STATE` em `AndroidManifest.xml`) |
| **RNF05** | Recursos de localização para encontrar estabelecimentos próximos | Parcial: busca por bairro em `HomeActivity` e consulta de CEP via ViaCEP; dependência `play-services-maps:19.0.0` incluída, sem `MapsActivity` implementada no código final |
| **RNF06** | Integração com serviços externos e APIs | Atendido para ViaCEP via Retrofit 2; pagamento em `PagamentoActivity` permanece simulado na versão acadêmica |

## Regras de negócio (Quadro 3 do TCC)

1. **RN01 (unicidade de e-mail entre perfis):** garantida nativamente pelo Firebase Authentication (`FirebaseAuthUserCollisionException`), que impede dois cadastros com o mesmo e-mail.
2. **RN02 (reserva para retirada presencial):** todo produto especifica janela de retirada (`tempoDe` e `tempoAte`) e o pedido confirmado gera registro para retirada no estabelecimento.
3. **RN03 (canais de comunicação):** a tela de cardápio exibe e-mail, endereço e WhatsApp da panificadora.
4. **RN04 (pagamento online):** modelado na interface de `PagamentoActivity` com opções de cartão e Pix em modo simulado para demonstração do TCC.
