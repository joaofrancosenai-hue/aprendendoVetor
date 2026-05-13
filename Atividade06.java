import java.util.ArrayList;
import java.util.Scanner;
public class Atividade06 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numeros = new ArrayList<>();
        boolean todosPositivos = true;

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite um número: ");
            int numero = sc.nextInt();

            numeros.add(numero);

            if (numero < 0) {
                todosPositivos = false;
            }
        }

        if (todosPositivos) {
            System.out.println("Todos os números são positivos.");
        } else {
            System.out.println("Nem todos os números são positivos.");
        }

        sc.close();
    }
}