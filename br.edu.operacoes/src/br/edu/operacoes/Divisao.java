package br.edu.operacoes;

public class Divisao extends OperacaoMatematica  {
	
	@Override
	public double calcular(double a,double b)
	{
		if (b == 0) {
			throw new IllegalArgumentException("Divisão por zero não é permitida.");
		}
		return a / b;
	}

}
