package view;

import java.util.Scanner;

public class PrincipalView {
    private Scanner ler = new Scanner(System.in);
    public FuncionarioView funcionarioView = new FuncionarioView();


    public void mostrarPrincipalView(){
        System.out.println("bem vindo ao lojas de pet");
        int escolha;
        do {
            System.out.println("1 - Cliente");
            System.out.println("2 - Funcionario");
            System.out.println("3 - Sair");
            System.out.print("Escolha: ");

            while (!ler.hasNextInt()) {
                System.out.println("Digite um número válido.");
                ler.nextLine();
            }
            escolha = ler.nextInt();
            ler.nextLine();

            switch (escolha) {
                case 1:
                    System.out.println();
                    break;
                case 2:
                    funcionarioView.mostrarFuncionarioView();
                    escolha = 3;
                    break;
                case 3:
                    System.out.println("obrigado por usar o sistema");
                    break;
                default:
                    System.out.println("Opção inválida");
                    break;
            }
        } while (escolha != 3);
    }
}
