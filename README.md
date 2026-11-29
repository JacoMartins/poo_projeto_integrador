# Sistema de Biblioteca

Projeto Integrador da cadeira de Programação Orientada a Objetos (2026.2).

**Equipe:** Daniel Anastácio e Jacó Martins

Sistema em Java para cadastrar itens de acervo e usuários, fazer empréstimos e devoluções e consultar a situação do acervo, aplicando encapsulamento, herança, polimorfismo, abstração, coleções, relacionamentos, enum e exceções próprias.

## Como compilar e executar

Requer **Java 17 ou superior**.

### Pelo Eclipse

1. `File > Import > Existing Projects into Workspace` e selecione a pasta do repositório.
2. Abra `src/com/poo/projetointegrador/Main.java`.
3. `Run As > Java Application`.

### Pelo terminal

Na raiz do repositório:

**Linux / macOS**
```bash
javac -d bin $(find src -name "*.java")
java -cp bin com.poo.projetointegrador.Main
```

**Windows (PowerShell)**
```powershell
javac -d bin (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp bin com.poo.projetointegrador.Main
```

## Estrutura

```
src/com/poo/projetointegrador/
├── Main.java                  interface de console (menu)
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
    ├── ItemIndisponivelException.java    item já emprestado
    ├── ItemJaDisponivelException.java    devolução de item que não está emprestado
    ├── LimiteDeEmprestimosException.java usuário no limite do seu perfil
    └── NaoEncontradoException.java       item, usuário ou empréstimo inexistente
```

## Funcionalidades

- Cadastro de itens de três tipos (Livro, Revista e DVD) e de usuários (aluno ou professor), com validação dos dados.
- Matrícula gerada automaticamente no formato ano + semestre + número sequencial.
- Empréstimo, permitido apenas se o item estiver disponível e o usuário não tiver atingido seu limite.
- Devolução, que encerra o empréstimo e torna o item disponível de novo.
- Data prevista de devolução calculada pelo prazo de cada tipo de item.
- Listagens: acervo completo, itens disponíveis, itens emprestados, empréstimos ativos (geral e por usuário) e usuários.
- Buscas por id que lançam `NaoEncontradoException` quando o registro não existe.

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
- **Cada item é um exemplar.** Duas cópias do mesmo livro são dois objetos `Livro` com ids diferentes.
- **O empréstimo guarda a associação**, como uma tabela de um banco relacional: o `Emprestimo` aponta para o `Usuario` e para o `ItemAcervo`, e a `Biblioteca` consulta a lista de empréstimos para saber quantos estão ativos. Assim existe uma única fonte de verdade.
- **Cada classe cuida do próprio estado.** O item controla a própria disponibilidade (`emprestar()`/`devolver()`), o empréstimo controla as próprias datas, e a `Biblioteca` coordena as regras que envolvem mais de um objeto, como o limite do usuário.
- **Sem setters onde o valor não deve mudar.** Ids, matrícula e datas do empréstimo são definidos na criação. Dados descritivos (título, autor, ISBN, edição, nome) podem ser corrigidos por setters que validam o valor.
- **Exceções checked para regras de negócio.** Todas herdam de `AppException`, então o menu captura todas com um único `catch`. Erros de dados inválidos usam `IllegalArgumentException`.
