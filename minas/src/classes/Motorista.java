package classes;

public class Motorista {
    private int idMotorista;
    private String carteiraMotorista;
    private String tipoCarteira;
    private int idFuncionario;
	public int getIdMotorista() {
		return idMotorista;
	}
	public void setIdMotorista(int idMotorista) {
		this.idMotorista = idMotorista;
	}
	public String getCarteiraMotorista() {
		return carteiraMotorista;
	}
	public void setCarteiraMotorista(String carteiraMotorista) {
		this.carteiraMotorista = carteiraMotorista;
	}
	public String getTipoCarteira() {
		return tipoCarteira;
	}
	public void setTipoCarteira(String tipoCarteira) {
		this.tipoCarteira = tipoCarteira;
	}
	public int getIdFuncionario() {
		return idFuncionario;
	}
	public void setIdFuncionario(int idFuncionario) {
		this.idFuncionario = idFuncionario;
	}
	public Motorista(int idMotorista, String carteiraMotorista, String tipoCarteira, int idFuncionario) {
		super();
		this.idMotorista = idMotorista;
		this.carteiraMotorista = carteiraMotorista;
		this.tipoCarteira = tipoCarteira;
		this.idFuncionario = idFuncionario;
	}
	public Motorista() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
