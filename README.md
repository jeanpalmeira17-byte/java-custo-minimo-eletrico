# Fluxo elétrico de custo mínimo

Caminhos aumentantes de custo mínimo atendem uma demanda com fontes e rotas limitadas. O exemplo usa uma rede sem ciclos negativos iniciais.

## Método

Análise paramétrica de demanda, disponibilidade solar e preço de reserva. A enumeração das alocações valida a solução ótima no caso de duas fontes.

## Reproduzir o experimento

Use Java 17 ou superior. O primeiro comando executa a verificação de referência. O segundo gera uma tabela CSV e verifica as propriedades do cenário durante a execução.

```sh
java src/main/java/br/edu/jean/energia/Main.java
java src/main/java/br/edu/jean/energia/Main.java --estudo
```

O projeto também pode ser compilado com `mvn package`. Os dados do experimento estão no código Java e os resultados podem ser comparados entre execuções.

## Hipóteses e limites

Capacidades e custos são discretos. O exemplo assume topologia inicial sem ciclos de custo negativo.

<!-- Desenvolvido pelo professor Jean Palmeira. -->
