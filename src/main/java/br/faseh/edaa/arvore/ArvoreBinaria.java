package br.faseh.edaa.arvore;


/**
 * Classe que representa a árvore binária.
 * todo(Aqui você deve criar o método para inserir os elementos na árvore)
 *
 */

public class ArvoreBinaria {

    private NoBinario raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    public void inserir(int valor) {
        this.raiz = inserirRecursivo(this.raiz, valor);
    }

    private NoBinario inserirRecursivo(NoBinario atual, int valor) {
        if (atual == null) {
            return new NoBinario(valor);
        }

        // O valor é menor que o nó atual, para a esquerda
        if (valor < atual.getNumero()) {
            atual.setEsquerda(inserirRecursivo(atual.getEsquerda(), valor));
        }
        // O valor é maior que o nó atual, para a direita
        else if (valor > atual.getNumero()) {
            atual.setDireita(inserirRecursivo(atual.getDireita(), valor));
        }

        return atual;
    }
    public void exibirEmOrdem() {
        System.out.print("Árvore (Em Ordem): ");
        exibirEmOrdemRecursivo(this.raiz);
        System.out.println(); // Apenas para quebrar a linha no final
    }

    private void exibirEmOrdemRecursivo(NoBinario atual) {
        if (atual != null) {
            //menores valores para a esquerda
            exibirEmOrdemRecursivo(atual.getEsquerda());

            System.out.print(atual.getNumero() + " ");

            // maiores valores para a direita
            exibirEmOrdemRecursivo(atual.getDireita());
        }
    }
    public void exibirPreOrdem() {
        System.out.print("Árvore (Pré-ordem): ");
        exibirPreOrdemRecursivo(this.raiz);
        System.out.println();
    }

    private void exibirPreOrdemRecursivo(NoBinario atual) {
        if (atual != null) {
            // raiz PRIMEIRO
            System.out.print(atual.getNumero() + " ");

            // Desce para a esquerda
            exibirPreOrdemRecursivo(atual.getEsquerda());

            // Desce para a direita
            exibirPreOrdemRecursivo(atual.getDireita());
        }
    }
}
