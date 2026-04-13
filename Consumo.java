import java.util.Scanner;
public class Consumo {
    public static double media(double con, int pe) {
        double med = con / pe;
        if (med > 110) {
            System.out.println("Consumo alto.");
        } else {
            System.out.println("Consumo bom.");
        }
        return med;
    }
    public static void main(String[] args) {
        double consumo;
        int pessoas;
        double medi;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Programa de consumo sustentavel");
        System.out.print("Digite o consumo de agua da casa: ");
        consumo = entrada.nextDouble();
        System.out.print("Quantidade de pessoas na casa: ");
        pessoas = entrada.nextInt();
        medi = media(consumo, pessoas);
        System.out.println("A média de consumo por pessoa é: " + medi);
        entrada.close();
    }
}
