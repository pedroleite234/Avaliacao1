import java.util.Scanner;

public class Avaliacao2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Entrada da temperatura em celsius

        System.out.print("Digite a temperatura em calsius:");

        double celsius = sc.nextDouble();

        //conversoes

        double fahrenheit = (celsius*9/5)+32;

        double kelvin = celsius+273.15;

        //saida formatada

        System.out.println("\n--Conversao de temperaturas ---");

       System.out.printf("temperatura em celsius: %.2f°C%n",celsius);

        System.out.printf("temperatura em Fahrenheit:%.2f°F%n",fahrenheit);

        System.out.printf("temperratura em kelvin:%.2fk%n",kelvin);

        sc.close();

    }
}
