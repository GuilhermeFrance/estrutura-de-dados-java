package repository.fila.estatica;

import repository.fila.Enfileiravel;

public class FilaEstatica implements Enfileiravel {
    protected Object[] dados;
    protected int ponteiroInicio;
    protected int fim;
    protected int quantidade;

    public FilaEstatica(int tamanho){
        dados = new Object[tamanho];
        ponteiroInicio = 0;
        fim = -1; // 0 -> 1 //
        quantidade = 0;
    }

    public FilaEstatica() {
        this(10);
    }

    @Override
    public void enfileirar(Object objeto) {
        if(!estaCheia()) {
            fim = (fim + 1) % dados.length;
            dados[fim] = objeto;
            quantidade++;
        }else {
            System.err.println("Fila cheia");
        }
    }

    @Override
    public Object desenfileirar() {
        // Fila auxiliar
        Object temp = null;
        if(!estaVazia()){
        temp = dados[ponteiroInicio];
        ponteiroInicio = (ponteiroInicio + 1) % dados.length;
        quantidade--;
        } else {
            System.err.println("Fila vazia");
        }
        return temp;
    }



    public boolean estaVazia() {
        return quantidade == 0;
    }

    public boolean estaCheia() {
        return quantidade == dados.length;
    }

    public int avancarPonteiro(int ponteiro) {
        return (ponteiro + 1) % dados.length;
    }

    public int retrocederPonteiro(int ponteiro) {
        return (ponteiro - 1 + dados.length) % dados.length;
    }

    
}
