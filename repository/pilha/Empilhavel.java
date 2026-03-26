package repository.pilha;

public interface Empilhavel {
    
    void empilhar(Object objeto);
    Object peek();
    void atualizar(Object objeto);
    Object desempilhar();

    boolean estaCheia();
    boolean estaVazia();
    String imprimir();
}
