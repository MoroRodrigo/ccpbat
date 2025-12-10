 Sistema de Logística – Refatoração com Clean Code e Boas Práticas

Este repositório contém o desenvolvimento completo da atividade final da disciplina de Clean Code e Boas Práticas do curso de Engenharia de Software.  
O projeto consiste na refatoração de um módulo legado responsável pela criação e gerenciamento de pedidos de entrega em uma empresa de logística fictícia.  

A aplicação foi totalmente reorganizada com foco em clareza, modularidade, extensibilidade e robustez, aplicando princípios fundamentais de Engenharia de Software e padrões de código limpo.

---

## Objetivo da Refatoração

O código legado apresentava problemas como falta de encapsulamento, estruturas rígidas de decisão, baixa coesão, múltiplas responsabilidades, ausência de validações e duplicações de lógica.  
A meta deste projeto foi reconstruir o módulo com foco em clareza, modularidade e segurança, estabelecendo uma arquitetura sustentável e preparada para evoluções futuras.

---

## Principais Melhorias Implementadas

### Entidade de domínio imutável  
A classe `Entrega` foi criada para representar o pedido de forma segura e validada. Suas propriedades são finais e verificadas no construtor, evitando estados inválidos.

### Estratégias de cálculo de frete  
Foi definida a interface `CalculadoraFrete`, permitindo a implementação de diferentes lógicas de frete sem alterar código existente.  
Implementações disponíveis: `FreteExpresso`, `FretePadrao` e `FreteEconomico`.

### Fábrica de fretes  
A classe `FreteFactory` elimina o uso de condicionais rígidos, permitindo a escolha dinâmica da estratégia adequada e facilitando a expansão do sistema.

### Serviços especializados  
O sistema foi organizado em serviços específicos, como o `EtiquetaService` e o `PromocaoService`, cada um com uma responsabilidade clara.

### Validações e tratamento de erros  
Foram incluídas exceções personalizadas e verificações explícitas, garantindo robustez e previsibilidade no domínio.

### Testes automatizados  
O repositório inclui testes que validam cálculos de frete e a geração de resumos e etiquetas, demonstrando o correto funcionamento do módulo.

---


Essa estrutura separa claramente domínio, regras de frete, serviços e testes, resultando em um projeto previsível, organizado e facilmente extensível.

---

## Como Executar o Projeto no IntelliJ

1. Abra o IntelliJ IDEA.  
2. Vá em *File > New > Project from Existing Sources*.  
3. Selecione o diretório deste repositório.  
4. Importe como projeto Java (ou Maven, caso aplicável).  
5. Aguarde o carregamento do ambiente.  
6. Acesse a pasta `src/test/java` e execute os testes para validar o funcionamento.

A aplicação não possui interface gráfica.  
A verificação prática é realizada através dos testes unitários.

---

## Testes Automatizados

Os testes implementados garantem que:

- Cada estratégia de frete retorna os valores corretos  
- Nenhum cálculo resulta em valores inválidos  
- O resumo gerado contém informações essenciais do pedido  

Esses testes reforçam a confiabilidade e a robustez do sistema.

---

## Decisões de Design

As escolhas de projeto seguiram princípios como responsabilidade única, aberto-fechado, entidade imutável, injeção de dependências e separação de camadas.  
Essas decisões tornaram o código mais limpo, previsível e simples de manter ou expandir.

---

## Sobre o Trabalho Acadêmico

Este repositório faz parte da entrega final da disciplina e contém:

- Refatoração completa do código legado  
- Arquitetura modularizada  
- Aplicação das boas práticas estudadas  
- Testes automatizados que comprovam o funcionamento do módulo  

O projeto demonstra a importância de organização estrutural e de decisões de design bem fundamentadas.

---

## Autor

Desenvolvido por **Rodrigo Moro**, estudante de Engenharia de Software.
