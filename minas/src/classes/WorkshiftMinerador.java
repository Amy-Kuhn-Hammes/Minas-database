package classes;

public class WorkshiftMinerador {
    private int idWorkshiftMinerador;
    private int idWorkshift;
    private int idMinerador;
	public int getIdWorkshiftMinerador() {
		return idWorkshiftMinerador;
	}
	public void setIdWorkshiftMinerador(int idWorkshiftMinerador) {
		this.idWorkshiftMinerador = idWorkshiftMinerador;
	}
	public int getIdWorkshift() {
		return idWorkshift;
	}
	public void setIdWorkshift(int idWorkshift) {
		this.idWorkshift = idWorkshift;
	}
	public int getIdMinerador() {
		return idMinerador;
	}
	public void setIdMinerador(int idMinerador) {
		this.idMinerador = idMinerador;
	}
	public WorkshiftMinerador(int idWorkshiftMinerador, int idWorkshift, int idMinerador) {
		super();
		this.idWorkshiftMinerador = idWorkshiftMinerador;
		this.idWorkshift = idWorkshift;
		this.idMinerador = idMinerador;
	}
	public WorkshiftMinerador() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
