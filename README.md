
# Sistema de Controle de Estoque

Projeto final da disciplina de Programação I.

## Objetivo

Desenvolver um sistema simples de controle de estoque utilizando
Java e os conceitos de Programação Orientada a Objetos.

O sistema permite cadastrar e gerenciar produtos comuns e
perecíveis por meio de uma interface gráfica.

## Funcionalidades

- Cadastro de produtos.
- Consulta dos produtos cadastrados.
- Alteração de produtos.
- Exclusão de produtos.
- Entrada e saída de estoque.
- Cadastro da validade de produtos perecíveis.
- Validação das informações inseridas.
- Tratamento de erros e confirmação de exclusão.

## Tecnologias utilizadas

- Java 17
- Java Swing
- Visual Studio Code
- Git e GitHub

## Conceitos de POO utilizados

- Classes e objetos
- Encapsulamento
- Herança
- Polimorfismo
- Classe abstrata
- Coleções (ArrayList)
- Tratamento de exceções

## Organização do projeto

- modelo: classes que representam os produtos.
- controle: classe responsável pelo gerenciamento do estoque.
- visao: classe responsável pela interface gráfica.
- TesteEstoque.java: teste das operações do estoque.

## Como executar

É necessário ter o Java JDK 17 ou superior instalado.

Abra o terminal na pasta principal do projeto e execute:

```bash
javac -d bin src/modelo/Produto.java src/modelo/ProdutoComum.java src/modelo/ProdutoPerecivel.java src/controle/Estoque.java src/visao/TelaEstoque.java
```

Depois, execute:

```bash
java -cp bin visao.TelaEstoque
```

## Armazenamento

Os produtos são armazenados em memória utilizando ArrayList.
Não é necessário utilizar banco de dados.
Os dados são apagados quando o programa é encerrado.
