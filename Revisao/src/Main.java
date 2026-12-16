import java.util.Scanner;

public class Main {
    private static Object system;

    public static int somar(int a, int b){
        return a + b;
    }
    static void main(String[] args) {
        for (int i = 0;i<10;i++){
            System.out.println(i);
        }
        int j = 0;
        while(j<10){
            System.out.println("j");
            j++;
        }

        int[] numeros = {10,20,30,40,50};
        for(int numero : numeros){
            System.out.println(numero);
        }

        int resultado = somar(1,2);
        System.out.println("resultado: " + resultado);

        Pessoa pessoa1 = new Pessoa();


        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        pessoa1.setNome(scanner.nextLine());
        System.out.println("Digite sua Idade:");
        pessoa1.idade = scanner.nextInt();
        pessoa1.apresentar();

        }
    }
