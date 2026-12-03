# Sistema de Gestão de Biblioteca Universitária

Projeto desenvolvido para o Projeto de Bloco de Back-end, com entregas das etapas TP1 e TP2, utilizando Java.

## Objetivo

Desenvolver um sistema de biblioteca universitária, desde o levantamento de requisitos e a modelagem UML até a implementação das principais operações de cadastro, empréstimo, devolução, reserva e controle de multas.

## Tecnologias utilizadas

- Java 21 (JDK 21)
- IntelliJ IDEA Community
- UML com PlantUML
- Git e GitHub

## Estrutura do projeto

```text
ProjetoBloco_BackEnd_Biblioteca/
├── docs/
│   ├── Diagramas UML do TP1
│   ├── Diagramas UML do TP2
│   ├── Requisitos_Biblioteca.pdf
│   └── Relatorio_Rastreabilidade_TP2.txt
├── src/
│   ├── Main.java
│   ├── ProgramaBiblioteca.java
│   ├── TesteAmbiente.java
│   ├── modelo/
│   ├── servico/
│   └── excecao/
└── .gitignore
```

## TP1

A primeira etapa contempla o levantamento de requisitos, a identificação dos atores, o diagrama de casos de uso e a implementação inicial de um programa standalone para representar regras básicas de empréstimo.

## TP2

A segunda etapa amplia o sistema com implementação orientada a objetos em Java. Foram desenvolvidas classes para usuários, membros, bibliotecários, livros, exemplares, empréstimos, reservas e multas.

O sistema contempla herança, encapsulamento, polimorfismo, coleções e tratamento de exceções. As principais operações são centralizadas em `BibliotecaService`.

Também foram elaborados diagramas de classes, sequência e comunicação para os cenários de empréstimo, devolução e reserva.

## Como executar o TP2

Com o JDK 21 instalado, abra o terminal na pasta principal do projeto e execute:

```powershell
javac -encoding UTF-8 -d out src/modelo/*.java src/excecao/*.java src/servico/*.java src/Main.java
java -cp out Main
```

A classe `Main` executa testes demonstrativos das principais funcionalidades, incluindo empréstimo, devolução, reserva, bloqueios por regras de negócio, geração automática de multa e pagamento.

## Documentação

Os diagramas UML em formato PNG e os arquivos editáveis PlantUML (.puml), além do relatório de rastreabilidade, estão na pasta `docs/`.

## Autora

Julia Beatriz Chuery dos Santos
