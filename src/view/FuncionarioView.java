package view;
import controller.FuncionarioController;
import java.util.Scanner;

public class FuncionarioView {

    private Scanner ler = new Scanner(System.in);
    private FuncionarioController funcionarioController = new FuncionarioController();

    public void mostrarFuncionarioView(){

        int escolha;

        do {
            System.out.printf("usuario: ");
            String usuario = ler.nextLine();

            System.out.printf("senha: ");
            String senha = ler.nextLine();

            escolha = funcionarioController.verificarUsuario(usuario,senha);

            if(escolha == 1){
                System.out.println("login bem sucedido");
            }
        }while (escolha != 1);

        int escolhaFuncioanrio;

        do {
            System.out.println("Bem vindo ao sistema de funcionarios");
            System.out.println("1 - Cadastrar Funcionario");
            System.out.println("2 - Listar Funcionarios");
            System.out.println("3 - Colocar Animais");
            System.out.println("4 - Listar Animais");
            System.out.println("5 - Doar Animal(remover do sistema)");
            System.out.println("6 - Sair");
            escolhaFuncioanrio = ler.nextInt();


        }while (escolhaFuncioanrio != 6);



    }
}
