import java.util.Scanner;
public class Producao {
    public static void main(String[] args) {
        int nota;
        int peça = 0;
        int aprovadas = 0;
        int defeituosas = 0;
        double percentual;
        Scanner entrada = new Scanner(System.in);
        System.out.println("programa para linha de produção");
        while (peça <= 14) {
            System.out.println("Digite a nota da peça: ");
            nota = entrada.nextInt();
            if (nota >= 70) {
                System.out.println("Aprovada");
                aprovadas++;
            } else {
                System.out.println("Produto defeituoso ");
                defeituosas++;
            }
            peça++;
        }
        percentual = (aprovadas * 100.0) / 15;
        System.out.println("a quantidade de aprovadas foi: " + aprovadas);
        System.out.println("A quantidade de reprovados foi: " + defeituosas);
        System.out.printf("Percentual de aprovadas: "+percentual);
        entrada.close();
    }
}