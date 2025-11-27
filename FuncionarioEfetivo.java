/**
 * Classe que representa um funcionário efetivo (CLT).
 * Esta classe herda de Funcionario e adiciona atributos específicos de funcionários efetivos.
 */
public class FuncionarioEfetivo extends Funcionario {
    // Atributos específicos de funcionário efetivo
    private int anosExperiencia;      // Anos de experiência do funcionário
    private double bonusAnual;        // Bônus anual que o funcionário recebe
    
    /**
     * Construtor da classe FuncionarioEfetivo.
     * Inicializa os atributos do funcionário efetivo e chama o construtor da classe pai.
     * 
     * @param nome Nome do funcionário
     * @param cpf CPF do funcionário
     * @param cargo Cargo do funcionário
     * @param salarioBase Salário base do funcionário
     * @param dataAdmissao Data de admissão do funcionário
     * @param departamento Departamento do funcionário
     * @param anosExperiencia Anos de experiência do funcionário
     * @param bonusAnual Bônus anual do funcionário
     */
    public FuncionarioEfetivo(String nome, String cpf, String cargo, double salarioBase, 
                             String dataAdmissao, Departamento departamento, 
                             int anosExperiencia, double bonusAnual) {
        // Chama o construtor da classe pai (Funcionario)
        super(nome, cpf, cargo, salarioBase, dataAdmissao, departamento);
        this.anosExperiencia = anosExperiencia;
        this.bonusAnual = bonusAnual;
    }
    
    // Métodos getters
    
    /**
     * Retorna os anos de experiência do funcionário.
     * @return Anos de experiência
     */
    public int getAnosExperiencia() {
        return anosExperiencia;
    }
    
    /**
     * Retorna o bônus anual do funcionário.
     * @return Bônus anual
     */
    public double getBonusAnual() {
        return bonusAnual;
    }
    
    // Métodos setters
    
    /**
     * Define os anos de experiência do funcionário.
     * @param anosExperiencia Novos anos de experiência
     */
    public void setAnosExperiencia(int anosExperiencia) {
        this.anosExperiencia = anosExperiencia;
    }
    
    /**
     * Define o bônus anual do funcionário.
     * @param bonusAnual Novo bônus anual
     */
    public void setBonusAnual(double bonusAnual) {
        this.bonusAnual = bonusAnual;
    }
    
    /**
     * Método que calcula o salário final do funcionário efetivo.
     * Funcionários efetivos recebem o salário base mais um adicional baseado na experiência.
     * 
     * @return Salário final calculado
     */
    @Override
    public double calcularSalario() {
        // Calcula adicional baseado na experiência (5% por ano de experiência)
        double adicionalExperiencia = getSalarioBase() * (anosExperiencia * 0.05);
        // Retorna salário base + adicional de experiência
        return getSalarioBase() + adicionalExperiencia;
    }
    
    /**
     * Método que retorna uma representação em texto do funcionário efetivo.
     * @return String com informações completas do funcionário efetivo
     */
    @Override
    public String toString() {
        return super.toString() + 
               ", Tipo: Efetivo" + 
               ", Anos de Experiência: " + anosExperiencia + 
               ", Bônus Anual: R$ " + String.format("%.2f", bonusAnual);
    }
}

