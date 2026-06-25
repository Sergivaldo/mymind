package junior.sergivaldo.mymind;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

import java.time.LocalDateTime;

public class NotaControlador {

    @FXML
    private TextField tituloNota;

    @FXML
    private Label dataNota;

    @FXML
    private TextArea textoNota;

    @FXML
    private ImageView bttAdd;

    @FXML
    private ListView<Label> listaNotas;

    @FXML
    private Label contadorNotas;

    private NotaBancoDeDados notaBancoDeDados = new NotaBancoDeDadosMemoria();

    @FXML
    public void initialize() {

//        tituloNota.textProperty().addListener((obs, valorAntigo, valorNovo) -> {
//            System.out.println(valorNovo);
//            dataNota.setText(Utilitarios.formatarData(notaModelo.getDataDeModificacao()));
//        });
//
//        textoNota.textProperty().addListener((obs, valorAntigo, valorNovo) -> {
//            dataNota.setText(Utilitarios.formatarData(notaModelo.getDataDeModificacao()));
//        });

        bttAdd.setOnMouseClicked(this::adicionarNota);

    }

    public void adicionarNota(MouseEvent event) {

        NotaModelo nota = new NotaModelo(
                tituloNota.getText(),
                textoNota.getText(),
                LocalDateTime.now()
        );
        notaBancoDeDados.adicionar(nota);
        Label novaNota = new Label(nota.getId() + "-" + nota.getTitulo());
        novaNota.setStyle("-fx-font-size: 16px; -fx-text-fill: #e8e8e8");
        novaNota.setOnMouseClicked(e -> {
            tituloNota.setText(nota.getTitulo());
            textoNota.setText(nota.getConteudoDaNota());
            dataNota.setText(Utilitarios.formatarData(nota.getDataDeModificacao()));
        });
        listaNotas.getItems()
                .add(novaNota);
        this.tituloNota.clear();
        this.contadorNotas.setText(
                Utilitarios.formatarContagemNotas(
                        listaNotas.getItems()
                                .size()
                )
        );
        System.out.println(nota);
    }

}
