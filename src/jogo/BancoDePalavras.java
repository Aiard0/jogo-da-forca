package jogo;

import java.util.Random;

public class BancoDePalavras {
    // Banco de palavras reduzido (sem palavras com underscore)
    private String[] palavras = {
            "JAVA",
            "CASA",
            "GATO",
            "CARRO",
            "BOLA",
            "SOL",
            "LUA",
            "MAR",
            "PAO",
            "CAFE"
    };

    private Random random;

    public BancoDePalavras() {
        this.random = new Random();
    }

    public String sortearPalavra() {
        return palavras[random.nextInt(palavras.length)];
    }

    public int getTotalPalavras() {
        return palavras.length;
    }

    public String[] getTodasPalavras() {
        return palavras;
    }
}