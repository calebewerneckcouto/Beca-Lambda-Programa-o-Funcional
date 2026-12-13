# Programação Funcional e Expressões Lambda — Exemplos em Java

Projeto IntelliJ com todos os exemplos do capítulo **"Programação Funcional e Expressões Lambda"** do curso *Programação Orientada a Objetos com Java* (Prof. Dr. Nelio Alves — educandoweb.com.br).

## Como abrir no IntelliJ

1. Descompacte o `.zip`.
2. No IntelliJ: **File → Open…** e selecione a pasta `lambda-programacao-funcional` (a que contém o arquivo `.iml`).
3. Se o IntelliJ pedir um JDK: **File → Project Structure → Project → SDK** e escolha um JDK 17 ou mais recente.
4. Abra o `Program.java` de qualquer pacote e clique no ▶ verde ao lado do `main`.

> **Arquivos de entrada:** os exercícios que leem arquivo pedem o caminho. Basta apertar **ENTER** para usar o arquivo de exemplo da pasta `data/`. Também dá para digitar um caminho completo, como `c:\temp\in.txt`.

## Estrutura

```
lambda-programacao-funcional/
├── data/
│   ├── products.csv     (ex10)
│   └── employees.csv    (ex11)
└── src/
    ├── util/FileInput.java
    └── exNN_.../Program.java  (um pacote por exemplo, cada um com seu main)
```

## Exemplos

| Pacote | Tema | O que demonstra |
|---|---|---|
| `ex01_comparator` | Uma experiência com Comparator | `list.sort(...)` de 5 formas: classe separada, classe anônima, lambda com chaves, lambda sem chaves e lambda direto no argumento |
| `ex02_transparencia_referencial` | Transparência referencial | Função com efeito colateral e dependência de variável global |
| `ex03_funcoes_primeira_classe` | Funções de primeira classe | Method reference `Program::compareProducts`, inferência de tipos e `for` × `reduce` |
| `ex04_predicate_removeif` | Predicate | `removeIf` para remover produtos com preço ≥ 100, nas 5 versões |
| `ex05_consumer_foreach` | Consumer | `forEach` para aumentar os preços em 10%, nas 5 versões |
| `ex06_function_map` | Function | `stream().map(...).collect(...)` para gerar nomes em caixa alta, nas 5 versões |
| `ex07_funcao_como_argumento` | Funções que recebem funções | `ProductService.filteredSum(list, Predicate)`: soma dos produtos que começam com "T" |
| `ex08_stream_criacao` | Criação de streams | `stream()`, `Stream.of`, `Stream.iterate` (pares e Fibonacci) e stream de uso único |
| `ex09_stream_pipeline` | Pipeline | `map`, `filter`, `reduce`, `collect` e *lazy evaluation* com `peek` |
| `ex10_exercicio_resolvido` | Exercício resolvido | Preço médio e nomes, em ordem decrescente, dos produtos abaixo da média |
| `ex11_exercicio_fixacao` | Exercício de fixação | Emails de quem ganha acima de um valor e soma dos salários de quem começa com 'M' |

As "5 versões" dos exemplos 04 a 06 são as do curso: implementação da interface, method reference com método estático, method reference com método não estático, lambda declarada e lambda inline.

## Saídas esperadas

**ex04** (removeIf)
```
Mouse, 50.00
HD Case, 80.90
```

**ex05** (forEach, +10%)
```
Tv, 990.00
Mouse, 55.00
Tablet, 385.55
HD Case, 88.99
```

**ex06** (map)
```
[TV, MOUSE, TABLET, HD CASE]
```

**ex07**
```
Sum = 1250.50
```

**ex09**
```
[30, 40, 50, 100, 70]
Sum = 29
[40, 100]
```

**ex10**
```
Average price: 420.23
Tablet
Mouse
Monitor
HD Case
```

**ex11** (salário informado: `2000.00`)
```
Email of people whose salary is more than 2000.00:
anna@gmail.com
bob@gmail.com
maria@gmail.com
Sum of salary of people whose name starts with 'M': 4900.00
```

## Interfaces funcionais usadas

| Interface | Método abstrato | Usada com |
|---|---|---|
| `Comparator<T>` | `int compare(T a, T b)` | `list.sort` |
| `Predicate<T>` | `boolean test(T t)` | `removeIf`, `filter` |
| `Consumer<T>` | `void accept(T t)` | `forEach` |
| `Function<T, R>` | `R apply(T t)` | `map` |

## Experimentos sugeridos

- **ex03:** troque `Program::compareProducts` por uma lambda que ordena pelo nome.
- **ex08:** remova o `.limit(10)` de `st3`. A stream infinita nunca termina (pare a execução com o botão ■).
- **ex09:** remova o `.count()` da stream `lazy`. O `peek` deixa de imprimir, porque nada roda sem uma operação terminal.
- **ex11:** troque o filtro `charAt(0) == 'M'` por `startsWith("M")`, ou mude o salário informado.

## Repositórios originais do curso

- https://github.com/acenelio/lambda1-java
- https://github.com/acenelio/lambda2-java
- https://github.com/acenelio/lambda3-java
- https://github.com/acenelio/lambda4-java
- https://github.com/acenelio/lambda5-java
- https://github.com/acenelio/lambda6-java
- https://github.com/acenelio/lambda7-java
