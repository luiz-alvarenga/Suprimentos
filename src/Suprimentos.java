import java.util.Scanner;

public class Suprimentos {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        if (scan.hasNextInt()) {

            int n = scan.nextInt();
            long saldoAtual = 0;
            long menorSaldo = 0;

            for (int i = 0; i < n; i++) {
                int t = scan.nextInt();
                saldoAtual += t;

                if (saldoAtual < menorSaldo) {
                    menorSaldo = saldoAtual;
                }
            }

            long valorNecessario = 0;

            if (menorSaldo < 0) {
                valorNecessario = -menorSaldo;
            } else {
                valorNecessario = 0;
            }
            System.out.println(valorNecessario);
        }
        scan.close();
    }
}
