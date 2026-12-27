
# Biblioteca Trilha Java

Aplicação de terminal desenvolvida em Java para organizar uma trilha de leitura voltada ao desenvolvimento back-end e acompanhar o progresso do usuário.

## Sobre o projeto

O projeto surgiu da dificuldade de escolher materiais de estudo e definir uma ordem de aprendizado. A aplicação reúne oito livros em uma sequência sugerida e permite acompanhar o progresso da leitura.

## Funcionalidades

- Listar os livros na ordem sugerida e consultar suas informações.
- Marcar livros como lidos, evitando contagens duplicadas.
- Acompanhar o progresso em quantidade de livros e porcentagem.

## Livros da trilha

| Ordem | Livro | Autor |
|---|---|---|
| 1 | Entendendo Algoritmos | Aditya Bhargava |
| 2 | Lógica de Programação | Forbellone e Eberspächer |
| 3 | Pro Git | Scott Chacon e Ben Straub |
| 4 | High Performance Browser Networking | Ilya Grigorik |
| 5 | Head First Java | Kathy Sierra e Bert Bates |
| 6 | Learning SQL | Alan Beaulieu |
| 7 | Designing Data-Intensive Applications | Martin Kleppmann |
| 8 | AI Engineering | Chip Huyen |

## Tecnologias e conceitos utilizados

- Java
- Fundamentos de orientação a objetos
- Estruturas condicionais e de repetição
- Entrada de dados com Scanner
- Git e GitHub
- IntelliJ IDEA

## Como executar

É necessário ter o JDK instalado.

```bash
git clone https://github.com/fabasDev/projeto-bibliotecaJava.git
cd projeto-bibliotecaJava/src
javac -encoding UTF-8 *.java
java Main
```

Também é possível executar a classe `Main` pelo IntelliJ IDEA.

## Estrutura do projeto

```text
src/
├── Main.java      # Menu e lógica principal
├── Livro.java     # Dados e status dos livros
└── Usuario.java   # Nome e percentual de progresso
```

## Principal desafio

Implementar o cálculo de progresso sem contabilizar o mesmo livro mais de uma vez. A solução foi utilizar um atributo booleano para verificar o status de leitura antes de atualizar a contagem e a porcentagem.

## Limitações atuais

- O progresso é perdido ao encerrar o programa.
- Entradas não numéricas podem causar erros.
- As avaliações dos livros são estáticas.

## Próximas melhorias

- [ ] Validar as entradas do usuário.
- [ ] Utilizar ArrayList para organizar os livros e reduzir a repetição de código.
- [ ] Implementar persistência de dados em arquivo.
- [ ] Adicionar testes automatizados.
