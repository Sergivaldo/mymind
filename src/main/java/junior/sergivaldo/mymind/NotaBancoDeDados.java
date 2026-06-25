package junior.sergivaldo.mymind;

public interface NotaBancoDeDados {

    void adicionar(NotaModelo nota);

    NotaModelo buscar(int id);

    void atualizar(NotaModelo nota);

    void remover(int id);

}
