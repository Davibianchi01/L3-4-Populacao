import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double populacaoA, populacaoB;
        double taxaA, taxaB;
        int anos;

        while (true) {
            while (true) {
                System.out.print("Digite a população do país A (maior que 0): ");
                populacaoA = scanner.nextDouble();
                if (populacaoA > 0) break;
                System.out.println("População inválida!");
            }

            while (true) {
                System.out.print("Digite a taxa de crescimento anual do país A (em %, maior que 0): ");
                taxaA = scanner.nextDouble();
                if (taxaA > 0) break;
                System.out.println("Taxa inválida!");
            }

            while (true) {
                System.out.print("Digite a população do país B (maior que 0): ");
                populacaoB = scanner.nextDouble();
                if (populacaoB > 0) break;
                System.out.println("População inválida!");
            }

            while (true) {
                System.out.print("Digite a taxa de crescimento anual do país B (em %, maior que 0): ");
                taxaB = scanner.nextDouble();
                if (taxaB > 0) break;
                System.out.println("Taxa inválida!");
            }

            anos = 0;
            double popA = populacaoA;
            double popB = populacaoB;

            while (popA < popB) {
                popA += popA * (taxaA / 100);
                popB += popB * (taxaB / 100);
                anos++;
            }

            System.out.println("Serão necessários " + anos + " anos para que a população do país A iguale ou ultrapasse a do país B.");

            System.out.print("Deseja repetir a operação? (s/n): ");
            char repetir = scanner.next().toLowerCase().charAt(0);
            scanner.nextLine();
            if (repetir != 's') break;
        }
    }
}
