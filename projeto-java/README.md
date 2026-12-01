# projeto-java


# Projeto sobre a franquia do Senhor dos Anéis

## **DIAGRAMA DE CLASSES**

![mermaid-diagram (1).png](mermaid-diagram%20%281%29.png)


## Sobre o Projeto 📖

O projeto consiste em um sistema de consulta desenvolvido em Java, com o objetivo de reunir informações sobre o universo cinematográfico de O Senhor dos Anéis e O Hobbit, baseado nas obras de J. R. R. Tolkien.

A aplicação permite consultar informações sobre os filmes, personagens, acontecimentos, batalhas, localidades, artefatos e relações entre personagens.

O sistema utiliza um banco de dados MySQL para armazenar as informações e disponibilizá-las por meio de um menu interativo no terminal.

## Filmes contemplados 🎬

O sistema considera os seis filmes das duas trilogias, organizados em ordem cronológica da narrativa:

**Trilogia O Hobbit 🏔️**

1. O Hobbit: Uma Jornada Inesperada (2012)
2. O Hobbit: A Desolação de Smaug (2013)
3. O Hobbit: A Batalha dos Cinco Exércitos (2014)

**Trilogia O Senhor dos Anéis 💍**

1. O Senhor dos Anéis: A Sociedade do Anel (2001)
2. O Senhor dos Anéis: As Duas Torres (2002)
3. O Senhor dos Anéis: O Retorno do Rei (2003)

## Funcionalidades do Sistema ⚙️

O sistema apresenta as seguintes opções de consulta:

1. **Consultar trilogias:** visualizar as trilogias disponíveis e suas descrições.
2. **Consultar filmes:** visualizar todos os filmes ou filtrar por trilogia.
3. **Consultar personagens:** visualizar personagens, consultar personagens de determinado filme ou pesquisar um personagem pelo ID.
4. **Consultar eventos:** visualizar acontecimentos da história ou filtrar por filme.
5. **Consultar batalhas:** visualizar as batalhas e seus resultados.
6. **Consultar localidades:** visualizar os lugares importantes da Terra-média.
7. **Consultar artefatos:** visualizar artefatos ou consultar os artefatos relacionados a um personagem.
8. **Consultar relações:** visualizar as relações entre personagens ou pesquisar as relações de determinado personagem.

## Estrutura do Projeto 📂

O projeto foi organizado em pacotes para separar as responsabilidades de cada classe.

```text
school.sptech
│
├── conexao
│   └── ConexaoBanco.java
│
├── dao
│   ├── TrilogiaDAO.java
│   ├── FilmeDAO.java
│   ├── PersonagemDAO.java
│   ├── EventoDAO.java
│   ├── BatalhaDAO.java
│   ├── LocalidadeDAO.java
│   ├── ArtefatoDAO.java
│   └── RelacaoPersonagemDAO.java
│
├── service
│   └── EnciclopediaService.java
│
├── view
│   └── Menu.java
│
├── Main.java
│
└── Entidades
    ├── Personagem.java
    ├── Hobbit.java
    ├── Humano.java
    ├── Elfo.java
    ├── Anao.java
    ├── Maia.java
    ├── Trilogia.java
    ├── Filme.java
    ├── Evento.java
    ├── Batalha.java
    ├── Localidade.java
    ├── Artefato.java
    └── RelacaoPersonagem.java
```

*Observação: as entidades ficam diretamente no pacote `school.sptech` no projeto.*

## Classes e suas Responsabilidades 🧩

### Classes de Entidade

As entidades representam os dados armazenados no banco de dados. Cada classe possui atributos privados e métodos getters e setters para respeitar o encapsulamento.

#### Classe `Personagem`

Classe abstrata que representa um personagem da Terra-média.

**Atributos:**
- `Integer id`
- `String nome`
- `String descricao`
- `String origem`
- `String historia`

**Métodos:**
- Getters e setters dos atributos.
- `exibirFicha()`: método abstrato que deve ser implementado pelas classes filhas.

#### Classes `Hobbit`, `Humano`, `Elfo`, `Anao` e `Maia`

Essas classes herdam de `Personagem`, utilizando o conceito de herança e adicionando características específicas de cada tipo.

**Atributos adicionais:**

- `Hobbit`: `String caracteristica`.
- `Humano`: `String reino`.
- `Elfo`: `String habilidade`.
- `Anao`: `String especialidade`.
- `Maia`: `String ordem`.

**Métodos:**
- Getters e setters dos atributos específicos.
- `exibirFicha()`: apresenta as informações do personagem de acordo com seu tipo.

#### Classe `Trilogia`

Representa uma das trilogias do sistema.

**Atributos:**
- `Integer id`
- `String nome`
- `String descricao`

**Métodos:**
- Getters e setters.
- `exibirDetalhes()`: apresenta as informações da trilogia.

#### Classe `Filme`

Representa um dos seis filmes cadastrados no banco de dados.

