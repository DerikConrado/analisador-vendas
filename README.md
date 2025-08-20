# Analisador de Vendas em Java

## 📜 Visão Geral

Este é um projeto de portfólio que consiste em uma aplicação de console desenvolvida em Java para analisar dados de vendas de um restaurante. A aplicação lê um arquivo `restaurant_orders.csv`, processa os dados e gera um relatório com métricas de negócio importantes, demonstrando habilidades em manipulação de arquivos, processamento de dados e gerenciamento de dependências com Maven.

## ✨ Funcionalidades

O programa realiza as seguintes análises:
- **Cálculo do Faturamento Total**: Soma o valor de todos os pedidos (`quantidade * preço`).
- **Identificação do Item Mais Vendido**: Encontra o produto com a maior quantidade total vendida.
- **Análise de Vendas por Categoria**: Agrupa o faturamento total para cada categoria de produto (ex: Main, Starter, Dessert).

## 🚀 Tecnologias Utilizadas

- **Java 11 (ou superior)**
- **Maven**: Para gerenciamento de dependências e do ciclo de vida do projeto.
- **Apache Commons CSV**: Biblioteca para leitura e parsing de arquivos `.csv` de forma robusta.
- **Visual Studio Code**: Como ambiente de desenvolvimento.

## ⚙️ Como Executar

Para rodar este projeto localmente, siga os passos abaixo.

### Pré-requisitos

- **JDK 11** (ou uma versão mais recente) instalado.
- **Apache Maven** instalado e configurado no seu PATH.
- O arquivo de dados `restaurant_orders.csv` deve estar na pasta raiz do projeto.

### Passos

1.  **Clone o repositório:**
    ```bash
    git clone [URL-DO-SEU-REPOSITORIO]
    cd analisador-vendas
    ```

2.  **Compile o projeto e baixe as dependências:**
    Use o Maven para compilar o código-fonte e garantir que a biblioteca `commons-csv` seja baixada.
    ```bash
    mvn clean install
    ```
    Você deve ver uma mensagem de `BUILD SUCCESS` ao final.

3.  **Execute a aplicação:**
    Use o plugin `exec-maven-plugin` para rodar o programa.
    ```bash
    mvn exec:java -Dexec.mainClass="com.seuportfolio.Main"
    ```

## 📊 Saída Esperada

Após a execução, você verá o seguinte relatório no seu terminal:

```
Iniciando a análise do arquivo: restaurant_orders.csv
====================================
   ANÁLISE DE VENDAS DO RESTAURANTE   
====================================
Faturamento Total: R$ 26511.13

Item Mais Vendido: Massa (1519 unidades)

Faturamento por Categoria:
  - Sobremesa   : R$ 8605.32
  - Prato Principal      : R$ 9331.76
  - Entrada   : R$ 8574.05
====================================
