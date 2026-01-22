package Jogo;

import java.util.Scanner;
import java.util.Random;

public class RPG {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Qual seu nome:");
        String nome = leitor.nextLine();

        Player player = new Player(nome);
        Monstro monstro = new Monstro(nome);

        boolean jogo = true;

        while (jogo) {
            int jogada = random.nextInt(10);
            System.out.println("Jogada " + jogada);

            if (jogada <= 5) {
                player.atacar(monstro);
                System.out.println("Player ataca");
            } else {
                monstro.atacar(player);
                System.out.println("Monstro ataca");
            }

            if (player.getVida() <= 0) {
                jogo = false;
                System.out.println("Monstro ganhou");
            } else if (monstro.getVida() <= 0) {
                jogo = false;
                System.out.println("Player ganhou XP:10");
            }
        }
    }
}
