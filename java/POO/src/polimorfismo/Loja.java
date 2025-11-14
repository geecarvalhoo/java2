package polimorfismo;

import java.util.Scanner;

public class Loja {

	public static void main(String[] args) {
		
		funcionario f1 = new gerente();
		funcionario f2 = new estagiario();
		Scanner sc = new Scanner(System.in);
		
		double salario;
		string nome;
		
		System.out.println("Qual o nome do Gerente?");
		nome = sc.next();
		System.out.println("Qual o salário base da empresa?");
		salario = sc.nextDouble();
		
		f1.setNome(nome);
		f1.setSalario(salario);
		
		System.out.println("Qual o nome do estagiário?");
		nome = sc.next();
		
		f2.setNome(nome);
		f2.setSalario(salario);
		
		System.out.println("gerente");
		f1.exibirDados();
		System.out.println("------------------");
		System.out.println("estagiário");
		f2.exibirDados();
	}

}
