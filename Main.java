import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continuar = true;
        Calcular calc = new Calcular();
        int opcion = 0;

        while (continuar) {
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            if (opcion == 5)
                continuar = false;

            System.out.print("Numero 1: ");
            double a = sc.nextDouble();
            System.out.print("Numero 2: ");
            double b = sc.nextDouble();

            double resultado = 0;

            if (opcion == 1)
                resultado = calc.sumar(a, b);
            else if (opcion == 2)
                resultado = calc.restar(a, b);
            else if (opcion == 3)
                resultado = calc.multiplicar(a, b);
            else if (opcion == 4)
                resultado = calc.dividir(a, b);

            if (resultado != -1493.132) {
                System.out.println("Resultado: " + resultado);
            } else {
                System.out.println("Error en la operacion");
            }
        }

        sc.close();
    }
}