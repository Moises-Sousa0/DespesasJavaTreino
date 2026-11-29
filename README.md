# Sistema de Controle de Despesas

Projeto de estudo em **Java 21** para organizar despesas pessoais e acompanhar o total de gastos do mês.

## Funcionalidades

- Cadastro de despesas com descrição, valor, data e categoria.
- Listagem de todas as despesas cadastradas.
- Cálculo do total mensal por mês e ano.
- Filtro por categoria.
- Ordenação por data.
- Validação de valor, data, categoria, mês e opção do menu.

## Tecnologias

- Java 21
- JUnit 5
- Maven

## Como executar

Abra o terminal na pasta do projeto:

```powershell
cd 01projeto
```

Compile e execute:

```powershell
javac -d out src/main/java/org/example/*.java
java -cp out org.example.Main
```

## Menu

```text
0 - Sair
1 - Cadastrar despesa
2 - Listar despesas
3 - Calcular total mensal
4 - Filtrar por categoria
5 - Ordenar por data
```

As categorias aceitas são `INTERNET`, `LIVROS`, `JOGOS`, `UBER` e `CODEX`.
Ao informar uma data, use o formato `AAAA-MM-DD`, por exemplo `2026-11-29`.

## Testes

Na pasta `01projeto`, execute:

```powershell
mvn test
```

O projeto possui testes unitários para as validações de `Despesa` e para as operações de cálculo, agrupamento, filtro e ordenação.
