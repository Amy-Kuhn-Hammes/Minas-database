package classes;

public class Funcionario {
    private int idFuncionario;
    private String nome;
    private String cpf;
    private String pis;
    private double salario;
    
	public int getIdFuncionario() {
		return idFuncionario;
	}
	public void setIdFuncionario(int idFuncionario) {
		this.idFuncionario = idFuncionario;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCpf() {
		return cpf;
	}
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	public String getPis() {
		return pis;
	}
	public void setPis(String pis) {
		this.pis = pis;
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		this.salario = salario;
	}
	public Funcionario(String nome, String cpf, String pis, double salario) {
		super();
		this.nome = nome;
		this.cpf = cpf;
		this.pis = pis;
		this.salario = salario;
	}
	public Funcionario() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
