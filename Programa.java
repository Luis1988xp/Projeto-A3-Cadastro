import java.util.ArrayList;
import java.util.Scanner;

/**
 * Classe principal do sistema de cadastro de funcionários.
 * Esta classe contém o método main e gerencia toda a interface do usuário.
 */
public class Programa {
    // Lista para armazenar todos os funcionários cadastrados
    private static ArrayList<Funcionario> funcionarios = new ArrayList<>();
    
    // Lista para armazenar os departamentos
    private static ArrayList<Departamento> departamentos = new ArrayList<>();
    
    // Objeto Scanner para ler dados do teclado
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * Método principal do programa.
     * Inicia o sistema e exibe o menu principal.
     * 
     * @param args Argumentos da linha de comando (não utilizados)
     */
    public static void main(String[] args) {
        // Cadastra automaticamente funcionários para teste
        cadastrarFuncionariosAutomaticos();
        
        // Exibe mensagem de boas-vindas
        System.out.println("========================================");
        System.out.println("  SISTEMA DE CADASTRO DE FUNCIONÁRIOS  ");
        System.out.println("========================================\n");
        
        // Variável para controlar o loop do menu
        int opcao = 0;
        
        // Loop principal do programa
        while (opcao != 7) {
            // Exibe o menu de opções
            exibirMenu();
            // Lê a opção escolhida pelo usuário
            opcao = scanner.nextInt();
            // Limpa o buffer do teclado
            scanner.nextLine();
            
            // Executa a ação conforme a opção escolhida
            switch (opcao) {
                case 1:
                    cadastrarFuncionario();
                    break;
                case 2:
                    listarFuncionarios();
                    break;
                case 3:
                    buscarFuncionario();
                    break;
                case 4:
                    removerFuncionario();
                    break;
                case 5:
                    modificarFuncionario();
                    break;
                case 6:
                    exibirFolhaPagamento();
                    break;
                case 7:
                    System.out.println("\nSaindo do sistema...");
                    System.out.println("Obrigado por usar o sistema!");
                    break;
                default:
                    System.out.println("\nOpção inválida! Tente novamente.\n");
            }
        }
        
        // Fecha o scanner
        scanner.close();
    }
    
    /**
     * Exibe o menu principal com todas as opções disponíveis.
     */
    public static void exibirMenu() {
        System.out.println("---------- MENU PRINCIPAL ----------");
        System.out.println("1 - Cadastrar funcionário");
        System.out.println("2 - Listar funcionários");
        System.out.println("3 - Buscar funcionário");
        System.out.println("4 - Remover funcionário");
        System.out.println("5 - Modificar funcionário");
        System.out.println("6 - Exibir folha de pagamento");
        System.out.println("7 - Sair");
        System.out.println("-------------------------------------");
        System.out.print("Escolha uma opção: ");
    }
    
