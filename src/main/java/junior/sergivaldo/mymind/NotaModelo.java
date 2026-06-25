package junior.sergivaldo.mymind;

import java.time.LocalDateTime;

public class NotaModelo {

    private int id;

    private String titulo;

    private LocalDateTime dataDeModificacao;

    private String conteudoDaNota;

    public NotaModelo(String titulo, String conteudoDaNota, LocalDateTime dataDeModificacao) {

        this.titulo = titulo;
        this.dataDeModificacao = dataDeModificacao;
        this.conteudoDaNota = conteudoDaNota;
    }


    public int getId() {

        return id;
    }

    public String getTitulo() {

        return titulo;
    }

    public LocalDateTime getDataDeModificacao() {

        return dataDeModificacao;
    }

    public String getConteudoDaNota() {

        return conteudoDaNota;
    }


    public void setConteudoDaNota(String conteudoDaNota) {

        this.conteudoDaNota = conteudoDaNota;
        this.dataDeModificacao = LocalDateTime.now();
        System.out.println(conteudoDaNota);
    }

    public void setTitulo(String titulo) {

        this.titulo = titulo;
        this.dataDeModificacao = LocalDateTime.now();
        System.out.println(titulo);
    }


    public void setId(int id) {

        this.id = id;
    }

    @Override
    public String toString() {

        return "NotaModelo{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                '}';
    }

}