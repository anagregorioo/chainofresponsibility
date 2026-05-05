Chain of Responsibility (Corrente de Responsabilidade)
Intenção do padrão:

O padrão Chain of Responsibility permite que uma requisição seja passada por uma cadeia de objetos até que algum deles consiga tratá-la. Cada objeto decide se resolve o problema ou se encaminha para o próximo da cadeia.

Problema que o padrão resolve:

Evita o uso de várias estruturas condicionais (if/else) grandes e difíceis de manter. Também reduz o acoplamento, pois quem faz a requisição não precisa saber quem irá tratá-la.

Exemplo prático: Sistema de aprovação de pedidos

Neste exemplo, temos um sistema onde:

Valores até R$100 são aprovados automaticamente;
Até R$500 são aprovados pelo gerente;
Acima disso são aprovados pelo diretor.

Como o fluxo funciona:

A requisição começa no primeiro objeto da cadeia. Caso ele não consiga resolver, encaminha para o próximo, e assim sucessivamente até que algum objeto trate o pedido.

Por que esse padrão foi utilizado?

Esse padrão foi escolhido porque permite organizar melhor a lógica de decisão, facilita manutenção e possibilita adicionar novos níveis de aprovação sem alterar o código existente.

Participantes da solução:
Aprovador (classe abstrata): define a estrutura da cadeia
Aprovadores concretos: implementam a lógica de decisão
Classe Main: inicia o processo de aprovação