import java.util.Scanner;
 /**/
public class ATV1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int qtd, i, aprovados, reprovados;
		String disciplina; 
		double soma, media;
		
		double[] notas = new double[4];
		soma = 0;
		aprovados = 0;
		reprovados = 0;
		
        System.out.print("Informe a quantidade de alunos: ");
        qtd = entrada.nextInt();
		 
		System.out.print("Digite a disciplina: ");
        disciplina = entrada.nextLine();
		entrada.nextLine();
		 
		for  (i = 0; i <= qtd; i = i + 1) {
			System.out.println("Digite a média do aluno " + (i + 1) + ": ");
		    notas[i] = entrada.nextDouble();
			soma = soma + notas[i];
			
			if (notas[i] >= 6) {
			    aprovados = aprovados + 1;
			} else {
			reprovados = reprovados + 1; }
			 
		}	
		media = soma / qtd;
		
        for  (i = 0; i <= qtd; i = i + 1) {			
		System.out.println("Média do aluno [" + (i + 1) + "]: " + notas[i]);
		
		}
		System.out.println("Disciplina: " + disciplina);
		System.out.println("Média geral: " + media);
		System.out.println("Número de aprovados: " + aprovados);
        System.out.println("Número de  reprovados: " + reprovados);
	 
    }
}
