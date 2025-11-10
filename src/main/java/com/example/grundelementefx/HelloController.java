package com.example.grundelementefx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;

public class HelloController {


    public Label lblColor;
    public CheckBox cbText1;
    public Label lblText1;
    public CheckBox cbText2;
    public Label lblText2;
    public ComboBox cbTest;
    public ListView lstTest;


    public void onGreenRbClick(MouseEvent mouseEvent) {
        lblColor.setStyle("-fx-background-color: green;");
    }
    public void onBlueRbClick(MouseEvent mouseEvent) {
        lblColor.setStyle("-fx-background-color: blue;");
    }
    public void onRedRbClick(MouseEvent mouseEvent) {
        lblColor.setStyle("-fx-background-color: red;");
    }

    public void onCbText1Clicked(MouseEvent mouseEvent) {
        lblText1.setVisible(cbText1.isSelected());
    }
    public void OnCbText2Clicked(MouseEvent mouseEvent) {
        lblText2.setVisible(cbText2.isSelected());
    }

    public void onHelloButtonClick(ActionEvent actionEvent) {
    }
}
