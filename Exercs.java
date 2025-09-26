import java.util.*;
import java.lang.*;

public class Exercs{
	
	public static void main (String[] args) {
		exerc10();
	}
	
	static void exerc1(){
		/*
		Faça um programa que leia dois valores numéricos inteiros e apresente
		o resultado da diferença do maior valor pelo menor valor. Se os valores
		forem iguais, o programa deve mostrar zero.  
		*/
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite dois valores inteiros:");
		
		int a = scan.nextInt(),b=scan.nextInt();
		
		System.out.print("Resultado: ");
		
		if(a>b){
			System.out.print(a+"-"+b+"="+(a-b));
			return;
		}else{
			if(a==b){
				System.out.print(0);
				return;
			}
			System.out.print(b+"-"+a+"="+(b-a));
		}
	}
	
	static void exerc2(){
		/*
		Faça um programa que leia um valor numérico inteiro. O programa deve
		apresentar a mensagem “O valor está na faixa permitida”, caso o valor
		informado esteja entre 1 e 9. Se o valor estiver fora da faixa, o programa
		deve apresentar a mensagem “O valor está fora da faixa permitida”. 
		*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite um valor inteiro:");
		int valor = scan.nextInt();
		
		if(valor>1 && valor<9)
			System.out.println("O valor está na faixa permitida!");
		else
			System.out.println("O valor está fora da faixa permitida!");
	}

	static void exerc3(){
		/*
		Construa um programa que leia três valores numéricos (representados
		pelas variáveis A, B e C) e faça o cálculo do delta de uma equação de
		segundo grau, segundo a fórmula de Báskara. O programa deve mostrar
		quantas raízes reais a equação possui (delta < 0 – mostrar uma
		mensagem dizendo que a equação não possui raízes reais, delta > 0 –
		mostrar que possui duas raízes reais, delta = 0 – mostrar que possui
		uma única raiz real). 
		*/
		
		
		Scanner scan = new Scanner(System.in);
		int A,B,C;
		System.out.println("Digite 3 valores numericos:");
		
		System.out.print("A: ");
		A=scan.nextInt();
		System.out.print("B: ");
		B=scan.nextInt();
		System.out.print("C: ");
		C=scan.nextInt();
		
		int delta = (int)Math.pow(B,2) - (4*A*C);
		
		if(delta<0){
			System.out.println("Essa equação não possui raízes reais");
			return;
		}else{
			if(delta==0){
				System.out.println("A equação possui uma única raiz");
				return;
			}
			System.out.println("A equação possui duas raízes reais");
		}
	}
	
	static void exerc4(){
		/*
		Construa um programa que leia três valores para os lados de um
		triângulo (A, B e C). O programa deve verificar se os lados fornecidos
		formam realmente um triângulo. Em caso positivo, deve mostrar a
		mensagem “Os lados formam um triângulo” e caso contrário “Os valores
		informados não podem formar um triângulo”. Para que três valores de
		lados formem um triângulo, cada par de lados somados não pode ser
		menor ou igual ao terceiro lado.
		*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite os lados de um triângulo:");
		int A,B,C;
		
		System.out.print("A: ");
		A=scan.nextInt();
		System.out.print("B: ");
		B=scan.nextInt();
		System.out.print("C: ");
		C=scan.nextInt();
		
		
		if(A+B<=C || A+C<=B || B+C<=A)
			System.out.print("É um triângulo");
		else 
			System.out.print("Não é um triângulo");
	}
	
	static void exerc5(){
		/*
		Desenvolva um programa que leia quatro valores numéricos inteiros e
		mostre os valores que são divisíveis por 2 e 3.
		*/
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite quatro valores:");
		
		int [] valores = new int[4];
		
		for(int i=0; i<4; i++) 
			valores[i] = scan.nextInt();
		
		System.out.println("Valores que são divisíveis por 3 e 2:");
		
		boolean erro = false;
		for(int i=0; i<4; i++)
			if(valores[i]%2==0 && valores[i]%3==0){
				System.out.print(valores[i]+" ");
				erro = true; 
			}
		
		if(erro==false)
			System.out.print("Nenhum");
	}
	
