package br.faseh.edaa.arvore;


/**
 * Classe que representa cada nó da árvore binária.
 */
public class NoBinario {
    private int numero;
    private NoBinario direita;
    private NoBinario esquerda;

    public NoBinario(int numero) {
        this.numero = numero;
        this.direita = null;
        this.esquerda = null;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public NoBinario getDireita() {
        return direita;
    }

    public void setDireita(NoBinario direita) {
        this.direita = direita;
    }

    public NoBinario getEsquerda() {
        return esquerda;
    }

    public void setEsquerda(NoBinario esquerda) {
        this.esquerda = esquerda;
    }
}




