package control;

public class control {

    public double tempoPercorrerVetor(int tamanho) {
        int[] vetor = new int[tamanho];

        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = 0;
        }

        long inicio = System.nanoTime();

        for (int i = 0; i < vetor.length; i++) {
            int valor = vetor[i];
        }

        long fim = System.nanoTime();

        return (fim - inicio) / 1_000_000_000.0;
    }
}