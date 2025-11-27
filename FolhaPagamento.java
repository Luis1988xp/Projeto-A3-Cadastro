import java.util.ArrayList;

/**
 * Classe que gerencia a folha de pagamento da empresa.
 * Calcula totais de pagamento por funcionário, por departamento e total geral.
 */
public class FolhaPagamento {
    // Lista de funcionários para calcular a folha de pagamento
    private ArrayList<Funcionario> funcionarios;
    
    /**
     * Construtor da classe FolhaPagamento.
     * Inicializa a lista de funcionários.
     * 
     * @param funcionarios Lista de funcionários da empresa
     */
    public FolhaPagamento(ArrayList<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }
    
    /**
     * Calcula o salário total de um funcionário específico.
     * 
     * @param funcionario Funcionário para calcular o salário
     * @return Salário total do funcionário
     */
    public double calcularSalarioFuncionario(Funcionario funcionario) {
        return funcionario.calcularSalario();
    }
    
    /**
     * Calcula o total de pagamento de um departamento específico.
     * Soma o salário de todos os funcionários de um departamento.
     * 
     * @param departamento Departamento para calcular o total
     * @return Total de pagamento do departamento
     */
    public double calcularTotalDepartamento(Departamento departamento) {
        double total = 0.0;
        // Percorre todos os funcionários
        for (Funcionario funcionario : funcionarios) {
            // Verifica se o funcionário pertence ao departamento
            if (funcionario.getDepartamento() != null && 
                funcionario.getDepartamento().getCodigo().equals(departamento.getCodigo())) {
                // Soma o salário do funcionário ao total
                total += funcionario.calcularSalario();
            }
        }
        return total;
    }
    
    /**
     * Calcula o total geral de pagamento de todos os funcionários.
     * 
     * @return Total geral de pagamento
     */
    public double calcularTotalGeral() {
        double total = 0.0;
        // Percorre todos os funcionários e soma os salários
        for (Funcionario funcionario : funcionarios) {
            total += funcionario.calcularSalario();
        }
        return total;
    }
    
    /**
     * Exibe a folha de pagamento completa com totais por funcionário, por departamento e total geral.
     */
    public void exibirFolhaPagamento() {
        System.out.println("\n========== FOLHA DE PAGAMENTO ==========");
        System.out.println("\n--- Pagamento por Funcionário ---");
        
        // Exibe o salário de cada funcionário
        for (Funcionario funcionario : funcionarios) {
            double salario = calcularSalarioFuncionario(funcionario);
            System.out.println(funcionario.getNome() + " - " + funcionario.getCargo() + 
                             ": R$ " + String.format("%.2f", salario));
        }
        
        System.out.println("\n--- Total por Departamento ---");
        
        // Cria uma lista de departamentos únicos
        ArrayList<Departamento> departamentos = new ArrayList<>();
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getDepartamento() != null) {
                boolean jaExiste = false;
                // Verifica se o departamento já está na lista
                for (Departamento dept : departamentos) {
                    if (dept.getCodigo().equals(funcionario.getDepartamento().getCodigo())) {
                        jaExiste = true;
                        break;
                    }
                }
                // Se não existe, adiciona à lista
                if (!jaExiste) {
                    departamentos.add(funcionario.getDepartamento());
                }
            }
        }
        
        // Exibe o total de cada departamento
        for (Departamento departamento : departamentos) {
            double totalDept = calcularTotalDepartamento(departamento);
            System.out.println(departamento.getNome() + ": R$ " + String.format("%.2f", totalDept));
        }
        
        System.out.println("\n--- Total Geral ---");
        double totalGeral = calcularTotalGeral();
        System.out.println("Total a pagar: R$ " + String.format("%.2f", totalGeral));
        System.out.println("========================================\n");
    }
}

