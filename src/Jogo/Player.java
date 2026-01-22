package Jogo;

public class Player extends Entidade {

    private static final int VIDA_INICIAL = 120;
    private static final int FORCA_INICIAL = 20;
    private static final int NIVEL_INICIAL = 1;

    public Player(String nome) {
        super(nome, VIDA_INICIAL, FORCA_INICIAL, NIVEL_INICIAL);
    }
}
