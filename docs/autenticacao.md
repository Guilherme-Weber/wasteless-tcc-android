# Autenticação no WasteLess

Este documento descreve como o login, o cadastro e a sessão dos usuários funcionam no aplicativo. A autenticação usa o **Firebase Authentication** com e-mail e senha, e os dados do perfil ficam no **Firebase Realtime Database**.

## Visão geral

| Etapa | Onde acontece | O que faz |
|---|---|---|
| Inicialização | `google-services.json` + [`ConfigFirebase`](../app/src/main/java/com/guilhermeweber/wasteless/activity/helper/ConfigFirebase.java) | O plugin `google-services` inicializa o Firebase na abertura do app; `ConfigFirebase` entrega instâncias únicas de Auth, Database e Storage |
| Verificação da sessão | [`SplashActivity`](../app/src/main/java/com/guilhermeweber/wasteless/activity/activity/SplashActivity.java) e [`AutentificacaoActivity`](../app/src/main/java/com/guilhermeweber/wasteless/activity/activity/AutentificacaoActivity.java) | Se `getCurrentUser()` não for nulo, o usuário vai direto para a tela inicial do seu perfil |
| Login | `AutentificacaoActivity` | `signInWithEmailAndPassword` |
| Cadastro (etapa 1) | [`CadastrosUsuariosActivity`](../app/src/main/java/com/guilhermeweber/wasteless/activity/activity/CadastrosUsuariosActivity.java) | Valida o formulário e cria a conta com `createUserWithEmailAndPassword` |
| Cadastro (etapa 2) | [`CadastroEnderecoActivity`](../app/src/main/java/com/guilhermeweber/wasteless/activity/activity/CadastroEnderecoActivity.java) | Grava o perfil em `usuarios/{uid}` e, para empresas, os dados em `empresa/{uid}` |
| Redirecionamento por perfil | [`Usuario.redirectUser`](../app/src/main/java/com/guilhermeweber/wasteless/activity/model/Usuario.java) | Lê o campo `tipo`: `"E"` abre a `EmpresaActivity`, os demais abrem a `HomeActivity` |
| Atualização do perfil | `ConfigUsuarioActivity` / `Usuario.updateUserName` | Atualiza o `displayName` no Firebase Authentication e os dados no banco |
| Logout | Método `deslogarUsuario()` das telas com menu | `signOut()` e volta para a tela de login |

## Fluxo

```
SplashActivity (3 s)
    │
    ├── existe sessão? ── sim ──► Usuario.redirectUser()
    │                                 │
    │                                 ├── tipo "E" ──► EmpresaActivity
    │                                 ├── tipo "U" ──► HomeActivity
    │                                 └── perfil inválido ──► signOut() ──► AutentificacaoActivity
    │
    └── não ──► AutentificacaoActivity
                    │
                    ├── Acessar ──► signInWithEmailAndPassword ──► Usuario.redirectUser()
                    │
                    └── Cadastrar ──► CadastrosUsuariosActivity
                                          │  createUserWithEmailAndPassword
                                          ▼
                                      CadastroEnderecoActivity
                                          │  usuarios/{uid} (+ empresa/{uid})
                                          ▼
                                      EmpresaActivity ou HomeActivity
```

## Perfis de usuário

O tipo é escolhido no cadastro e salvo no campo `tipo` do nó `usuarios/{uid}`:

- `"U"`: cliente. Navega pelas empresas, monta o carrinho, faz pedidos e gerencia favoritos.
- `"E"`: empresa. Cadastra produtos, recebe e finaliza pedidos e configura o perfil da loja.

O UID gerado pelo Firebase Authentication é usado como chave em todos os nós do banco (`usuarios`, `empresa`, `pedido_usuario`, `pedido_usuario_terminado` etc.), o que liga a conta de login aos dados do aplicativo.

## Tratamento de erros

**Login** (`AutentificacaoActivity`)

| Exceção do Firebase | Mensagem exibida |
|---|---|
| `FirebaseAuthInvalidUserException` | Usuário não cadastrado |
| `FirebaseAuthInvalidCredentialsException` | E-mail e senha inválidos |
| Outras | Mensagem genérica com o detalhe do erro |

**Cadastro** (`CadastrosUsuariosActivity`)

| Exceção do Firebase | Mensagem exibida |
|---|---|
| `FirebaseAuthWeakPasswordException` | Informe uma senha mais forte |
| `FirebaseAuthInvalidCredentialsException` | Informe um e-mail válido |
| `FirebaseAuthUserCollisionException` | E-mail já cadastrado |
| Outras | Mensagem genérica com o detalhe do erro |

Antes de chamar o Firebase, o cadastro também valida no próprio app: nome, e-mail e senha preenchidos, tipo de cadastro escolhido, telefone com pelo menos 10 dígitos, senhas iguais e aceite dos termos de uso.

## Segurança da senha

A senha só é usada para criar a conta e para fazer login. O método `Usuario.getSenha()` tem a anotação `@Exclude`, então ela **não é gravada** no Realtime Database: quem guarda a credencial é o Firebase Authentication.

## Pontos de atenção

Observações sobre o comportamento atual do código, registradas para quem for dar manutenção:

- **Cadastro interrompido:** a conta é criada no Firebase Authentication na etapa 1, mas o perfil só é gravado na etapa 2. Se o app for fechado entre as duas etapas, o login seguinte encontra um perfil sem `tipo`; nesse caso o `redirectUser` faz o logout e volta para a tela de login, e o e-mail fica registrado sem perfil.
- **Leitura do perfil sem tratamento de falha:** o `onCancelled` do `redirectUser` está vazio. Se a leitura de `usuarios/{uid}` for negada ou falhar, o usuário permanece na tela atual sem aviso.
- **Pilha de telas:** o `redirectUser` abre a próxima tela sem chamar `finish()` na tela de login, e o logout abre a tela de login sem limpar a pilha. Com isso, o botão voltar pode levar a telas da sessão anterior.
- **`Usuario.getIdUsuario()`** pressupõe uma sessão ativa; chamado sem usuário logado, causa `NullPointerException`.
- **Senha no `Intent`:** na passagem da etapa 1 para a etapa 2 do cadastro, o objeto `Usuario` (com a senha preenchida) é enviado como `Serializable` no `Intent`. A conta já foi criada nesse momento, então a senha não é mais necessária.
