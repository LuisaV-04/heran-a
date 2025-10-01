package heranca;

public class PrincipalFuncionario {

	public static void main(String[] args) {
		
		// Criando uma Pessoa
		Funcionario funcionario = new Funcionario("", "", "", "", "");
		System.out.println("Pessoa: ");
		System.out.println("Nome: " + funcionario.getNome());
		System.out.println("CPF: " + funcionario.getCpf());
		System.out.println("Salario: " + funcionario.getSalario());
		System.out.println("Cargo: " + funcionario.getCargo());
		System.out.println("Departameto: " + funcionario.getDepartamento());
		
		// Criando o atendente
		Atendente atendente = new Atendente("", "", "", "", "", "");
		System.out.println("Atendente: ");
		System.out.println("Nome: " + atendente.getNome());
		System.out.println("CPF: " + atendente.getCpf());
		System.out.println("Salario: " + atendente.getSalario());
		System.out.println("Cargo: " + atendente.getCargo());
		System.out.println("Departameto: " + atendente.getDepartamento());
		System.out.println("Ajuda de Custo: " + atendente.getDepartamento());
		
		// Criando o gerente
		Gerente gerente = new Gerente("", "", "", "", "", "", 2);
		System.out.println("Nome: " + gerente.getNome());
		System.out.println("CPF: " + gerente.getCpf());
		System.out.println("Salario: " + gerente.getSalario());
		System.out.println("Cargo: " + gerente.getCargo());
		System.out.println("Departameto: " + gerente.getDepartamento());
		System.out.println("Benefícios: " + gerente.getDepartamento());
		System.out.println("Premiação: " + gerente.getDepartamento());
		
		}
	}