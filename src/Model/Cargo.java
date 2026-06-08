package Model;

public enum Cargo {
    CHEF(1),
    CAIXA(2),
    ATENDENTE(3);

    private int escolha;

    private Cargo(int escolha){
        this.escolha = escolha;
    }

    public int getCargo(){
        return escolha;
    }

}
