package controller;

import Model.Cargo;
import Model.Funcionario;

import java.util.ArrayList;
import java.util.List;

public class FuncionarioController {


    private List<Funcionario> funcionarios;

    public FuncionarioController(){
        funcionarios = new ArrayList<>();

        funcionarios.add(new Funcionario("admin", "admin123", "Administrador", "12345678900", Cargo.CHEF));
        funcionarios.add(new Funcionario("caixa1", "caixa123", "Caixa 1", "98765432100", Cargo.CAIXA));
        funcionarios.add(new Funcionario("atendente1", "atendente123", "Atendente 1", "11122233344", Cargo.ATENDENTE));

    }



    public int verificarUsuario(String usuario, String senha) {

        try {
            if (usuario.isEmpty() || senha.isEmpty()) {
                System.out.println("Erro: usuário ou senha vazios.");
                return 0;
            }
            for (Funcionario funcionario : funcionarios) {
                if (funcionario.getUsuario().equals(usuario) &&
                        funcionario.getSenha().equals(senha)) {

                    return 1;
                } else {
                    System.out.println("usurio ou senha estão errados");
                    return 0;
                }
            }

        } catch (NullPointerException e) {
            System.out.println("Erro: usuário ou senha nulos.");
            return 0;
        }
        return 0;

    }
}
