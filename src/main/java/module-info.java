module junior.sergivaldo.mymind {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens junior.sergivaldo.mymind to javafx.fxml;
    exports junior.sergivaldo.mymind;
}