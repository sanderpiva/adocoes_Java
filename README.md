# 🐾 Sistema de Adoções

Aplicação web em Java para gerenciar animais, adotantes e adoções. A interface é feita com JSP, CSS e JavaScript, e os dados são armazenados em MySQL por meio de JDBC.

## 📋 Funcionalidades

- CRUD de animais.
- CRUD de adotantes.
- Registro de adoções.
- Listagem de adoções com dados do adotante e do animal.
- Cancelamento/desfazimento de adoções.
- Controle automático da disponibilidade dos animais.

## 🚀 Tecnologias

- Java 17
- Jakarta Servlet/JSP
- Apache Tomcat 10.0
- MySQL
- JDBC com MySQL Connector/J 8.0.28
- HTML, CSS e JavaScript

## 🛠️ Estrutura do Banco de Dados Estrutura

```text
src/main/java/
  config/       Configuração da conexão JDBC
  controller/   Servlet de roteamento e controladores
  model/        Entidades e operações com o banco

src/main/webapp/
  index.jsp      Página inicial
  css/           Estilos
  js/            Scripts da interface
  view/          Páginas JSP
  WEB-INF/lib/   MySQL Connector/J

base-adocoes/
  adocoes.sql   Estrutura e dados iniciais do banco

build/classes/  Classes Java já compiladas
```

## 🛠️ Banco de dados

O projeto espera um banco chamado `adocoes`.

A base de dados **base-adocoes/adocoes.sql** contém:

- `adotantes`: adotantes cadastrados.
- `animais`: animais cadastrados e seu campo `disponivel`.
- `adocoes`: registros de adoção, incluindo adotante, animal, data e status.
- Chaves estrangeiras entre `adocoes`, `adotantes` e `animais`.
- Dados de exemplo.

No MySQL, crie o banco e importe o arquivo:

```sql
CREATE DATABASE adocoes
  CHARACTER SET latin1
  COLLATE latin1_swedish_ci;
```

```bash
mysql -u root -p adocoes < base-adocoes/adocoes.sql
```

No Windows PowerShell, use o caminho completo do executável do MySQL ou adicione-o ao `PATH`. Também é possível importar o arquivo pelo phpMyAdmin: selecione o banco `adocoes` e execute o conteúdo de `base-adocoes/adocoes.sql`.

## 📋 Configuração da conexão

Edite **src/main/java/config/Conecta.java** caso o MySQL não use os valores abaixo:

```java
private static final String URL = "jdbc:mysql://localhost:3306/adocoes";
private static final String USUARIO = "root";
private static final String SENHA = "";
```

O usuário configurado precisa ter acesso de leitura e escrita ao banco `adocoes`.

## 📂 Executar no Eclipse

1. Instale JDK 17 e Apache Tomcat 10.0.
2. Instale o Eclipse IDE for Enterprise Java and Web Developers.
3. Selecione **File > Import > Existing Projects into Workspace**.
4. Abra a pasta `adocoes` e conclua a importação.
5. Em **Server Runtime Environments**, adicione o Apache Tomcat 10.0.
6. Configure o projeto como módulo web no Tomcat.
7. Inicie o servidor e abra a aplicação:

```text
http://localhost:8080/adocoes/
```

O contexto da aplicação pode ser diferente dependendo do nome configurado no Eclipse. Ajuste a URL conforme o contexto publicado pelo Tomcat.

## 📋 Fluxo da aplicação

O **DispatcherServlet** contido em **src/main/java/controller/DispatcherServlet.java** recebe as requisições em `/router`. Os parâmetros `controller` e `acao` indicam a operação solicitada.

Exemplo:

```text
router?controller=Animais&acao=view_listar
```

Ao registrar uma adoção, o animal correspondente é marcado como indisponível. Ao cancelar uma adoção, o registro é removido e o animal volta a ficar disponível.

## 📋 Observações

- O projeto não usa Maven, Gradle ou Spring Boot.
- Os dados do arquivo SQL são fictícios e podem ser substituídos conforme necessário.
- O campo `status` existente em `adocoes` não é usado pela lógica atual de cancelamento; a operação atual remove o registro e altera a disponibilidade do animal.

## 📸 Preview do Sistema Fotos do sistema em operação

<img width="810" height="438" alt="1" src="img/1.jpg" />

<img width="809" height="436" alt="2" src="img/2.jpg" />

<img width="816" height="434" alt="3" src="img/3.jpg" />

<img width="811" height="475" alt="4" src="img/4.jpg" />

## Autor
Sander Gustavo Piva
