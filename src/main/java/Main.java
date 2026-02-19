import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Digite o seu peso em kg: ");
        double peso = sc.nextDouble();

        System.out.print("Digite a sua altura: ");
        double altura = sc.nextDouble();

        double imc = peso / (altura * altura);

        if(imc < 18.50) {
            System.out.println("Abaixo do peso. IMC: " + imc);
        } else if (imc >= 18.50 && imc < 24.90) {
            System.out.println("Peso normal. IMC: " + imc);
        } else if (imc >= 24.90 && imc < 30) {
            System.out.println("Sobre peso. IMC: " + imc);
        } else {
            System.out.println("Obesidade. IMC: " + imc);
        }

    }
}