    /**
     * Cadastra um novo funcionário no sistema.
     * O usuário escolhe se quer cadastrar um funcionário efetivo ou temporário.
     */
    public static void cadastrarFuncionario() {
        System.out.println("\n---------- CADASTRO DE FUNCIONÁRIO ----------");
        System.out.println("1 - Funcionário Efetivo");
        System.out.println("2 - Funcionário Temporário");
        System.out.print("Escolha o tipo: ");
        int tipo = scanner.nextInt();
        scanner.nextLine();
        
        // Lê os dados básicos do funcionário
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Cargo: ");
        String cargo = scanner.nextLine();
        System.out.print("Salário Base: R$ ");
        double salarioBase = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Data de Admissão (dd/mm/aaaa): ");
        String dataAdmissao = scanner.nextLine();
        
        // Lista os departamentos disponíveis
        System.out.println("\nDepartamentos disponíveis:");
        for (int i = 0; i < departamentos.size(); i++) {
            System.out.println((i + 1) + " - " + departamentos.get(i).getNome());
        }
        System.out.print("Escolha o departamento (número): ");
        int indiceDept = scanner.nextInt() - 1;
        scanner.nextLine();
        Departamento departamento = departamentos.get(indiceDept);
        
        // Cadastra conforme o tipo escolhido
        if (tipo == 1) {
            // Cadastra funcionário efetivo
            System.out.print("Anos de Experiência: ");
            int anosExperiencia = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Bônus Anual: R$ ");
            double bonusAnual = scanner.nextDouble();
            scanner.nextLine();
            
            FuncionarioEfetivo func = new FuncionarioEfetivo(nome, cpf, cargo, salarioBase, 
                                                             dataAdmissao, departamento, 
                                                             anosExperiencia, bonusAnual);
            funcionarios.add(func);
            System.out.println("\nFuncionário efetivo cadastrado com sucesso!");
        } else if (tipo == 2) {
            // Cadastra funcionário temporário
            System.out.print("Data de Fim do Contrato (dd/mm/aaaa): ");
            String dataFimContrato = scanner.nextLine();
            System.out.print("Valor Hora Extra: R$ ");
            double valorHoraExtra = scanner.nextDouble();
            scanner.nextLine();
            
            FuncionarioTemporario func = new FuncionarioTemporario(nome, cpf, cargo, salarioBase, 
                                                                   dataAdmissao, departamento, 
                                                                   dataFimContrato, valorHoraExtra);
            funcionarios.add(func);
            System.out.println("\nFuncionário temporário cadastrado com sucesso!");
        }
        
        System.out.println();
    }
    
    /**
     * Lista todos os funcionários cadastrados em formato tabular.
     * Exibe pelo menos 3 atributos de cada funcionário.
     */
    public static void listarFuncionarios() {
        System.out.println("\n---------- LISTA DE FUNCIONÁRIOS ----------");
        
        // Verifica se há funcionários cadastrados
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.\n");
            return;
        }
        
        // Cabeçalho da tabela
        System.out.printf("%-20s %-15s %-20s %-15s\n", "NOME", "CPF", "CARGO", "SALÁRIO BASE");
        System.out.println("------------------------------------------------------------");
        
        // Exibe cada funcionário em formato tabular  Para cada funcionário na lista, imprime uma linha formatada com o nome, cpf, cargo e salário base
        for (Funcionario funcionario : funcionarios) {
            System.out.printf("%-20s %-15s %-20s R$ %-10.2f\n", 
                            funcionario.getNome(), 
                            funcionario.getCpf(), 
                            funcionario.getCargo(), 
                            funcionario.getSalarioBase());
        }
        
