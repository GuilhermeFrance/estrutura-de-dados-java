package repository.pilha.estatica;

import repository.pilha.Empilhavel;

public class PilhaEstatica implements Empilhavel {

    private int ponteiroTopo;
    private Object[] dados;

    public PilhaEstatica(int tamanho){
        ponteiroTopo = -1;
        dados = new Object[tamanho];
    }

    @Override
    public void empilhar(Object objeto){
        if(!estaCheia()){
            ponteiroTopo++;
            dados[ponteiroTopo] = objeto;
        } else {
            System.err.println("Pilha cheia");
        }
    }

    @Override
    public void atualizar(Object objeto){
        if(!estaVazia()){
            dados[ponteiroTopo] = objeto;
        } else {
            System.err.println("Pilha vazia");
        }
    }

    @Override
    public Object desempilhar(){
        Object temp = null;
        if(!estaVazia()){
            temp = dados[ponteiroTopo];
            ponteiroTopo--;
        } else { 
            System.err.println("Pilha vazia");
        }
        return temp;
    }
    

    public boolean estaCheia(){
        return (ponteiroTopo == dados.length - 1);
    }

    public boolean estaVazia(){
        return (ponteiroTopo == -1);
    }
    
}
