package classes;

public class Gerente {
    private int idGerente;
    private String setor;
    private int nivelAcesso;
    private int idFuncionario; 
    
    public int getIdGerente() {
		return idGerente;
	}
	public void setIdGerente(int idGerente) {
		this.idGerente = idGerente;
	}
	public String getSetor() {
		return setor;
	}
	public void setSetor(String setor) {
		this.setor = setor;
	}
	public int getNivelAcesso() {
		return nivelAcesso;
	}
	public void setNivelAcesso(int nivelAcesso) {
		this.nivelAcesso = nivelAcesso;
	}
	public int getIdFuncionario() {
		return idFuncionario;
	}
	public void setIdFuncionario(int idFuncionario) {
		this.idFuncionario = idFuncionario;
	}
	public Gerente(int idGerente, String setor, int nivelAcesso, int idFuncionario) {
		super();
		this.idGerente = idGerente;
		this.setor = setor;
		this.nivelAcesso = nivelAcesso;
		this.idFuncionario = idFuncionario;
	}
	public Gerente() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
