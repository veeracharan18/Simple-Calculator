import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class CalculatorFX extends Application {

    @Override
    public void start(Stage primaryStage) {
        TextField number1Field = new TextField();
        number1Field.setPromptText("Enter first number");

        TextField number2Field = new TextField();
        number2Field.setPromptText("Enter second number");

        Label resultLabel = new Label("Result will appear here");

        Button addButton = new Button("Add");
        Button subtractButton = new Button("Subtract");

        addButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        subtractButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");

        addButton.setOnAction(e -> {
            try {
                double num1 = Double.parseDouble(number1Field.getText().trim());
                double num2 = Double.parseDouble(number2Field.getText().trim());
                double result = num1 + num2;
                resultLabel.setText("Result: " + result);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Please enter valid numbers!");
            }
        });

        subtractButton.setOnAction(e -> {
            try {
                double num1 = Double.parseDouble(number1Field.getText().trim());
                double num2 = Double.parseDouble(number2Field.getText().trim());
                double result = num1 - num2;
                resultLabel.setText("Result: " + result);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Please enter valid numbers!");
            }
        });

        HBox inputs = new HBox(10, number1Field, number2Field);
        HBox buttons = new HBox(10, addButton, subtractButton);

        VBox root = new VBox(15, inputs, buttons, resultLabel);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 350, 150);

        primaryStage.setTitle("Simple Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
