package Model;

public class Funcionario {

    private String usuario;
    private String senha;
    private String nome;
    private String CPF;
    private Cargo cargo;


    public Funcionario(String usuario, String senha, String nome, String CPF, Cargo cargo) {
        this.usuario = usuario;
        this.senha = senha;
        this.nome = nome;
        this.CPF = CPF;
        this.cargo = cargo;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }
}
