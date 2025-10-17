    import java.util.Scanner;
    public class Atividade_02{
        public static void main(String[] args){
          Scanner input = new Scanner(System.in);

          //Entrada
            System.out.println("Digite a temperatura em celcius: ");
            Double celsius = input.nextDouble();

            //Processando
            Double fahrenheit = ((celsius * 9)/5) + 32;
            Double kelvin = celsius + 273.15;

            //Saida
            System.out.printf("\nTemperatura em Cesius: %.1f °C", celsius);
            System.out.printf("\nTemperatura em Fahrenheit: %.1f °F", fahrenheit);
            System.out.printf("\nTemperatura em Kelvin: %.2f K", kelvin);
        }
    }
