Conversor de Moedas Dinâmico - Java Backend
Este projeto é um Conversor de Moedas interativo que consome dados em tempo real de uma API externa.
Desenvolvido durante um sprint intensivo de estudos, o foco principal foi aplicar conceitos de Arquitetura Limpa, 
Programação Orientada a Objetos e Manipulação de JSON.

Funcionalidades
Cotação em Tempo Real -> Integração com a AwesomeAPI para obter valores atualizados de Dólar, Euro e Bitcoin.

Menu Interativo -> Interface via console que permite múltiplas consultas sem encerrar o programa.

Histórico de Consultas -> Armazenamento em memória de todas as conversões realizadas durante a sessão.

Registro de Data/Hora -> Cada consulta no histórico é carimbada com o momento exato da requisição.

Tratamento de Erros -> Validação de entradas do usuário e tratamento de exceções de rede.

Tecnologias Utilizadas
Java 25: Versão moderna da linguagem.
Maven: Gestão de dependências.

Gson (Google): Biblioteca para conversão de JSON para Objetos Java (POJO).

HttpClient: Para requisições HTTP assíncronas e robustas.

Java Time API: Para formatação e manipulação de datas.

Arquitetura do Projeto
O projeto foi construído seguindo o princípio de Responsabilidade Única (SRP):

Moeda (Model): Representação dos dados e lógica interna do objeto.

ConsultaApiService (Service): Camada isolada responsável exclusivamente pela comunicação externa e parsing de JSON.

Principal (UI/Application): Ponto de entrada que gerencia a interação com o usuário e o fluxo da aplicação.

Como Executar
Clone o repositório:

Bash
git clone https://github.com/DiegoMacedo/conversor-moedas
Importe o projeto em sua IDE (IntelliJ IDEA, Eclipse ou VS Code).

Certifique-se de que o Maven baixou a dependência do gson.

Execute a classe Principal.java.

Evolução Pessoal
Este projeto marcou minha transição do Java básico para o desenvolvimento de aplicações integradas. Durante o desenvolvimento, aprofundei conhecimentos em:

Serialização e Deserialização de dados.

Arquitetura desacoplada (separação de lógica de negócio e interface).

Uso eficiente de Coleções (List, ArrayList).

<img width="356" height="270" alt="image" src="https://github.com/user-attachments/assets/8812fb70-799d-4398-a6e6-2859da4582b7" />


Desenvolvido por:  Diego Macedo de Oliveira.
