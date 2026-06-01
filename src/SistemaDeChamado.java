import java.util.*;

public class SistemaDeChamado {

    private final Map<Integer, Queue<Chamado>> filas;

    public SistemaDeChamado() {
        filas = new TreeMap<>(Collections.reverseOrder());
    }

    public void adicionar(Chamado chamado) {
        filas.computeIfAbsent(
                chamado.getPrioridade(),
                k -> new LinkedList<>()
        ).add(chamado);
    }

    public Chamado proximo() {

        for (Queue<Chamado> fila : filas.values()) {
            if (!fila.isEmpty()) {
                return fila.poll();
            }
        }

        return null;
    }

    public Chamado consultarProximo() {

        for (Queue<Chamado> fila : filas.values()) {
            if (!fila.isEmpty()) {
                return fila.peek();
            }
        }

        return null;
    }

    public long tamanho() {

        long total = 0;

        for (Queue<Chamado> fila : filas.values()) {
            total += fila.size();
        }

        return total;
    }
}