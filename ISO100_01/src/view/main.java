package view;

import control.control;

public class main {

    public static void main(String[] args) {
        control control = new control();

        int[] tamanhos = {1000, 10000, 100000};

        for (int tamanho : tamanhos) {
            double tempo = control.tempoPercorrerVetor(tamanho);
            System.out.printf("O tempo para percorrer um vetor de %d posições é de: %.9f segundos%n",
                    tamanho, tempo);
        }
    }
}