        System.out.println();
    }
    
    /**
     * Busca um funcionário pelo nome e mostra todos os dados dele.
     * Exibe todos os 5 atributos principais do funcionário.
     */
    public static void buscarFuncionario() {
        System.out.println("\n---------- BUSCAR FUNCIONÁRIO ----------");
        System.out.print("Digite o nome do funcionário: ");
        String nome = scanner.nextLine();
        
        // Procura o funcionário na lista
        Funcionario funcionarioEncontrado = null;
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getNome().equalsIgnoreCase(nome)) {
                funcionarioEncontrado = funcionario;
                break;
            }
        }
        
          // Se for um FuncionarioEfetivo, mostra os campos específicos
        if (funcionarioEncontrado != null) {
            System.out.println("\n---------- DADOS DO FUNCIONÁRIO ----------");
            System.out.println("Nome: " + funcionarioEncontrado.getNome());
            System.out.println("CPF: " + funcionarioEncontrado.getCpf());
            System.out.println("Cargo: " + funcionarioEncontrado.getCargo());
            System.out.println("Salário Base: R$ " + String.format("%.2f", funcionarioEncontrado.getSalarioBase()));
            System.out.println("Data de Admissão: " + funcionarioEncontrado.getDataAdmissao());
            System.out.println("Departamento: " + funcionarioEncontrado.getDepartamento().getNome());
            
            // Exibe informações específicas conforme o tipo
            if (funcionarioEncontrado instanceof FuncionarioEfetivo) {
                FuncionarioEfetivo efetivo = (FuncionarioEfetivo) funcionarioEncontrado;
                System.out.println("Tipo: Efetivo");
                System.out.println("Anos de Experiência: " + efetivo.getAnosExperiencia());
                System.out.println("Bônus Anual: R$ " + String.format("%.2f", efetivo.getBonusAnual()));
            } else if (funcionarioEncontrado instanceof FuncionarioTemporario) {
                FuncionarioTemporario temporario = (FuncionarioTemporario) funcionarioEncontrado;
                System.out.println("Tipo: Temporário");
                System.out.println("Data Fim Contrato: " + temporario.getDataFimContrato());
                System.out.println("Valor Hora Extra: R$ " + String.format("%.2f", temporario.getValorHoraExtra()));
            }
            
            System.out.println("--------------------------------------------\n");
        } else {
            System.out.println("\nFuncionário não encontrado!\n");
        }
    }
    
    /**
     * Remove um funcionário do sistema após confirmação do usuário.
     */
    public static void removerFuncionario() {
        System.out.println("\n---------- REMOVER FUNCIONÁRIO ----------");
        System.out.print("Digite o nome do funcionário a ser removido: ");
        String nome = scanner.nextLine();
        
        // Procura o funcionário na lista
        Funcionario funcionarioEncontrado = null;
        int indice = -1;
        for (int i = 0; i < funcionarios.size(); i++) {
            if (funcionarios.get(i).getNome().equalsIgnoreCase(nome)) {
                funcionarioEncontrado = funcionarios.get(i);
                indice = i;
                break;
            }
        }
        
        // Se encontrou, pede confirmação
        if (funcionarioEncontrado != null) {
            System.out.println("\nFuncionário encontrado:");
            System.out.println("Nome: " + funcionarioEncontrado.getNome());
            System.out.println("CPF: " + funcionarioEncontrado.getCpf());
            System.out.println("Cargo: " + funcionarioEncontrado.getCargo());
            System.out.print("\nDeseja realmente remover este funcionário? (s/n): ");
            String confirmacao = scanner.nextLine();
            
            // Remove se confirmado
            if (confirmacao.equalsIgnoreCase("s")) {
                funcionarios.remove(indice);
                System.out.println("\nFuncionário removido com sucesso!\n");
            } else {
                System.out.println("\nRemoção cancelada.\n");
            }
        } else {
            System.out.println("\nFuncionário não encontrado!\n");
        }
    }
    
    /**
     * Modifica os dados de um funcionário cadastrado.
     */
    public static void modificarFuncionario() {
        System.out.println("\n---------- MODIFICAR FUNCIONÁRIO ----------");
        System.out.print("Digite o nome do funcionário a ser modificado: ");
        String nome = scanner.nextLine();
        
        // Procura o funcionário na lista
        Funcionario funcionarioEncontrado = null;
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getNome().equalsIgnoreCase(nome)) {
                funcionarioEncontrado = funcionario;
                break;
            }
        }
        
        // Se encontrou, permite modificar
        if (funcionarioEncontrado != null) {
            System.out.println("\nFuncionário encontrado. Digite os novos dados:");
            System.out.print("Nome (" + funcionarioEncontrado.getNome() + "): ");
            String novoNome = scanner.nextLine();
            if (!novoNome.isEmpty()) {
                funcionarioEncontrado.setNome(novoNome);
            }
            
            System.out.print("Cargo (" + funcionarioEncontrado.getCargo() + "): ");
            String novoCargo = scanner.nextLine();
            if (!novoCargo.isEmpty()) {
                funcionarioEncontrado.setCargo(novoCargo);
            }
            
            System.out.print("Salário Base (R$ " + funcionarioEncontrado.getSalarioBase() + "): ");
            String novoSalario = scanner.nextLine();
            if (!novoSalario.isEmpty()) {
                funcionarioEncontrado.setSalarioBase(Double.parseDouble(novoSalario));
            }
            
            // Modifica atributos específicos conforme o tipo
            if (funcionarioEncontrado instanceof FuncionarioEfetivo) {
                FuncionarioEfetivo efetivo = (FuncionarioEfetivo) funcionarioEncontrado;
                System.out.print("Anos de Experiência (" + efetivo.getAnosExperiencia() + "): ");
                String novaExp = scanner.nextLine();
                if (!novaExp.isEmpty()) {
                    efetivo.setAnosExperiencia(Integer.parseInt(novaExp));
                }
            } else if (funcionarioEncontrado instanceof FuncionarioTemporario) {
                FuncionarioTemporario temporario = (FuncionarioTemporario) funcionarioEncontrado;
                System.out.print("Data Fim Contrato (" + temporario.getDataFimContrato() + "): ");
                String novaData = scanner.nextLine();
                if (!novaData.isEmpty()) {
                    temporario.setDataFimContrato(novaData);
                }
            }
            
            System.out.println("\nFuncionário modificado com sucesso!\n");
        } else {
            System.out.println("\nFuncionário não encontrado!\n");
        }
    }
    
    /**
     * Exibe o menu da folha de pagamento com opções para o usuário escolher. passando a lista de funcionários para a classe FolhaPagamento
     */
    public static void exibirFolhaPagamento() {
        FolhaPagamento folha = new FolhaPagamento(funcionarios);
        
        int opcao = 0;
        
        // Loop do menu da folha de pagamento
        while (opcao != 4) {
            System.out.println("\n---------- FOLHA DE PAGAMENTO ----------");
            System.out.println("1 - Pagamento por funcionário");
            System.out.println("2 - Total por departamento");
            System.out.println("3 - Total geral");
            System.out.println("4 - Voltar ao menu principal");
            System.out.println("----------------------------------------");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();
            
            // Executa a ação conforme a opção escolhida
            switch (opcao) {
                case 1:
                    exibirPagamentoPorFuncionario(folha);
                    break;
                case 2:
                    exibirTotalPorDepartamento(folha);
                    break;
                case 3:
                    break;
                case 4:
                    System.out.println("\nVoltando ao menu principal...\n");
                    break;
                default:
                    System.out.println("\nOpção inválida! Tente novamente.\n");
            }
        }
    }
    
    /**
     * Exibe o pagamento de cada funcionário individualmente.
     */
    public static void exibirPagamentoPorFuncionario(FolhaPagamento folha) {
        System.out.println("\n---------- PAGAMENTO POR FUNCIONÁRIO ----------");
        
        // Verifica se há funcionários cadastrados
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.\n");
            return;
        }
        
        // Exibe o salário de cada funcionário
        for (Funcionario funcionario : funcionarios) {
            double salario = folha.calcularSalarioFuncionario(funcionario);
            System.out.println("Nome: " + funcionario.getNome());
            System.out.println("Cargo: " + funcionario.getCargo());
            System.out.println("Departamento: " + funcionario.getDepartamento().getNome());
            System.out.println("Salário: R$ " + String.format("%.2f", salario));
            System.out.println("----------------------------------------");
        }
    }
    
    /**
     * Exibe o total de pagamento de um departamento escolhido pelo usuário.
     */
    public static void exibirTotalPorDepartamento(FolhaPagamento folha) {
        System.out.println("\n---------- TOTAL POR DEPARTAMENTO ----------");
        
        // Cria uma lista de departamentos únicos
        ArrayList<Departamento> departamentosUnicos = new ArrayList<>();
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getDepartamento() != null) {
                boolean jaExiste = false;
                // Verifica se o departamento já está na lista
                for (Departamento dept : departamentosUnicos) {
                    if (dept.getCodigo().equals(funcionario.getDepartamento().getCodigo())) {
                        jaExiste = true;
                        break;
                    }
                }
                // Se não existe, adiciona à lista
                if (!jaExiste) {
                    departamentosUnicos.add(funcionario.getDepartamento());
                }
            }
        }
        
        // Verifica se há departamentos
        if (departamentosUnicos.isEmpty()) {
            System.out.println("Nenhum departamento cadastrado.\n");
            return;
        }
        
        // Lista os departamentos disponíveis
        System.out.println("\nDepartamentos disponíveis:");
        for (int i = 0; i < departamentosUnicos.size(); i++) {
            System.out.println((i + 1) + " - " + departamentosUnicos.get(i).getNome());
        }
        System.out.print("Escolha o departamento (número): ");
        int indice = scanner.nextInt() - 1;
        scanner.nextLine();
        
        // Verifica se o índice é válido
        if (indice >= 0 && indice < departamentosUnicos.size()) {
            Departamento deptEscolhido = departamentosUnicos.get(indice);
            double total = folha.calcularTotalDepartamento(deptEscolhido);
            
            System.out.println("\n---------- TOTAL DO DEPARTAMENTO ----------");
            System.out.println("Departamento: " + deptEscolhido.getNome());
            System.out.println("Total a pagar: R$ " + String.format("%.2f", total));
            System.out.println("-------------------------------------------\n");
        } else {
            System.out.println("\nDepartamento inválido!\n");
        }
    }
    
    /**
     * Exibe o total geral de pagamento de todos os funcionários.
     */
    public static void exibirTotalGeral(FolhaPagamento folha) {
        System.out.println("\n---------- TOTAL GERAL ----------");
        double totalGeral = folha.calcularTotalGeral();
        System.out.println("Total a pagar para todos os funcionários: R$ " + String.format("%.2f", totalGeral));
        System.out.println("----------------------------------\n");
    }
    
    /**
     * Cadastra automaticamente pelo menos 7 funcionários para teste do sistema.
     * Este método é chamado automaticamente quando o programa inicia.
     */
    public static void cadastrarFuncionariosAutomaticos() {
        // Cria os departamentos
        Departamento deptTI = new Departamento("Tecnologia da Informação", "TI");
        Departamento deptRH = new Departamento("Recursos Humanos", "RH");
        Departamento deptVendas = new Departamento("Vendas", "VEN");
        Departamento deptFinanceiro = new Departamento("Financeiro", "FIN");
        
        departamentos.add(deptTI);
        departamentos.add(deptRH);
        departamentos.add(deptVendas);
        departamentos.add(deptFinanceiro);
        
        // Cadastra funcionários efetivos
        FuncionarioEfetivo func1 = new FuncionarioEfetivo("João Silva", "123.456.789-00", 
                                                         "Desenvolvedor", 5000.00, "15/01/2020", 
                                                         deptTI, 5, 2000.00);
        funcionarios.add(func1);
        
        FuncionarioEfetivo func2 = new FuncionarioEfetivo("Maria Santos", "234.567.890-11", 
                                                          "Gerente de RH", 8000.00, "10/03/2018", 
                                                          deptRH, 8, 3000.00);
        funcionarios.add(func2);
        
        FuncionarioEfetivo func3 = new FuncionarioEfetivo("Pedro Oliveira", "345.678.901-22", 
                                                          "Analista Financeiro", 6000.00, "20/05/2019", 
                                                          deptFinanceiro, 4, 1500.00);
        funcionarios.add(func3);
        
        FuncionarioEfetivo func4 = new FuncionarioEfetivo("Ana Costa", "456.789.012-33", 
                                                          "Vendedora", 4500.00, "05/07/2021", 
                                                          deptVendas, 3, 1000.00);
        funcionarios.add(func4);
        
        FuncionarioEfetivo func5 = new FuncionarioEfetivo("Carlos Souza", "567.890.123-44", 
                                                          "Desenvolvedor Sênior", 9000.00, "12/02/2017", 
                                                          deptTI, 10, 4000.00);
        funcionarios.add(func5);
        
        // Cadastra funcionários temporários
        FuncionarioTemporario func6 = new FuncionarioTemporario("Juliana Lima", "678.901.234-55", 
                                                                 "Assistente de RH", 3000.00, "01/09/2023", 
                                                                 deptRH, "31/12/2024", 50.00);
        funcionarios.add(func6);
        
        FuncionarioTemporario func7 = new FuncionarioTemporario("Roberto Alves", "789.012.345-66", 
                                                                "Vendedor", 3500.00, "15/10/2023", 
                                                                deptVendas, "30/06/2024", 45.00);
        funcionarios.add(func7);
        
        FuncionarioTemporario func8 = new FuncionarioTemporario("Fernanda Rocha", "890.123.456-77", 
                                                                "Estagiária TI", 2000.00, "01/08/2023", 
                                                                deptTI, "31/07/2024", 30.00);
        funcionarios.add(func8);
    }
}

