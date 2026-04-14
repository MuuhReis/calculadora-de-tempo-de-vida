import java.util.Scanner;

public class TempoDeVida {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nome;
        int nasc;
        int anoAtual;
        int anos;
        int meses;
        int dias;
        int horas;
        int minutos;
        int seg;

        System.out.println("\n Vamos descobrir quantos anos, meses, dias, horas, minutos e segundos temos de vida?");

        System.out.print("\n Informe seu nome: ");
        nome = input.nextLine();

        System.out.print(nome + " informe seu ano de nascimento: ");
        nasc = input.nextInt();

        System.out.print(nome + " Informe o ano atual: ");
        anoAtual = input.nextInt();

        input.close();

        if (anoAtual < nasc) {
            System.out.println("informações invalidas.");
            return;
        }

        anos = anoAtual - nasc;
        meses = anos * 12;
        dias = anos * 365;
        horas = dias * 24;
        minutos = horas * 60;
        seg = minutos * 60;

        System.out.println("\n Olá " + nome + " você tem:");
        System.out.println(anos + " anos de vida.");
        System.out.println(meses + " mesês de vida.");
        System.out.println(dias + " dias de vida.");
        System.out.println(horas + " horas de vida.");
        System.out.println(minutos + " minutos de vida.");
        System.out.println(seg + " segundos de vida.");

    }
    
}
