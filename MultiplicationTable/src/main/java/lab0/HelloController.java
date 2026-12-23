package lab0;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;

public class HelloController implements Initializable {
    @FXML
    private Label l;
    @FXML
    private TextField tf;
    private int result;
    private final Random random = new Random();

    @Override
    public void initialize(URL url, ResourceBundle resources) {
        l.setText(multiplicationGenerator());
        tf.requestFocus();
    }

    private String multiplicationGenerator() {
        int a, b;
        do {
            a = random.nextInt(10);
            b = random.nextInt(10);
        } while (a == 0 || b == 0 || a == 1 || b == 1);
        result = a * b;
        return a + " * " + b;
    }

    @FXML
    private void onHelloButtonClick() {
        int answer;
        try {
            answer = Integer.parseInt(tf.getText());
        } catch (NumberFormatException e) {
            alertWindow("", "Введите число!", "Ошибка");
            tf.requestFocus();
            return;
        }

        if (answer == result) {
            alertWindow("ВЕРНО!", l.getText() + "=" + result, "Результат");
        } else {
            alertWindow("НЕВЕРНО!", "Верный ответ:\n" + l.getText() + "=" + result, "Результат");
        }
        l.setText(multiplicationGenerator());
        tf.clear();
        tf.requestFocus();
    }

    private void alertWindow(String header, String text, String title) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(text);
        alert.showAndWait();
    }
}
