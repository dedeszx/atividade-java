import java.util.Scanner;
public class bilheteria {
     public static void main(String[] args) throws Exception {
        int idade;
        double valor;
        double base = 40;
        Scanner entrada = new Scanner(System.in);
        System.out.println("PRograma para calcular vendas da bilheteria");
        System.out.println("Digite a sua idade: ");
        idade = entrada.nextInt();
        if (idade < 12) {
            valor = base * 0.25 ;
            System.out.println("O valor do seu ingresso é "+valor);
        }
        else if (idade >= 60) {
            valor = base* 0.50;
            System.out.println("O valor do seu ingresso é "+valor);
            
        }
        else {
            valor = base ;
        System.out.println("O valor do seu ingresso é "+valor);
        }
        entrada.close();
        
     }
}
