package polimorfismo;

public class ContaPoupanca extends conta {
	
@Override
public void sacar(double valor) {
	double render = valor * 0.01;
	saldo = saldo + valor + render;
	System.out.println("Deposito realizado");
	System.out.println("Novo saldo:"+ saldo);
}
}
