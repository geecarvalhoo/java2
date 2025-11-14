package polimorfismo;

public class estagiario extends funcionario {
@Override
public void exibirDados() {
	System.out.println("Nome: " + getNome());
	System.out.println("Salário: "+ (getSalario()+100));
}
}
