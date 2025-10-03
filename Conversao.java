import java.util.Scanner;

public class Conversao {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        //Entrada de temperatura em celcius
        System.out.print("Digite a temperatura em celcius:");
        double celsius = scanner.nextDouble();
        //Conversao em Fahrenheit
        double fahrenheit =(celsius *9/5)+32;
        double kelvin = celsius + 273.15;

        //Saida
        System.out.println("\n Resultado");
        System.out.printf("temperatura em celsius:%.2f%n°c%n",celsius);
        System.out.printf("temperatura em fahrenheit:%.2f%n°f%n",fahrenheit);
        System.out.printf("temperatura em kelvin:%.2f%n°k%n",kelvin);
        scanner.close();

    }
}
