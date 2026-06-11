package utng.gtid2.jdj;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ImcApp extends Application {

    @Override
    public void start(Stage stage) {

        Label lblTitulo = new Label("Calculadora de IMC - UTNG");
        lblTitulo.getStyleClass().add("lbl-titulo");

        TextField txtNombre = new TextField();
        TextField txtPeso = new TextField();
        TextField txtAltura = new TextField();

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(new Label("Nombre:"), 0, 0);
        grid.add(txtNombre, 1, 0);

        grid.add(new Label("Peso (kg):"), 0, 1);
        grid.add(txtPeso, 1, 1);

        grid.add(new Label("Altura (m):"), 0, 2);
        grid.add(txtAltura, 1, 2);

        Button btnCalcular = new Button("Calcular IMC");
        Button btnLimpiar = new Button("Limpiar");

        btnCalcular.getStyleClass().add("btn-primary");
        btnLimpiar.getStyleClass().add("btn-secondary");

        btnCalcular.setMaxWidth(Double.MAX_VALUE);
        btnLimpiar.setMaxWidth(Double.MAX_VALUE);

        HBox botones = new HBox(8);
        botones.getChildren().addAll(btnCalcular, btnLimpiar);

        Label lblImc = new Label("IMC: ");
        lblImc.getStyleClass().add("lbl-resultado");

        Label lblCategoria = new Label("");

        ProgressBar pbImc = new ProgressBar(0);
        pbImc.setPrefWidth(350);

        btnCalcular.setOnAction(e -> {

            if (txtNombre.getText().isEmpty()
                    || txtPeso.getText().isEmpty()
                    || txtAltura.getText().isEmpty()) {

                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setTitle("Advertencia");
                alerta.setHeaderText(null);
                alerta.setContentText("Complete todos los campos");
                alerta.showAndWait();
                return;
            }

            try {

                double peso = Double.parseDouble(txtPeso.getText());
                double altura = Double.parseDouble(txtAltura.getText());

                double imc = peso / (altura * altura);

                lblImc.setText(String.format("IMC: %.2f", imc));

                if (imc < 18.5) {
                    lblCategoria.setText("Bajo peso");
                    lblCategoria.setStyle("-fx-text-fill: blue;");
                } else if (imc < 25) {
                    lblCategoria.setText("Normal");
                    lblCategoria.setStyle("-fx-text-fill: green;");
                } else if (imc < 30) {
                    lblCategoria.setText("Sobrepeso");
                    lblCategoria.setStyle("-fx-text-fill: orange;");
                } else {
                    lblCategoria.setText("Obesidad");
                    lblCategoria.setStyle("-fx-text-fill: red;");
                }

                pbImc.setProgress(Math.min(imc / 40.0, 1.0));

            } catch (NumberFormatException ex) {

                Alert alerta = new Alert(Alert.AlertType.ERROR);
                alerta.setTitle("Error");
                alerta.setHeaderText(null);
                alerta.setContentText("Peso y altura deben ser números válidos");
                alerta.showAndWait();
            }
        });

        btnLimpiar.setOnAction(e -> {

            txtNombre.clear();
            txtPeso.clear();
            txtAltura.clear();

            lblImc.setText("IMC: ");
            lblCategoria.setText("");

            pbImc.setProgress(0);
        });

        VBox root = new VBox(12);
        root.setPadding(new Insets(24));

        root.getChildren().addAll(
                lblTitulo,
                grid,
                botones,
                lblImc,
                lblCategoria,
                pbImc
        );

        Scene scene = new Scene(root, 400, 480);

        // Cargar CSS
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());

        stage.setTitle("UTNG - Calculadora IMC");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}