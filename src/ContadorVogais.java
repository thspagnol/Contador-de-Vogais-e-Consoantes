import java.util.Scanner;

public class ContadorVogais {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Sistema de Análise de Strings Ativo.");
        System.out.print("Entrada: ");
        String texto = scanner.nextLine().toLowerCase();

        int v = 0;
        int c = 0;

        for (int i = 0; i < texto.length(); i++) {
            char ch = texto.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                if ("aeiou".indexOf(ch) != -1) {
                    v++;
                } else {
                    c++;
                }
            }
        }

        System.out.println("--- Relatório de Dados ---");
        System.out.printf("Vogais: %d%n", v);
        System.out.printf("Consoantes: %d%n", c);

        scanner.close();
    }
}