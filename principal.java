import java.util.Scanner;

public class principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        personagem p1 = new personagem();
        p1.setPontosdeVida(100);
        p1.setForca(20);
        p1.setDefesa(20);

        while (true) {
            System.out.println("Escolha um nome para o seu personagem: ");
            String nomeEscolhido = teclado.nextLine();

            System.out.println("Certeza que deseja usar o nome: " + nomeEscolhido + " ? (sim/não)");
            String escolha = teclado.nextLine();

            if (escolha.equalsIgnoreCase("sim")) {
                p1.setNome(nomeEscolhido);
                System.out.println("Personagem criado com sucesso!");
                p1.apresentar();
                break;
            } else {
                System.out.println("Ok! Vamos escolher outro nome.");
            }
        }

        teclado.close();
    }
}
