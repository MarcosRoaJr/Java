package Jogo;

public abstract class Entidade {

    protected String nome;
    protected int vida;
    protected int forca;
    protected int nivel;

    public Entidade(String nome, int vida, int forca, int nivel) {
        this.nome = nome;
        this.vida = vida;
        this.forca = forca;
        this.nivel = nivel;
    }

    public int receberDano(int dano) {
        vida -= dano;
        if (vida < 0) {
            System.out.println("Essa entidade morreu!!!");
        }
        return vida;
    }

    public void atacar(Entidade alvo) {
        alvo.receberDano(forca);

        System.out.println(nome + " atacou " + alvo.nome + " causando " + forca + " de dano");
        System.out.println("Sobrou " + alvo.getVida() + " do seu alvo!");
    }

    public boolean entiVivo() {
        return vida > 0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getForça() {
        return forca;
    }

    public void setForça(int força) {
        this.forca = força;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

}
