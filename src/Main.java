import java.io.Serial;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static Scanner sc1 = new Scanner(System.in);

    public static void main (String[] args) {

        while (true) {
            System.out.println("==================== Menu Calculadora ====================");
            System.out.println("[1] Somar");
            System.out.println("[2] Subtrair");
            System.out.println("[3] Multiplicar");
            System.out.println("[4] Dividir");
            System.out.println("[5] Potenciação");
            System.out.println("[6] Radicialização");
            System.out.println("[0] Sair");
            System.out.println("=========================================================");
            System.out.print("Escolha uma opção: ");
            Integer vResp = sc1.nextInt();
            System.out.print("\n");
            Main obj = new Main();
            AdvancedMath obj2 = new AdvancedMath();
            switch (vResp) {
                case 0:
                    System.out.print("\nAté breve!\n");
                    return;
                case 1:
                    System.out.println("Resultado: " + somar() + "\n");
                    break;
                case 2:
                    System.out.println("Resultado: " + subtrair() + "\n");
                    break;
                case 3:
                    float x[] = {0.f, 0.f};
                    for (Integer i = 0; i < 2; i++) {
                        System.out.println("Digite o " + (i+1) + "° número: ");
                        x[i] = sc1.nextFloat();
                    }
                    System.out.println("Resultado: " + obj.multiplicar(x[0], x[1]) + "\n");
                    break;
                case 4:
                    System.out.println("Resultado: " + obj.dividir() + "\n");
                    break;
                case 5:
                    System.out.println("Resultado: " + obj2.ponteciacao() + "\n");
                    break;
                case 6:
                    System.out.println("Resultado: " + obj2.radiaciacao() + "\n");
                    break;
                default:
                    System.out.println("Opção inválida!\n");
                    break;

            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

    }

    public static float somar () {

        float soma = 0.f;
        for (Integer i = 0; i < 2; i++) {
            System.out.println("Digite o " + (i+1) + "° número: ");
            float x = sc1.nextFloat();
            soma += x;
        }
        return soma;

    }

    public static float subtrair () {

        float subtracao = 0.f;
        Integer i = 0;
        while (i < 2) {
            System.out.println("Digite o " + (i+1) + "° número: ");
            if (i == 1) {
                subtracao -= sc1.nextFloat();
            } else {
                subtracao += sc1.nextFloat();
            }
            i++;
        }
        return subtracao;

    }

    private float multiplicar (float x, float y) {

        float multiplicacao = x * y;
        return multiplicacao;

    }

    private float dividir () {

        System.out.println("Digite o 1° número: ");
        float divisao = sc1.nextFloat();
        System.out.println("Digite o 2° número: ");
        divisao /= sc1.nextFloat();
        return divisao;

    }

}

class AdvancedMath {

    public double ponteciacao() {

        Scanner sc2 = new Scanner(System.in);
        System.out.println("Digite o 1° número: ");
        double x = sc2.nextDouble();
        System.out.println("Digite o 2° número: ");
        double y = sc2.nextDouble();
        return Math.pow(x, y);

    }

    public double radiaciacao () {

        Scanner sc2 = new Scanner(System.in);
        System.out.println("Digite o 1° número: ");
        double x = sc2.nextDouble();
        return Math.sqrt(x);

    }

}