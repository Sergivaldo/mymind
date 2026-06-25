package junior.sergivaldo.mymind;

import java.util.HashMap;
import java.util.Map;

public class NotaBancoDeDadosMemoria implements NotaBancoDeDados {

    private static final Map<Integer, NotaModelo> notas = new HashMap<>();
    private static Integer contagemNotas = 0;

    @Override
    public void adicionar(NotaModelo nota) {
        nota.setId(++contagemNotas);
        notas.put(nota.getId(), nota);
    }

    @Override
    public NotaModelo buscar(int id) {
        return notas.getOrDefault(id, null);
    }

    @Override
    public void atualizar(NotaModelo nota) {
        if (notas.containsKey(nota.getId())) {
            notas.put(nota.getId(), nota);
        }
    }

    @Override
    public void remover(int id) {
        notas.remove(id);
    }

}
