package lk.ijse.my_last_only_last.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import lk.ijse.my_last_only_last.Db.DbConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginPageController {

    @FXML
    public TextField usernametxt;
    @FXML
    public PasswordField password;
    @FXML
    public Button loginButton;
    @FXML
    public Label loginMessagelabel;
    @FXML
    private Button cancelbtn;

    @FXML
    public void handlelogin(ActionEvent actionEvent) throws SQLException, IOException {
        if (!usernametxt.getText().isBlank() && !password.getText().isBlank()) {
            validateLogin();
        } else {
            showErrorMessage("Please enter username and password");
        }
    }

    @FXML
    public void handlecancel(ActionEvent actionEvent) {
        Stage stage = (Stage) cancelbtn.getScene().getWindow();
        stage.close();
    }

    private void validateLogin() {
        try {
            Connection conn = DbConnection.getConnection();
            if (conn == null) {
                showErrorMessage("Username or Password is incorrect");
                return;
            }

            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, usernametxt.getText());
            ps.setString(2, password.getText());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                loadMenuForm();
            } else {
                showErrorMessage("Invalid username or password");
                usernametxt.clear();
                password.clear();
                usernametxt.requestFocus();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showErrorMessage("SQL Error: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            showErrorMessage("Unexpected Error: " + e.getMessage());
        }
    }

    private void loadMenuForm() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/view/MenuPage.fxml"));
        Parent menuRoot = fxmlLoader.load();

        MenuPageController controller = fxmlLoader.getController();
        controller.setUsername(usernametxt.getText());

        Scene menuScene = new Scene(menuRoot);
        Stage stage = (Stage) loginButton.getScene().getWindow();
        stage.setScene(menuScene);
        stage.centerOnScreen();
        stage.show();
    }

    private void showErrorMessage(String message) {
        loginMessagelabel.setVisible(true);
        loginMessagelabel.setText(message);
    }
}