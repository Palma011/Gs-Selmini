import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double dilatacao1;
        double dilatacao2;
        double dilatacao3;
        double dilatacao4;
        double dilatacao5;
        double dilatacao6;
        double dilatacao7;
        double dilatacaototal = 0;

        System.out.println("Você orbitou outros planetas e quer saber quanto tempo perdeu ou ganhou ?");
        System.out.println("Se sim, digite 1, Se não, digite 0");
        int digito = sc.nextInt();
        System.out.println("Quanto tempo você ficou na orbita de mercurio em anos? ");
        double mercurio = sc.nextDouble();
        System.out.println("Quanto tempo você ficou na orbita de venus em anos?");
        double venus = sc.nextDouble();
        System.out.println("Quanto tempo você ficou na orbita de Marte em anos?");
        double marte = sc.nextDouble();
        System.out.println("Quanto tempo você ficou na orbita de Jupiter em anos?");
        double jupiter = sc.nextDouble();
        System.out.println("Quanto tempo você ficou na orbita de Saturno em anos?");
        double saturno = sc.nextDouble();
        System.out.println("Quanto tempo você ficou na orbita de Urano em anos?");
        double urano = sc.nextDouble();
        System.out.println("Quanto tempo você ficou na orbita de Netuno em anos?");
        double netuno = sc.nextDouble();

        while (digito != 0) {
            dilatacao1 = mercurio * 0.00042;
            dilatacao2 = venus * 0.00011;
            dilatacao3 = marte * (-0.00005);
            dilatacao4 = jupiter * -0.00018;
            dilatacao5 = saturno * -0.00021;
            dilatacao6 = urano * -0.00023;
            dilatacao7 = netuno * -0.00024;
            dilatacaototal = dilatacao1 + dilatacao2 + dilatacao3 + dilatacao4 + dilatacao5 + dilatacao6 + dilatacao7;
            if (dilatacaototal >= 1) {
                System.out.println("Incrível! Você está um segundo mais novo, não parece muito mas já conta");
                System.out.println("Você ficou " + dilatacaototal + "segundos mais novo");
                digito = 0;
            } else if (dilatacaototal >= 0.0003) {
                System.out.println("Parabéns! Você está um piscar de olhos mais novo caso estivesse na terra este tempo todo no espaço");
                System.out.println("Você ficou " + dilatacaototal  + "segundos mais novo");
                digito = 0;
            } else if (dilatacaototal <0 && dilatacaototal>.0001){
                System.out.println("Você envelheceu mais do que as pessoas na terra, porém relaxe não foi mais que um batimento cardiaco");
                System.out.println("Você ficou " + dilatacaototal * (-1) + "segundos mais velho");
                digito = 0;
            }
            else {
                System.out.println("Você envelheceu, mas a dilatação é tão pouca que pode ser desconsiderada, não se preocupe");
                System.out.println("Você ficou " + dilatacaototal * (-1)+ "segundos mais velho");
                digito = 0;
            }
        }
    }
}

