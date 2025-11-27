/**
 * Classe que representa um funcionário temporário.
 * Esta classe herda de Funcionario e adiciona atributos específicos de funcionários temporários.
 */
public class FuncionarioTemporario extends Funcionario {
    // Atributos específicos de funcionário temporário
    private String dataFimContrato;   // Data de término do contrato
    private double valorHoraExtra;    // Valor pago por hora extra
    
    /**
     * Construtor da classe FuncionarioTemporario.
     * Inicializa os atributos do funcionário temporário e chama o construtor da classe pai.
     * 
     * @param nome Nome do funcionário
     * @param cpf CPF do funcionário
     * @param cargo Cargo do funcionário
     * @param salarioBase Salário base do funcionário
     * @param dataAdmissao Data de admissão do funcionário
     * @param departamento Departamento do funcionário
     * @param dataFimContrato Data de término do contrato
     * @param valorHoraExtra Valor pago por hora extra
     */
    public FuncionarioTemporario(String nome, String cpf, String cargo, double salarioBase, 
                                 String dataAdmissao, Departamento departamento, 
                                 String dataFimContrato, double valorHoraExtra) {
        // Chama o construtor da classe pai (Funcionario)
        super(nome, cpf, cargo, salarioBase, dataAdmissao, departamento);
        this.dataFimContrato = dataFimContrato;
        this.valorHoraExtra = valorHoraExtra;
    }
    
    // Métodos getters
    
    /**
     * Retorna a data de fim do contrato do funcionário temporário.
     * @return Data de fim do contrato
     */
    public String getDataFimContrato() {
        return dataFimContrato;
    }
    
    /**
     * Retorna o valor da hora extra do funcionário temporário.
     * @return Valor da hora extra
     */
    public double getValorHoraExtra() {
        return valorHoraExtra;
    }
    
    // Métodos setters
    
    /**
     * Define a data de fim do contrato do funcionário temporário.
     * @param dataFimContrato Nova data de fim do contrato
     */
    public void setDataFimContrato(String dataFimContrato) {
        this.dataFimContrato = dataFimContrato;
    }
    
    /**
     * Define o valor da hora extra do funcionário temporário.
     * @param valorHoraExtra Novo valor da hora extra
     */
    public void setValorHoraExtra(double valorHoraExtra) {
        this.valorHoraExtra = valorHoraExtra;
    }
    
    /**
     * Método que calcula o salário final do funcionário temporário.
     * Funcionários temporários recebem o salário base sem adicionais.
     * 
     * @return Salário final calculado
     */
    @Override
    public double calcularSalario() {
        // Funcionários temporários recebem apenas o salário base
        return getSalarioBase();
    }
    
    /**
     * Método que retorna uma representação em texto do funcionário temporário.
     * @return String com informações completas do funcionário temporário
     */
    @Override
    public String toString() {
        return super.toString() + 
               ", Tipo: Temporário" + 
               ", Data Fim Contrato: " + dataFimContrato + 
               ", Valor Hora Extra: R$ " + String.format("%.2f", valorHoraExtra);
    }
}

