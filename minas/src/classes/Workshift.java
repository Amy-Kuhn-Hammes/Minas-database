package classes;

import java.sql.Date;

public class Workshift {
    private int idWorkshift;
    private int idGerente;   
    private int idMotorista; 
    private int idMina;      
    private int idVeiculo;   
    private java.sql.Date data;
    private String missao;
	public int getIdWorkshift() {
		return idWorkshift;
	}
	public void setIdWorkshift(int idWorkshift) {
		this.idWorkshift = idWorkshift;
	}
	public int getIdGerente() {
		return idGerente;
	}
	public void setIdGerente(int idGerente) {
		this.idGerente = idGerente;
	}
	public int getIdMotorista() {
		return idMotorista;
	}
	public void setIdMotorista(int idMotorista) {
		this.idMotorista = idMotorista;
	}
	public int getIdMina() {
		return idMina;
	}
	public void setIdMina(int idMina) {
		this.idMina = idMina;
	}
	public int getIdVeiculo() {
		return idVeiculo;
	}
	public void setIdVeiculo(int idVeiculo) {
		this.idVeiculo = idVeiculo;
	}
	public java.sql.Date getData() {
		return data;
	}
	public void setData(java.sql.Date data) {
		this.data = data;
	}
	public String getMissao() {
		return missao;
	}
	public void setMissao(String missao) {
		this.missao = missao;
	}
	public Workshift(int idWorkshift, int idGerente, int idMotorista, int idMina, int idVeiculo, Date data,
			String missao) {
		super();
		this.idWorkshift = idWorkshift;
		this.idGerente = idGerente;
		this.idMotorista = idMotorista;
		this.idMina = idMina;
		this.idVeiculo = idVeiculo;
		this.data = data;
		this.missao = missao;
	}
	public Workshift() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
