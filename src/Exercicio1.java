import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double radiacao1;
        double radiacao2;
        double radiacaototal = 0;

        System.out.println("Quanto tempo você ficou no espaço na orbita terrestre em dias ? ");
        double orbita = sc.nextDouble();
        System.out.println("Quanto tempo você ficou no espaço profundo em dias ?");
        double profundo = sc.nextDouble();
        System.out.println("Qual o limite de radiacao estabelecido pela sua corporacao em milisieverts ?");
        int limite = sc.nextInt();

        while (limite != 0) {
            radiacao1 = orbita * 0.5;
            radiacao2 = profundo * 1.5;
            radiacaototal = radiacao1 + radiacao2;
            if (radiacaototal >= limite) {
                System.out.println("Você atingiu níveis criticos de radiação, procure um médico imediatamente !");
                limite = 0;
            } else if (radiacaototal >= limite * 0.75) {
                System.out.println("Você recebeu uma quantidade considerável de radiação, caso não esteja se sentindo bem, vá a um médico especialista.");
                limite = 0;
            } else {
                System.out.println("Você recebeu uma quantiade de radiação segura, nada a se preocupar");
                limite = 0;
            }
        }
    }
}