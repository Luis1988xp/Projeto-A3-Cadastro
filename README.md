# Sistema de Cadastro de Funcionários

Sistema de gerenciamento de funcionários desenvolvido em Java, que permite cadastrar, consultar, modificar e gerenciar informações de funcionários efetivos e temporários, além de calcular folhas de pagamento.

## 📋 Descrição

Este sistema oferece uma solução completa para o gerenciamento de funcionários de uma empresa, com suporte para dois tipos de contratação:
- **Funcionários Efetivos**: Funcionários com contrato CLT, que recebem bônus anual e adicional por experiência
- **Funcionários Temporários**: Funcionários com contrato temporário, com data de término definida

O sistema também gerencia departamentos e calcula folhas de pagamento com diferentes visões (por funcionário, por departamento e total geral).

## 🚀 Funcionalidades

### Gerenciamento de Funcionários
- ✅ Cadastrar funcionários (efetivos ou temporários)
- ✅ Listar todos os funcionários cadastrados
- ✅ Buscar funcionário por nome
- ✅ Remover funcionário (com confirmação)
- ✅ Modificar dados de funcionários existentes

### Folha de Pagamento
- 💰 Visualizar pagamento individual por funcionário
- 💰 Calcular total de pagamento por departamento
- 💰 Calcular total geral da folha de pagamento

### Departamentos
- 🏢 Gerenciamento automático de departamentos
- 🏢 Associação de funcionários a departamentos

## 🏗️ Estrutura do Projeto

```
Sistema de cadastro/
│
├── Programa.java              # Classe principal com menu interativo
├── Funcionario.java           # Classe base para funcionários
├── FuncionarioEfetivo.java    # Classe para funcionários efetivos (CLT)
├── FuncionarioTemporario.java # Classe para funcionários temporários
├── Departamento.java          # Classe para departamentos
├── FolhaPagamento.java        # Classe para cálculos de folha de pagamento
└── README.md                  # Este arquivo
```

## 📦 Classes e Responsabilidades

### `Funcionario`
Classe abstrata base que contém os atributos comuns a todos os funcionários:
- Nome, CPF, Cargo
- Salário Base
- Data de Admissão
- Departamento

### `FuncionarioEfetivo`
Herda de `Funcionario` e adiciona:
- Anos de Experiência
- Bônus Anual
- Cálculo de salário com adicional por experiência (5% por ano)

### `FuncionarioTemporario`
Herda de `Funcionario` e adiciona:
- Data de Fim do Contrato
- Valor da Hora Extra
- Salário base sem adicionais

### `Departamento`
Representa um departamento da empresa:
- Nome do departamento
- Código identificador

### `FolhaPagamento`
Gerencia os cálculos de pagamento:
- Salário por funcionário
- Total por departamento
- Total geral

### `Programa`
Classe principal que contém:
- Menu interativo
- Interface com o usuário
- Coordenação de todas as operações

## 💻 Requisitos

- **Java JDK 8 ou superior**
- Qualquer IDE Java ou compilador via linha de comando

## 🔧 Como Executar

### Compilação

Compile todos os arquivos `.java`:

```bash
javac -encoding UTF-8 *.java
```

### Execução

Execute a classe principal:

```bash
java Programa
```

## 📖 Como Usar

Ao executar o programa, você verá um menu com as seguintes opções:

```
---------- MENU PRINCIPAL ----------
1 - Cadastrar funcionário
2 - Listar funcionários
3 - Buscar funcionário
4 - Remover funcionário
5 - Modificar funcionário
6 - Exibir folha de pagamento
7 - Sair
-------------------------------------
```

### Exemplo de Uso

1. **Cadastrar Funcionário**: Escolha a opção 1, selecione o tipo (Efetivo ou Temporário) e preencha os dados solicitados.

2. **Listar Funcionários**: Opção 2 exibe todos os funcionários em formato tabular.

3. **Buscar Funcionário**: Opção 3 permite buscar um funcionário específico pelo nome.

4. **Folha de Pagamento**: Opção 6 oferece submenu para visualizar:
   - Pagamento por funcionário
   - Total por departamento
   - Total geral

## 🎯 Características Técnicas

- **Programação Orientada a Objetos**: Uso de herança, encapsulamento e polimorfismo
- **Collections**: Utilização de `ArrayList` para armazenamento dinâmico
- **Interface de Linha de Comando**: Menu interativo via console
- **Cálculos Automáticos**: Sistema calcula salários automaticamente baseado no tipo de funcionário

## 📊 Dados de Teste

O sistema já vem com 8 funcionários cadastrados automaticamente para demonstração:
- 5 funcionários efetivos
- 3 funcionários temporários
- 4 departamentos pré-configurados (TI, RH, Vendas, Financeiro)

## 🔍 Funcionalidades Detalhadas

### Cálculo de Salário

- **Funcionário Efetivo**: 
  - Salário = Salário Base + (Salário Base × Anos de Experiência × 5%)
  
- **Funcionário Temporário**: 
  - Salário = Salário Base (sem adicionais)


### Modificação

A opção de modificar permite atualizar dados do funcionário mantendo os valores anteriores caso o campo seja deixado em branco.

## 📝 Notas

- O sistema utiliza armazenamento em memória (ArrayList), então os dados são perdidos ao encerrar o programa
- As datas devem ser informadas no formato `dd/mm/aaaa`
- Valores monetários são exibidos com 2 casas decimais

## 👨‍💻 Desenvolvimento

Este projeto foi desenvolvido como um sistema de gerenciamento de funcionários, demonstrando conceitos de:
- Herança e Polimorfismo
- Encapsulamento
- Collections Java
- Interface de usuário via console

## 📄 Licença

Este projeto é de uso educacional.

---

**Desenvolvido em Java** ☕

