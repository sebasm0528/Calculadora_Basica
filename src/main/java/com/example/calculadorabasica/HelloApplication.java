package com.example.calculadorabasica;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {

        Label titulo = new Label("- Calculadora Básica -");
        Label resultado = new Label("Resultado: ");

        TextField campo1 = new TextField();
        TextField campo2 = new TextField();
        campo1.setPromptText("Primer número");
        campo2.setPromptText("Segundo número");

        Button btnSumar = new Button("Sumar");
        Button btnRestar = new Button("Restar");
        Button btnMultiplicar = new Button("Multiplicar");
        Button btnDividir = new Button("Dividir");
        Button btnLimpiar = new Button("Limpiar");

        btnSumar.setOnAction(evento -> {
            double a = Double.parseDouble(campo1.getText());
            double b = Double.parseDouble(campo2.getText());
            resultado.setText("Resultado: " + (a + b));
        });

        btnRestar.setOnAction(evento -> {
            double a = Double.parseDouble(campo1.getText());
            double b = Double.parseDouble(campo2.getText());
            resultado.setText("Resultado: " + (a - b));
        });

        btnMultiplicar.setOnAction(evento -> {
            double a = Double.parseDouble(campo1.getText());
            double b = Double.parseDouble(campo2.getText());
            resultado.setText("Resultado: " + (a * b));
        });

        btnDividir.setOnAction(evento -> {
            double a = Double.parseDouble(campo1.getText());
            double b = Double.parseDouble(campo2.getText());
            if (b == 0) {
                resultado.setText("No se puede dividir para 0");
            } else {
                resultado.setText("Resultado: " + (a / b));
            }
        });

        btnLimpiar.setOnAction(evento -> {
            campo1.setText("");
            campo2.setText("");
            resultado.setText("Resultado: ");
        });

        VBox contenedor = new VBox(10);
        contenedor.setAlignment(Pos.CENTER);
        contenedor.getChildren().addAll(titulo);
        contenedor.getChildren().addAll(campo1);
        contenedor.getChildren().addAll(campo2);
        contenedor.getChildren().addAll(btnSumar);
        contenedor.getChildren().addAll(btnRestar);
        contenedor.getChildren().addAll(btnMultiplicar);
        contenedor.getChildren().addAll(btnDividir);
        contenedor.getChildren().addAll(btnLimpiar);
        contenedor.getChildren().addAll(resultado);

        Scene escena = new Scene(contenedor, 400, 400);

        stage.setTitle("Calculadora");
        stage.setScene(escena);
        stage.show();
    }
}
