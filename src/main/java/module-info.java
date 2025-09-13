module com.bank.forntend {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens com.bank.forntend to javafx.fxml;
    exports com.bank.forntend;
}