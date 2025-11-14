package polimorfismo;

public class Gerente extends funcionario {
	@Override
	public void exibirDados() {
		System.out.println("Nome: "+ getNome());
		System.out.println("Salário: "+ (getSalario() +2000));
	}
}