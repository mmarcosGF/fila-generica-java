import java.util.ArrayList;

public class Fila<T> {
    private ArrayList<T> itens = new ArrayList<>();

    // Adiciona um objeto do tipo T ao final da fila
    public void adicionar(T item) {
        itens.add(item);
    }

    // Retorna e remove o primeiro elemento da fila (FIFO)
    public T proximo() {
        if (vazia()) {
            return null;
        }
        return itens.remove(0);
    }

    // Retorna o primeiro elemento da fila sem removê-lo
    public T primeiro() {
        if (vazia()) {
            return null;
        }
        return itens.get(0);
    }

    public boolean vazia() {
        return itens.isEmpty();
    }

    public int quantidade() {
        return itens.size();
    }

    // Percorre todos os elementos da fila e os exibe
    public void listar() {
        if (vazia()) {
            System.out.println("[Fila Vazia]");
            return;
        }
        for (T item : itens) {
            System.out.println(item);
        }
    }
}