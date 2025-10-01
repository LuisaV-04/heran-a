package heranca;

public class Atendente extends Funcionario {

	private String ajudadeCusto;

	public Atendente(String nome, String cpf, String salario, String cargo, String departamento, String ajudadeCusto) {
		super(nome, cpf, salario, cargo, departamento); // herdando os atributos da superclasse
		this.ajudadeCusto = ajudadeCusto;
	}

	public String getAjudadeCusto() {
		return ajudadeCusto;

	}

	public void setAjudadeCusto(String ajudadeCusto) {
		this.ajudadeCusto = ajudadeCusto;
	}
}
