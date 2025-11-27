/**
 * Classe que representa um funcionário da empresa.
 * Esta é a classe pai que contém os atributos básicos de todos os funcionários.
 */
public class Funcionario {
    // Atributos do funcionário
    private String nome;           // Nome do funcionário
    private String cpf;            // CPF do funcionário
    private String cargo;          // Cargo que o funcionário ocupa
    private double salarioBase;    // Salário base do funcionário
    private String dataAdmissao;   // Data de admissão do funcionário
    private Departamento departamento; // Departamento onde o funcionário trabalha
    
    /**
     * Construtor da classe Funcionario.
     * Inicializa todos os atributos do funcionário.
     * 
     * @param nome Nome do funcionário
     * @param cpf CPF do funcionário
     * @param cargo Cargo do funcionário
     * @param salarioBase Salário base do funcionário
     * @param dataAdmissao Data de admissão do funcionário
     * @param departamento Departamento do funcionário
     */
    public Funcionario(String nome, String cpf, String cargo, double salarioBase, String dataAdmissao, Departamento departamento) {
        this.nome = nome;
        this.cpf = cpf;
        this.cargo = cargo;
        this.salarioBase = salarioBase;
        this.dataAdmissao = dataAdmissao;
        this.departamento = departamento;
    }
    
    // Métodos getters (para acessar os atributos)
    
    /**
     * Retorna o nome do funcionário.
     * @return Nome do funcionário
     */
    public String getNome() {
        return nome;
    }
    
    /**
     * Retorna o CPF do funcionário.
     * @return CPF do funcionário
     */
    public String getCpf() {
        return cpf;
    }
    
    /**
     * Retorna o cargo do funcionário.
     * @return Cargo do funcionário
     */
    public String getCargo() {
        return cargo;
    }
    
    /**
     * Retorna o salário base do funcionário.
     * @return Salário base do funcionário
     */
    public double getSalarioBase() {
        return salarioBase;
    }
    
    /**
     * Retorna a data de admissão do funcionário.
     * @return Data de admissão do funcionário
     */
    public String getDataAdmissao() {
        return dataAdmissao;
    }
    
    /**
     * Retorna o departamento do funcionário.
     * @return Departamento do funcionário
     */
    public Departamento getDepartamento() {
        return departamento;
    }
    
    // Métodos setters (para modificar os atributos)
    
    /**
     * Define o nome do funcionário.
     * @param nome Novo nome do funcionário
     */
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    /**
     * Define o CPF do funcionário.
     * @param cpf Novo CPF do funcionário
     */
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
    /**
     * Define o cargo do funcionário.
     * @param cargo Novo cargo do funcionário
     */
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    
    /**
     * Define o salário base do funcionário.
     * @param salarioBase Novo salário base do funcionário
     */
    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }
    
    /**
     * Define a data de admissão do funcionário.
     * @param dataAdmissao Nova data de admissão do funcionário
     */
    public void setDataAdmissao(String dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }
    
    /**
     * Define o departamento do funcionário.
     * @param departamento Novo departamento do funcionário
     */
    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }
    
    /**
     * Método que calcula o salário final do funcionário.
     * Na classe pai, retorna apenas o salário base.
     * As classes filhas podem sobrescrever este método.
     * 
     * @return Salário final do funcionário
     */
    public double calcularSalario() {
        return salarioBase;
    }
    
    /**
     * Método que retorna uma representação em texto do funcionário.
     * @return String com informações do funcionário
     */
    public String toString() {
        return "Nome: " + nome + 
               ", CPF: " + cpf + 
               ", Cargo: " + cargo + 
               ", Salário Base: R$ " + String.format("%.2f", salarioBase) + 
               ", Data Admissão: " + dataAdmissao + 
               ", Departamento: " + (departamento != null ? departamento.getNome() : "Sem departamento");
    }
}

