# Sistema de Biblioteca

Projeto Integrador da cadeira de Programação Orientada a Objetos (2026.2).

**Equipe:** Daniel Anastácio e Jacó Martins

Sistema em Java para cadastrar itens de acervo e usuários, fazer empréstimos e devoluções e consultar a situação do acervo, aplicando encapsulamento, herança, polimorfismo, abstração, coleções, relacionamentos, enum e exceções próprias.

## Como compilar e executar

Requer **Java 17 ou superior**.

### Pelo Eclipse

1. `File > Import > Existing Projects into Workspace` e selecione a pasta do repositório.
2. Abra `src/com/poo/projetointegrador/ui/MainSwing.java` (interface gráfica) ou `src/com/poo/projetointegrador/Main.java` (menu de console).
3. `Run As > Java Application`.

### Pelo terminal

Na raiz do repositório:

**Linux / macOS**
```bash
javac -encoding UTF-8 -d bin $(find src -name "*.java")
java -cp bin com.poo.projetointegrador.ui.MainSwing   # interface gráfica
java -cp bin com.poo.projetointegrador.Main           # menu de console
```

**Windows (PowerShell)**
```powershell
javac -encoding UTF-8 -d bin (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp bin com.poo.projetointegrador.ui.MainSwing   # interface gráfica
java -cp bin com.poo.projetointegrador.Main           # menu de console
```

## Estrutura

```
src/com/poo/projetointegrador/
├── Main.java                  laço do menu principal: chama a Biblioteca e trata os erros
├── ui/                        interface gráfica em Swing
│   ├── MainSwing.java         ponto de entrada da interface gráfica
│   ├── JanelaPrincipal.java   janela com o resumo e as abas; recarrega as abas após cada mudança
│   ├── PainelEmprestimos.java aba de empréstimos: novo empréstimo, devolução e histórico
│   ├── PainelAcervo.java      aba do acervo: lista com filtros e cadastro de itens
│   ├── PainelUsuarios.java    aba de usuários: cadastro e empréstimos ativos do selecionado
│   ├── DialogoBase.java       base dos formulários modais (confirmar/cancelar)
│   ├── DialogoItem.java       cadastro de Livro, Revista ou DVD
│   ├── DialogoUsuario.java    cadastro de usuário
│   ├── DialogoEmprestimo.java escolha do usuário e do item, com prévia do prazo
│   ├── Tabela.java            JTable que devolve o objeto selecionado
│   ├── ModeloTabela.java      modelo de tabela genérico, coluna a coluna
│   └── UiUtils.java           formatação de textos e datas e caixas de mensagem
├── utils/
│   ├── Menu.java              telas do console: mostra menus e listas e lê as escolhas
│   └── Utilitarios.java       leitura do teclado com validação (um único Scanner)
├── model/
│   ├── Biblioteca.java        classe central: listas e operações
│   ├── ItemAcervo.java        classe abstrata dos itens
│   ├── Livro.java             autor e ISBN, prazo de 30 dias
│   ├── Revista.java           edição, prazo de 15 dias
│   ├── DVD.java               duração em minutos, prazo de 5 dias
│   ├── Usuario.java           nome, matrícula e perfil
│   ├── TipoUsuario.java       enum com o limite de cada perfil
│   └── Emprestimo.java        liga um usuário a um item, com as datas
└── exception/
    ├── AppException.java                 base abstrata das exceções do sistema
    ├── ItemIndisponivelException.java    item sem exemplares disponíveis
    ├── LimiteDeEmprestimosException.java usuário no limite do seu perfil
    └── NaoEncontradoException.java       item, usuário ou empréstimo inexistente
```

## Funcionalidades

- Cadastro de itens de três tipos (Livro, Revista e DVD), com a quantidade de exemplares, e de usuários (aluno ou professor), com validação dos dados.
- Matrícula gerada automaticamente no formato ano + semestre + número sequencial.
- Empréstimo, permitido apenas se o item tiver exemplares disponíveis e o usuário não tiver atingido seu limite. Cada empréstimo tira um exemplar da quantidade.
- Devolução, que encerra o empréstimo e devolve o exemplar à quantidade. Um empréstimo já devolvido não pode ser devolvido de novo.
- Data prevista de devolução calculada pelo prazo de cada tipo de item.
- Listagens: acervo completo, itens disponíveis, itens emprestados, empréstimos ativos (geral e por usuário) e usuários.
- Buscas por id que lançam `NaoEncontradoException` quando o registro não existe.
- Menu de console: para alugar, escolha o usuário, o tipo e o item pelo id. Para devolver, escolha o empréstimo pelo id. Os ids começam em 0, então digite `-1` para voltar.

### Regras de negócio

| Tipo de item | Prazo  |
|--------------|--------|
| Livro        | 30 dias |
| Revista      | 15 dias |
| DVD          | 5 dias  |

| Perfil    | Limite de empréstimos ativos |
|-----------|------------------------------|
| Aluno     | 3  |
| Professor | 10 |

## Decisões de modelagem

- **`ItemAcervo` é abstrata**, com o método abstrato `prazoDias()`. Cada subtipo define o próprio prazo, e o `Emprestimo` calcula a data de devolução com `item.prazoDias()`, sem saber qual é o tipo do item.
- **Cada item guarda a quantidade de exemplares.** Duas cópias do mesmo livro são um único `Livro` com quantidade 2. A disponibilidade é derivada da quantidade: o item fica indisponível quando ela chega a 0.
- **O empréstimo guarda a associação**, como uma tabela de um banco relacional: o `Emprestimo` aponta para o `Usuario` e para o `ItemAcervo`, e a `Biblioteca` consulta a lista de empréstimos para saber quantos estão ativos. Assim existe uma única fonte de verdade.
- **Cada classe cuida do próprio estado.** O item controla a própria quantidade e disponibilidade (`emprestar()`/`devolver()`), o empréstimo controla as próprias datas e se ainda está ativo, e a `Biblioteca` coordena as regras que envolvem mais de um objeto, como o limite do usuário.
- **Sem setters onde o valor não deve mudar.** Ids, matrícula e datas do empréstimo são definidos na criação. Dados descritivos (título, autor, ISBN, edição, nome) podem ser corrigidos por setters que validam o valor.
- **Exceções checked para regras de negócio.** Todas herdam de `AppException`, então o menu captura todas com um único `catch`. Erros de dados inválidos usam `IllegalArgumentException`.
- **Console separado do modelo.** As classes de `model` não leem nem escrevem no console. O `Menu` mostra as telas e lê as escolhas, e o `Main` chama a `Biblioteca` com o que foi lido. Assim as regras ficam no modelo e podem ser reaproveitadas por outra interface.
