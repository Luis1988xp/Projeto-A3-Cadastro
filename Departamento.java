/**
 * Classe que representa um departamento da empresa.
 * Cada departamento tem um nome e um código identificador.
 */
public class Departamento {
    // Atributos do departamento
    private String nome;        // Nome do departamento
    private String codigo;      // Código identificador do departamento
    
    /**
     * Construtor da classe Departamento.
     * Inicializa os atributos do departamento.
     * 
     * @param nome Nome do departamento
     * @param codigo Código identificador do departamento
     */
    public Departamento(String nome, String codigo) {
        this.nome = nome;
        this.codigo = codigo;
    }
    
    // Métodos getters
    
    /**
     * Retorna o nome do departamento.
     * @return Nome do departamento
     */
    public String getNome() {
        return nome;
    }
    
    /**
     * Retorna o código do departamento.
     * @return Código do departamento
     */
    public String getCodigo() {
        return codigo;
    }
    
    // Métodos setters
    
    /**
     * Define o nome do departamento.
     * @param nome Novo nome do departamento
     */
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    /**
     * Define o código do departamento.
     * @param codigo Novo código do departamento
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    /**
     * Método que retorna uma representação em texto do departamento.
     * @return String com informações do departamento
     */
    public String toString() {
        return nome + " (Código: " + codigo + ")";
    }
}

