package classes;

public class Mina {
    private int idMina;
    private String localizacao;
    private boolean ativa;
	public int getIdMina() {
		return idMina;
	}
	public void setIdMina(int idMina) {
		this.idMina = idMina;
	}
	public String getLocalizacao() {
		return localizacao;
	}
	public void setLocalizacao(String localizacao) {
		this.localizacao = localizacao;
	}
	public boolean isAtiva() {
		return ativa;
	}
	public void setAtiva(boolean ativa) {
		this.ativa = ativa;
	}
	public Mina(int idMina, String localizacao, boolean ativa) {
		super();
		this.idMina = idMina;
		this.localizacao = localizacao;
		this.ativa = ativa;
	}
	public Mina() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}
