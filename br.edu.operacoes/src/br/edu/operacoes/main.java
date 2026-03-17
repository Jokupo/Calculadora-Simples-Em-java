package br.edu.operacoes;
import java.util.Scanner;

public class main {
	public static void main(String[] args) {
		
		OperacaoMatematica soma = new Soma();
		OperacaoMatematica subtracao = new Subtracao();
		OperacaoMatematica multiplicacao = new Multiplicacao();
		OperacaoMatematica divisao = new Divisao();
		
		System.out.println("Digite dois números:");
		int num1, num2;
		Scanner scanner = new Scanner(System.in);
		num1 = scanner.nextInt();
		num2 = scanner.nextInt();
		


		System.out.println("Soma: " + soma.calcular(num1, num2));
		System.out.println("Subtração: " + subtracao.calcular(num1, num2));
		System.out.println("Multiplicação: " + multiplicacao.calcular(num1, num2));
		System.out.println("Divisão: " + divisao.calcular(num1, num2));
		
		
	}

}
