package repository.fila.estatica;

import repository.fila.DuplamenteEnfileiravel;

public class FilaEstaticaComDuplaTerminacao extends FilaEstatica implements DuplamenteEnfileiravel {

    @Override
    public void enfileirarInicio(Object objeto) {
        if (!estaCheia()) {
            if (estaVazia()) {
                fim = ponteiroInicio;
            } else {
                ponteiroInicio = retrocederPonteiro(ponteiroInicio);

            }
            dados[ponteiroInicio] = objeto;
            quantidade++;
        } else {
            System.err.println("Fila cheia!");
        }
    }

    @Override
    public Object desenfileirarFim() {
        Object temp = null;
        if (estaVazia()) {
            dados[fim] = temp;
            fim = retrocederPonteiro(fim);
            quantidade--;
        } else {
            System.err.println("Fila vaiza!");
        }
        return temp;
    }

    @Override
    public Object tras() {
        Object temp = null;
        if (!estaVazia()) {
            dados[fim] = temp;
        } else {
            System.err.println("Fila vazia");
        }
        return temp;
    }

    @Override
    public String imprimirTrasPraFrente(){
        String resultado = "";
        for(int i = fim; i > fim - quantidade; i--){
            resultado += dados[(i + dados.length) % dados.length];
            if(i != quantidade + 1) resultado += ", ";
        }
        return "[" + resultado + "]";

    }


}
