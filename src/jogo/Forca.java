package jogo;

public class Forca {
    private static final String[] PARTES_FORCA = {
            "  +---+\n  |   |\n      |\n      |\n      |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n========="
    };

    private static final int MAX_TENTATIVAS = 6;
    private int tentativasRestantes;

    public Forca() {
        this.tentativasRestantes = MAX_TENTATIVAS;
    }

    public void exibirForca() {
        System.out.println("\n" + PARTES_FORCA[MAX_TENTATIVAS - tentativasRestantes] + "\n");
    }

    public void reduzirTentativa() {
        if (tentativasRestantes > 0) {
            tentativasRestantes--;
        }
    }

    public boolean estaVivo() {
        return tentativasRestantes > 0;
    }

    public int getTentativasRestantes() {
        return tentativasRestantes;
    }

    public int getTentativasTotais() {
        return MAX_TENTATIVAS;
    }

    public void reiniciar() {
        this.tentativasRestantes = MAX_TENTATIVAS;
    }

    public void exibirStatus() {
        System.out.println("💀 Tentativas restantes: " + tentativasRestantes + "/" + MAX_TENTATIVAS);
    }
}