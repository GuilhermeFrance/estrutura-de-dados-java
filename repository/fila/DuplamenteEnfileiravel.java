package repository.fila;

public interface DuplamenteEnfileiravel extends Enfileiravel {

    public void enfileirarInicio(Object objeto);

    public Object desenfileirarFim();

    public Object tras();

    public String imprimirTrasPraFrente();
    
}
