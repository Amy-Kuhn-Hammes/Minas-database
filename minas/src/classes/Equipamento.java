package classes;

public class Equipamento {
    private int idEquipamento;
    private String tipoEquipamento;
    private String status;
	public int getIdEquipamento() {
		return idEquipamento;
	}
	public void setIdEquipamento(int idEquipamento) {
		this.idEquipamento = idEquipamento;
	}
	public String getTipoEquipamento() {
		return tipoEquipamento;
	}
	public void setTipoEquipamento(String tipoEquipamento) {
		this.tipoEquipamento = tipoEquipamento;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Equipamento(int idEquipamento, String tipoEquipamento, String status) {
		super();
		this.idEquipamento = idEquipamento;
		this.tipoEquipamento = tipoEquipamento;
		this.status = status;
	}
	public Equipamento() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}
