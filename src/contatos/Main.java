package contatos;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner t = new Scanner(System.in);

        Contato contato1 = new Contato();
        Contato contato2 = new Contato();
        Contato contato3 = new Contato();

        System.out.print("Digite o nome do contato 1: ");
        contato1.setNome(t.nextLine());

        System.out.print("Digite o telefone do contato 1: ");
        contato1.setTelefone(t.nextLine());

        System.out.print("\nDigite o nome do contato 2: ");
        contato2.setNome(t.nextLine());

        System.out.print("Digite o telefone do contato 2: ");
        contato2.setTelefone(t.nextLine());

        System.out.print("\nDigite o nome do contato 3: ");
        contato3.setNome(t.nextLine());

        System.out.print("Digite o telefone do contato 3: ");
        contato3.setTelefone(t.nextLine());

        System.out.println("\n--- CONTATOS ---");

        System.out.println(contato1.getNome() + " - " + contato1.getTelefone());
        System.out.println(contato2.getNome() + " - " + contato2.getTelefone());
        System.out.println(contato3.getNome() + " - " + contato3.getTelefone());

        t.close();
    }
}