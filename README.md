# Cofrinho POO | Java

Projeto acadêmico de Programação Orientada a Objetos que simula um cofrinho com moedas de diferentes países.

## Funcionalidades
- Adicionar moedas em real, dólar e euro.
- Remover moedas do cofrinho.
- Calcular o valor total convertido para reais.

## Competências demonstradas
Java, modelagem orientada a objetos, organização de regras de negócio e operações sobre coleções.

## Exemplo conceitual
Um usuário adiciona moedas de diferentes tipos, remove uma delas e consulta o saldo convertido em reais. Os valores de conversão dependem da implementação do exercício; não se trata de um serviço financeiro com câmbio em tempo real.

## Contexto
Exercício desenvolvido durante a formação em Análise e Desenvolvimento de Sistemas. O objetivo é demonstrar fundamentos de programação, não oferecer uma aplicação financeira de produção.

## Execução
Na raiz do projeto, com um JDK com suporte a módulos (Java 9 ou superior), compile os fontes em uma pasta separada e inicie o menu:

```sh
javac -encoding UTF-8 -d out -sourcepath src src/module-info.java src/cofrinho/Main.java
java -cp out cofrinho.Main
```

Para conferir o fluxo, adicione uma moeda de 2 reais, liste as moedas e consulte o total. A opção `0` encerra o programa.
