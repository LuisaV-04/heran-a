package heranca;

public class Principal {

	public static void main(String[] args) {

	// Criando uma Pessoa
	Pessoa pessoa = new Pessoa("João da Silva", "(11) 9999-9999");
	System.out.println("Pessoa: ");
	System.out.println("Nome: " + pessoa.getNome());
	
	// Criando uma pessoa física
	PessoaFisica pessoaFisica = new PessoaFisica("João da Silva", "(11) 9999-9999", "", "");
	System.out.println("Pessoa Física: ");
	System.out.println("Nome: " + pessoaFisica.getNome());
	System.out.println("Telefone: " + pessoaFisica.getTelefone());
	System.out.println("CPF: " + pessoaFisica.getCpf());
	System.out.println("RG: " + pessoaFisica.getRg());
	
	// Criando uma pessoa juridica
	PessoaJuridica pessoaJuridica = new PessoaJuridica("Empresa XYZ", "(11) 9999-9999", "123456");
	System.out.println("Pessoa Jurídica: ");
	System.out.println("Nome: " + pessoaJuridica.getNome());
	System.out.println("Telefone: " + pessoaJuridica.getTelefone());
	System.out.println("CNPJ: " + pessoaJuridica.getCnpj());
	}
}