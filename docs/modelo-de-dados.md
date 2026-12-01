# Modelo de dados (Firebase Realtime Database e Storage)

O WasteLess utiliza um modelo NoSQL orientado a árvore JSON no **Firebase Realtime Database**, indexado pelo `UID` gerado pelo Firebase Authentication, complementado pelo **Firebase Storage** para armazenamento de imagens. O diagrama conceitual original está preservado em [diagramas/arvore-banco-de-dados.png](diagramas/arvore-banco-de-dados.png).

## Árvore do Firebase Realtime Database

```text
/
├── usuarios/
│   └── {uid}/
│       ├── id, nome, email, tipo ("U" | "E"), telefone, urlImagem
│       └── empresasFavoritas/
│           └── {idEmpresa}/ -> objeto Empresa
├── empresa/
│   └── {uidEmpresa}/
│       └── idEmpresaUsuario, nome, email, tipo, categoria, idCategoria,
│           telefone, cEP, endereco, logradouro, complemento, bairro,
│           uF, localidade, pix, urlImagem, strela, totalStrela, totalAnalise
├── produto/
│   └── {uidEmpresa}/
│       └── {idProduto}/ -> objeto Produto
├── tudo/
│   └── {idProduto}/ -> cópia global do objeto Produto
├── pedido_usuario/
│   └── {uidEmpresa}/
│       └── {uidUsuario}/ -> carrinho / pedido em montagem (Pedido)
├── pedido/
│   └── {uidEmpresa}/
│       └── {idPedido}/ -> pedido confirmado visível para a empresa (Pedido)
└── pedido_usuario_terminado/
    └── {uidUsuario}/
        └── {idPedido}/ -> histórico do pedido para o cliente (Pedido)
```

## Modelos Java (`com.guilhermeweber.wasteless.activity.model`)

| Classe | Nó(s) no Realtime Database | Campos persistidos | Observações |
| --- | --- | --- | --- |
| `Usuario` | `usuarios/{uid}` | `id`, `urlImagem`, `nome`, `email`, `tipo`, `Telefone`, `EmpresasFavoritas` | `getSenha()` usa `@Exclude` e não é gravada no banco (gerida pelo Firebase Auth) |
| `Empresa` | `empresa/{uid}` | `idEmpresaUsuario`, `categoria`, `idCategoria`, `urlImagem`, `nome`, `email`, `tipo`, `Telefone`, `cEP`, `endereco`, `logradouro`, `complemento`, `bairro`, `UF`, `localidade`, `pix`, `strela`, `totalStrela`, `totalAnalise` | Compartilha o mesmo `uid` do nó `usuarios/{uid}` |
| `Produto` | `produto/{idEmpresa}/{idProduto}` e `tudo/{idProduto}` | `idEmpresa`, `idProduto`, `nomeProduto`, `urlImagem`, `descricao`, `preco` (`Long`), `tipoPacote`, `idTipoPacote`, `tamanhoPacote`, `idTamanhoPacote`, `tempoDe`, `tempoAte` | Gravado de forma desnormalizada sob a empresa e no índice global `tudo` |
| `Pedido` | `pedido_usuario`, `pedido`, `pedido_usuario_terminado` | `idUsuario`, `idEmpresa`, `idPedido`, `nome`, `telefone`, `endereco`, `email`, `cEP`, `itens` (`List<ItemPedido>`), `total`, `status` (padrão `"pendente"`), `metodoPagamento`, `observacao` | Chave `idPedido` gerada por `push().getKey()` |
| `ItemPedido` | Embutido em `Pedido.itens` | `idProduto`, `nomeProduto`, `quantidade`, `email`, `preco`, `urlImagem` | Objeto aninhado dentro da lista `itens` de cada pedido |
| `CEP` | Não persistido | `cep`, `logradouro`, `complemento`, `bairro`, `localidade`, `uf`, `unidade`, `ibge`, `gia` | DTO usado exclusivamente na resposta JSON do ViaCEP (`RESTService`) |

## Firebase Storage

As imagens enviadas por `ConfigUsuarioActivity`, `ConfigEmpresaActivity` e `NovoProdutoEmpresaActivity` são gravadas sob o prefixo `imagens/` no bucket padrão do projeto Firebase (`ConfigFirebase.getFirebaseStorage()`). Após o upload, a URL de download obtida pelo SDK é salva no campo `urlImagem` do respectivo nó no Realtime Database e carregada nas telas via Picasso.
