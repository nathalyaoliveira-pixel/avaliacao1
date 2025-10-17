import java.util.Scanner;

public class Atividade_01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Entrada
        System.out.println("Coloque a primeira nota:");
        Double nota1 = input.nextDouble();

        System.out.println("Coloque a segunda nota:");
        Double nota2 = input.nextDouble();

        System.out.println("Coloque a terceira nota:");
        Double nota3 = input.nextDouble();

        System.out.println("Coloque a quarta nota:");
        Double nota4 = input.nextDouble();

        System.out.println("Coloque a quinta nota:");
        Double nota5 = input.nextDouble();

        System.out.println("Coloque a sexta nota:");
        Double nota6 = input.nextDouble();

        System.out.println("Coloque a setima nota:");
        Double nota7 = input.nextDouble();

        System.out.println("Coloque a oitava nota:");
        Double nota8 = input.nextDouble();

        //processando
        Double media_primeiro_bimestre = (nota1 + nota2) / 2;
        Double media_segundo_bimestre = (nota3 + nota4) / 2;

        Double media_primeiro_semestre =
                (media_primeiro_bimestre + media_segundo_bimestre) / 2;

        Double media_terceiro_bimestre = (nota5 + nota6) / 2;
        Double media_quarto_bimestre = (nota7 + nota8) / 2;
        Double media_segundo_semestre =
                (media_terceiro_bimestre + media_quarto_bimestre) / 2;

        Double media_final = (media_primeiro_semestre + media_segundo_semestre) / 2;

        //Saida
        System.out.printf("\n1° Bimestre: %.2f", media_primeiro_bimestre);
        System.out.printf("\n2° Bimestre: %.2f", media_segundo_bimestre);
        System.out.printf("\n1° Semestre: %.2f", media_primeiro_semestre);


        //Saida
        System.out.printf("\n3° Bimestre: %.2f", media_terceiro_bimestre);
        System.out.printf("\n4° bimestre: %.2f", media_quarto_bimestre);
        System.out.printf("\n2° semestre: %.2f", media_segundo_semestre);

        System.out.printf("\nMedia Final: %.2f", media_final);

    }
}