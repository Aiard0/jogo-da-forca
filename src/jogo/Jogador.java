package jogo;

public class Jogador {
    private String nome;
    private char[] letrasTentadas;
    private int quantidadeLetrasTentadas;

    public Jogador(String nome) {
        this.nome = nome;
        this.letrasTentadas = new char[26]; // Todas as letras do alfabeto
        this.quantidadeLetrasTentadas = 0;
    }

    public boolean tentarLetra(char letra) {
        // Verifica se a letra já foi tentada
        for (int i = 0; i < quantidadeLetrasTentadas; i++) {
            if (letrasTentadas[i] == letra) {
                return false; // Letra já foi tentada
            }
        }

        // Adiciona a nova letra
        if (quantidadeLetrasTentadas < letrasTentadas.length) {
            letrasTentadas[quantidadeLetrasTentadas] = letra;
            quantidadeLetrasTentadas++;
        }

        return true;
    }

    public void limparLetrasTentadas() {
        quantidadeLetrasTentadas = 0;
    }

    public void exibirLetrasTentadas() {
        if (quantidadeLetrasTentadas > 0) {
            System.out.print("Letras já tentadas: ");
            for (int i = 0; i < quantidadeLetrasTentadas; i++) {
                System.out.print(letrasTentadas[i] + " ");
            }
            System.out.println();
        }
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}