	static void exerc6(){
		/*
		Faça um programa que leia quatro valores numéricos inteiros e mostre
		os valores que são divisíveis por 2 ou 3.
		*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite quatro valores:");
		
		int [] valores = new int[4];
		
		for(int i=0; i<4; i++) 
			valores[i] = scan.nextInt();
		
		System.out.println("Valores que são divisíveis por 3 ou 2:");
		
		boolean erro = false;
		for(int i=0; i<4; i++)
			if(valores[i]%2==0 || valores[i]%3==0){
				System.out.print(valores[i]+" ");
				erro = true; 
			}
		
		if(erro==false)
			System.out.print("Nenhum");
	}

	static void exerc7(){
	/*
	Desenvolva um programa que leia três valores numéricos inteiros,
	identifique e apresente o maior valor informado. 
	*/
	Scanner scan = new Scanner(System.in);
	
	int [] valores = new int[3];
	
	System.out.println("Digite 3 valores:");
	
	//lendo os valores
	for(int i=0;i<3;i++)
		valores[i]=scan.nextInt();
		
	//comparando os valores
	int maior=0;
	for(int i=1; i<3; i++)
		if(valores[i]>valores[maior])
			maior=i;
	
	//Mostrando o resultado:
	System.out.print("O maior valor é "+valores[maior]);
	}

	static void exerc8(){
	/*
	Faça um programa que leia três valores numéricos inteiros, identifique e
	apresente o menor valor informado.
	*/	
	
	Scanner scan = new Scanner(System.in);
	
	int [] valores = new int[3];
	
	System.out.println("Digite 3 valores:");
	
	//lendo os valores
	for(int i=0;i<3;i++)
		valores[i]=scan.nextInt();
		
	//comparando os valores
	int menor=0;
	for(int i=1; i<3; i++)
		if(valores[i]<valores[menor])
			menor=i;
	
	//Mostrando o resultado:
	System.out.print("O menor valor é "+valores[menor]);
	}

	static void exerc9(){
	/*
	Uma empresa decide dar um aumento de 30% aos funcionários cujo
	salário é inferior a 5000. Escreva um programa que possa ser utilizado
	para efetuar o cálculo do salário reajustado de um funcionário, a partir
	do valor do salário informado pelo usuário.
	*/	
	
	Scanner scan = new Scanner(System.in);
	
	System.out.println("Digite o valor do salário do funcionário:");
	
	int salario = scan.nextInt();
	
	if(salario<5000){
		salario += (salario*0.3);
		System.out.println("O funcionário terá o salário reajustado para "+salario+"Reais");
		return;
	}
	
	System.out.print("O funcionário permanecerá com o mesmo valor de salário!");
	
	}

	static void exerc10(){
	/*
	10.A nota final de um estudante é calculada a partir de três notas
	atribuídas, respectivamente, a um trabalho de laboratório, a uma
	avaliação semestral e a um exame final. A média das três notas
	mencionadas obedece aos pesos a seguir:

	Nota 						Peso
	Trabalho de laboratório 	2
	Avaliação semestral 		3
	Exame final 				5

	Faça um programa que receba as três notas, calcule e mostre a média
	ponderada e o conceito que segue a tabela:

	Média Ponderada 						Conceito
	8,0 (inclusive) a 10,0 (inclusive) 		A
	7,0 (inclusive) a 8,0 					B
	6,0 (inclusive) a 7,0 					C
	5,0 (inclusive) a 6,0 					D
	0,0 (inclusive) a 5,0 					E
	*/	
	
	Scanner scan = new Scanner(System.in);
	
	int notas [] = new int[3]; 
	
	System.out.println("Digite as 3 notas do aluno no Trabalho de laboratório, Avaliação trimestral, Exame Final, respectivamente:");
	
	for(int i=0; i<3; i++)
		notas[i] = scan.nextInt();
	
	float mediaP = ((notas[0]*2) + (notas[1]*3) + (notas[2]*5))/(2+3+5);
	
	char conceito=0;
	if(mediaP>=8 && mediaP<=10)
		conceito = 'A';
	if(mediaP>=7 && mediaP<=8) 
		conceito = 'B';
	if(mediaP>=6 && mediaP<=7)
		conceito = 'C'; 
	if(mediaP>=5 && mediaP<=6)
		conceito = 'D'; 
	if(mediaP<=5)
		conceito = 'E';
	
	System.out.printf("A média ponderada do estudante foi %.2f\n", mediaP);
	System.out.println("E o conceito do estudante foi "+conceito);
	}

}

