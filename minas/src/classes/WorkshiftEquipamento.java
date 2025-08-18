package classes;

public class WorkshiftEquipamento {
    private int idWorkshiftEquipamento;
    private int idWorkshift;  
    private int idEquipamento;
	public int getIdWorkshiftEquipamento() {
		return idWorkshiftEquipamento;
	}
	public void setIdWorkshiftEquipamento(int idWorkshiftEquipamento) {
		this.idWorkshiftEquipamento = idWorkshiftEquipamento;
	}
	public int getIdWorkshift() {
		return idWorkshift;
	}
	public void setIdWorkshift(int idWorkshift) {
		this.idWorkshift = idWorkshift;
	}
	public int getIdEquipamento() {
		return idEquipamento;
	}
	public void setIdEquipamento(int idEquipamento) {
		this.idEquipamento = idEquipamento;
	}
	public WorkshiftEquipamento(int idWorkshiftEquipamento, int idWorkshift, int idEquipamento) {
		super();
		this.idWorkshiftEquipamento = idWorkshiftEquipamento;
		this.idWorkshift = idWorkshift;
		this.idEquipamento = idEquipamento;
	}
	public WorkshiftEquipamento() {
		super();
		// TODO Auto-generated constructor stub
	} 
    
    
}
