module com.example.grundelementefx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.grundelementefx to javafx.fxml;
    exports com.example.grundelementefx;
}