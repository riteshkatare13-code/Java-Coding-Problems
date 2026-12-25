import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class LoginUI extends Application {

    @Override
    public void start(Stage stage) {

        Label title = new Label("Login");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        TextField visiblePassword = new TextField();
        visiblePassword.setPromptText("Password");

        // Keep both password fields in sync
        visiblePassword.textProperty().bindBidirectional(passwordField.textProperty());

        visiblePassword.setManaged(false);
        visiblePassword.setVisible(false);

        CheckBox showPassword = new CheckBox("Show Password");

        Button loginBtn = new Button("Login");
        loginBtn.setPrefWidth(200);

        Label message = new Label();

        // Disable button if fields are empty
        loginBtn.disableProperty().bind(
                Bindings.isEmpty(usernameField.textProperty())
                        .or(Bindings.isEmpty(passwordField.textProperty()))
        );

        // Toggle password visibility
        showPassword.setOnAction(e -> {
            boolean show = showPassword.isSelected();
            visiblePassword.setVisible(show);
            visiblePassword.setManaged(show);
            passwordField.setVisible(!show);
            passwordField.setManaged(!show);
        });

        // Login validation
        loginBtn.setOnAction(e -> {
            if (usernameField.getText().equals("Ram12")
                    && passwordField.getText().equals("Ram@123")) {

                message.setTextFill(Color.GREEN);
                message.setText("Login Successful!");
            } else {
                message.setTextFill(Color.RED);
                message.setText("Invalid Username or Password");
            }
        });

        // Press Enter to login
        passwordField.setOnAction(e -> loginBtn.fire());
        visiblePassword.setOnAction(e -> loginBtn.fire());

        VBox layout = new VBox(15,
                title,
                usernameField,
                passwordField,
                visiblePassword,
                showPassword,
                loginBtn,
                message
        );
	}
}
