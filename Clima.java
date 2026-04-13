import java.util.Scanner;

public class Clima {
    public static void main(String[] args) {
        double temperatura;
        int sentinela;
        int leitura = 0;
        double media;
        double menortemperatura;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Programa para ler temperaturas");
        System.out.println("Digite a temperatura: ");
        temperatura = entrada.nextDouble();
        System.out.println("Digite a sentinela (999 para parar): ");
        sentinela = entrada.nextInt();
        while (sentinela != 999) {
            System.out.println("Digite a temperatura: ");
            temperatura = entrada.nextDouble();
            System.out.println("Digite a sentinela (999 para parar): ");
            sentinela = entrada.nextInt();

            leitura++;
        }
        leitura++;
        media = temperatura / leitura;
        System.out.println("A quantidade de leituras foi: " + leitura);
        System.out.println("A menor temperatura encontrada foi: ");
        System.out.println("A media das temperaturas foi: " + media);
        entrada.close();
    }

}
