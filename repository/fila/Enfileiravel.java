package repository.fila;

public interface Enfileiravel {
    void enfileirar(Object dado);
    Object frente();
    void atualizarInicio(Object novoDado);
    void atualizarFim(Object novoDado);
    Object desenfileirar();

    boolean estaVazia();
    boolean estaCheia();
    String imprimir();
}