**Atributos:**
- `Integer id`
- `String titulo`
- `Integer anoLancamento`
- `String sinopse`
- `Integer ordemNarrativa`
- `Integer idTrilogia`

**Métodos:**
- Getters e setters.
- `exibirDetalhes()`: apresenta os detalhes do filme.

#### Classe `Evento`

Representa um acontecimento importante da história.

**Atributos:**
- `Integer id`
- `String nome`
- `String descricao`
- `Integer ordemCronologica`
- `Integer idFilme`
- `Integer idLocalidade`

**Métodos:**
- Getters e setters.
- `exibirDetalhes()`: apresenta as informações do evento.

#### Classe `Batalha`

Herda de `Evento` e representa uma batalha importante da história.

**Atributos adicionais:**
- `String resultado`
- `String exercitosEnvolvidos`

**Métodos:**
- Getters e setters.
- `exibirResultado()`: apresenta o resultado e os exércitos envolvidos na batalha.

#### Classe `Localidade`

Representa os lugares importantes da Terra-média.

**Atributos:**
- `Integer id`
- `String nome`
- `String descricao`
- `String regiao`

**Métodos:**
- Getters e setters.
- `exibirDetalhes()`: apresenta as informações da localidade.

#### Classe `Artefato`

Representa objetos importantes presentes nas histórias.

**Atributos:**
- `Integer id`
- `String nome`
- `String descricao`
- `String poder`

**Métodos:**
- Getters e setters.
- `exibirDetalhes()`: apresenta as informações do artefato.

#### Classe `RelacaoPersonagem`

Representa a relação existente entre dois personagens.

**Atributos:**
- `Integer id`
- `Integer idPersonagemA`
- `Integer idPersonagemB`
- `String tipoRelacao`
- `String descricao`

**Métodos:**
- Getters e setters.
- `exibirRelacao()`: apresenta as informações sobre a relação entre os personagens.

## Camada de Acesso aos Dados (DAO) 🗄️

As classes DAO são responsáveis por realizar as consultas no banco de dados. Elas utilizam JDBC para executar comandos SQL e transformar os resultados em objetos Java.

### Classe `TrilogiaDAO`

**Métodos:**
- `listarTodas()`: consulta e retorna todas as trilogias cadastradas.

### Classe `FilmeDAO`

**Métodos:**
- `listarTodos()`: consulta todos os filmes.
- `listarPorTrilogia(Integer idTrilogia)`: consulta os filmes de uma trilogia específica.
- `buscarPorId(Integer id)`: procura um filme pelo seu ID.
- `mapearFilme(ResultSet resultado)`: transforma o resultado da consulta em um objeto `Filme`.

### Classe `PersonagemDAO`

**Métodos:**
- `listarTodos()`: consulta todos os personagens.
- `buscarPorId(Integer id)`: procura um personagem pelo ID.
- `listarPorFilme(Integer idFilme)`: consulta os personagens que aparecem em determinado filme.
- `mapearPersonagem(ResultSet resultado)`: transforma o resultado da consulta em um objeto da classe correspondente ao tipo do personagem.

### Classe `EventoDAO`

**Métodos:**
- `listarTodos()`: consulta todos os eventos.
- `listarPorFilme(Integer idFilme)`: consulta os eventos relacionados a determinado filme.
- `mapearEvento(ResultSet resultado)`: transforma o resultado da consulta em um objeto `Evento`.

### Classe `BatalhaDAO`

**Métodos:**
- `listarTodas()`: consulta todas as batalhas cadastradas.

### Classe `LocalidadeDAO`

**Métodos:**
- `listarTodas()`: consulta todas as localidades cadastradas.

### Classe `ArtefatoDAO`

**Métodos:**
- `listarTodos()`: consulta todos os artefatos.
- `listarPorPersonagem(Integer idPersonagem)`: consulta os artefatos relacionados a determinado personagem.

### Classe `RelacaoPersonagemDAO`

**Métodos:**
- `listarTodas()`: consulta todas as relações entre personagens.
- `listarPorPersonagem(Integer idPersonagem)`: consulta as relações de um personagem específico.

## Camada de Serviço (Service) ⚙️

### Classe `EnciclopediaService`

A classe `EnciclopediaService` funciona como intermediária entre o menu e as classes DAO.

Sua responsabilidade é organizar e disponibilizar os métodos de consulta utilizados pela aplicação.

**Métodos:**

