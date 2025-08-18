package classes;

public class Minerador {
    private int idMinerador;
    private String tipoEquipamentoFavorito;
    private int idFuncionario;
    
	public int getIdMinerador() {
		return idMinerador;
	}
	public void setIdMinerador(int idMinerador) {
		this.idMinerador = idMinerador;
	}
	public String getTipoEquipamentoFavorito() {
		return tipoEquipamentoFavorito;
	}
	public void setTipoEquipamentoFavorito(String tipoEquipamentoFavorito) {
		this.tipoEquipamentoFavorito = tipoEquipamentoFavorito;
	}
	public int getIdFuncionario() {
		return idFuncionario;
	}
	public void setIdFuncionario(int idFuncionario) {
		this.idFuncionario = idFuncionario;
	}
	public Minerador(int idMinerador, String tipoEquipamentoFavorito, int idFuncionario) {
		super();
		this.idMinerador = idMinerador;
		this.tipoEquipamentoFavorito = tipoEquipamentoFavorito;
		this.idFuncionario = idFuncionario;
	}
	public Minerador() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
