# Projeto Maven - Módulo 37

Este projeto foi desenvolvido como parte da tarefa do Módulo 37 do curso de Back-End Java da EBAC. O objetivo é demonstrar a criação e o gerenciamento de um projeto Java usando o Apache Maven.

---

### **Objetivo do Projeto**

O projeto é uma aplicação Java simples que utiliza bibliotecas de terceiros gerenciadas pelo Maven para realizar tarefas básicas, como manipulação de dados JSON e utilidades de strings. Ele serve como um modelo para projetos futuros que necessitem de gerenciamento de dependências.

### **Bibliotecas Utilizadas**

As seguintes bibliotecas foram adicionadas ao `pom.xml` para demonstrar o gerenciamento de dependências do Maven:

1.  **Gson (`com.google.code.gson`)**: Uma biblioteca poderosa e leve para converter objetos Java em sua representação JSON e vice-versa.
2.  **Apache Commons Lang3 (`org.apache.commons.commons-lang3`)**: Fornece classes utilitárias para tarefas de rotina, como manipulação de strings, números, datas e muito mais.
3.  **JUnit Jupiter (`org.junit.jupiter.junit-jupiter-api`)**: Um framework para escrever e executar testes unitários. Embora não seja usado diretamente na classe principal, é uma dependência fundamental para garantir a qualidade do código.

---

### **Como Executar o Projeto**

Certifique-se de ter o Maven e o JDK 17 instalados em sua máquina.

1.  Navegue até o diretório raiz do projeto no seu terminal.
2.  Execute o seguinte comando para compilar e executar a aplicação:

```bash
mvn compile && mvn exec:java