package classes;

public class Veiculo {
    private int idVeiculo;
    private String placa;
    private String tipoVeiculo;
    private int capacidade;
	public int getIdVeiculo() {
		return idVeiculo;
	}
	public void setIdVeiculo(int idVeiculo) {
		this.idVeiculo = idVeiculo;
	}
	public String getPlaca() {
		return placa;
	}
	public void setPlaca(String placa) {
		this.placa = placa;
	}
	public String getTipoVeiculo() {
		return tipoVeiculo;
	}
	public void setTipoVeiculo(String tipoVeiculo) {
		this.tipoVeiculo = tipoVeiculo;
	}
	public int getCapacidade() {
		return capacidade;
	}
	public void setCapacidade(int capacidade) {
		this.capacidade = capacidade;
	}
	public Veiculo(int idVeiculo, String placa, String tipoVeiculo, int capacidade) {
		super();
		this.idVeiculo = idVeiculo;
		this.placa = placa;
		this.tipoVeiculo = tipoVeiculo;
		this.capacidade = capacidade;
	}
	public Veiculo() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
