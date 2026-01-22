package Jogo;

public class Monstro extends Entidade {

    private static final int VIDA_INICIAL = 20;
    private static final int FORCA_INICIAL = 15;
    private static final int NIVEL_INICIAL = 1;

    public Monstro(String nome) {
        super("Zombie", VIDA_INICIAL, FORCA_INICIAL, NIVEL_INICIAL);
    }
}