- `listarTrilogias()`: retorna todas as trilogias.
- `listarFilmes()`: retorna todos os filmes.
- `listarFilmesPorTrilogia(Integer idTrilogia)`: retorna os filmes de uma trilogia.
- `buscarFilme(Integer id)`: procura um filme pelo ID.
- `listarPersonagens()`: retorna todos os personagens.
- `buscarPersonagem(Integer id)`: procura um personagem pelo ID.
- `listarPersonagensPorFilme(Integer idFilme)`: retorna os personagens de um filme.
- `listarEventos()`: retorna todos os eventos.
- `listarEventosPorFilme(Integer idFilme)`: retorna os eventos de um filme.
- `listarBatalhas()`: retorna todas as batalhas.
- `listarLocalidades()`: retorna todas as localidades.
- `listarArtefatos()`: retorna todos os artefatos.
- `listarArtefatosPorPersonagem(Integer idPersonagem)`: retorna os artefatos de um personagem.
- `listarRelacoes()`: retorna todas as relações entre personagens.
- `listarRelacoesPorPersonagem(Integer idPersonagem)`: retorna as relações de um personagem.

## Camada de Visualização (View) 💻

### Classe `Menu`

A classe `Menu` é responsável pela interação com o usuário por meio do terminal.

Ela apresenta as opções disponíveis, recebe as escolhas e chama os métodos da classe `EnciclopediaService` para realizar as consultas.

**Métodos:**

- `main(String[] args)`: inicia a aplicação e chama o menu principal.
- `exibirMenu()`: apresenta as opções de consulta e controla a navegação pelo sistema.
- `consultarTrilogias()`: exibe as trilogias cadastradas.
- `consultarFilmes()`: permite consultar todos os filmes ou filtrar por trilogia.
- `consultarPersonagens()`: permite consultar todos os personagens, pesquisar por filme ou pelo ID.
- `exibirPersonagens(List<Personagem> personagens)`: apresenta a ficha dos personagens encontrados.
- `consultarEventos()`: permite consultar todos os eventos ou filtrar por filme.
- `consultarBatalhas()`: apresenta as batalhas cadastradas.
- `consultarLocalidades()`: apresenta as localidades cadastradas.
- `consultarArtefatos()`: permite consultar todos os artefatos ou filtrar por personagem.
- `consultarRelacoes()`: permite consultar todas as relações ou filtrar por personagem.
- `lerInteiro(String mensagem)`: recebe um valor inteiro digitado pelo usuário e verifica se a entrada é válida.

## Conexão com o Banco de Dados 🔌

### Classe `ConexaoBanco`

Localizada no pacote `school.sptech.conexao`, é responsável por estabelecer a conexão entre a aplicação Java e o banco de dados MySQL.

**Método:**

- `conectar()`: utiliza `DriverManager.getConnection()` para estabelecer a conexão com o banco de dados. Caso ocorra um erro, apresenta a mensagem correspondente e retorna `null`.

## Banco de Dados MySQL 🗃️

O banco de dados utilizado no projeto possui o nome:

`cronicas_terra_media`

Ele armazena as informações necessárias para o funcionamento da enciclopédia.

**Tabelas utilizadas:**

1. `trilogia`
2. `filme`
3. `personagem`
4. `hobbit`
5. `humano`
6. `elfo`
7. `anao`
8. `maia`
9. `localidade`
10. `evento`
11. `batalha`
12. `artefato`
13. `personagem_filme`
14. `personagem_evento`
15. `personagem_artefato`
16. `relacao_personagem`

As tabelas possuem relacionamentos por meio de chaves primárias e estrangeiras, permitindo associar personagens aos filmes, eventos e artefatos, além de registrar as relações entre personagens.

## Conceitos de Programação Orientada a Objetos utilizados 🧠

**Encapsulamento:** os atributos das entidades são privados e o acesso é realizado por meio de getters e setters.

**Herança:** as classes `Hobbit`, `Humano`, `Elfo`, `Anao` e `Maia` herdam os atributos e comportamentos da classe abstrata `Personagem`. A classe `Batalha` também herda de `Evento`.

**Abstração:** a classe `Personagem` é abstrata e define uma estrutura comum para os diferentes tipos de personagens.

**Polimorfismo:** o método `exibirFicha()` é implementado de maneiras diferentes pelas classes que herdam de `Personagem`, permitindo que cada tipo apresente suas próprias informações.

## Como executar o projeto? 🚀

1. Tenha o **Java JDK** e o **MySQL** instalados.
2. Abra o projeto na IDE de sua preferência, como IntelliJ IDEA.
3. Crie o banco de dados `cronicas_terra_media` no MySQL.
4. Execute o script SQL do projeto para criar as tabelas e inserir os dados.
5. Confira as informações de conexão na classe `ConexaoBanco`.
6. Verifique se a dependência do MySQL Connector/J está configurada no `pom.xml`.
7. Execute a classe `Menu` ou a classe principal configurada para iniciar a aplicação.
8. Utilize as opções exibidas no terminal para consultar as informações da Terra-média.

## Tecnologias utilizadas 🛠️

- **Java:** desenvolvimento da aplicação e implementação da lógica do sistema.
- **MySQL:** armazenamento das informações.
- **JDBC:** comunicação entre Java e MySQL.
- **Maven:** gerenciamento das dependências.
- **IntelliJ IDEA:** ambiente de desenvolvimento.