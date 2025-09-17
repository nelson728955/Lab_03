/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab03_nelson;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 *
 * @author 6317924
 */
public class Lab03_Nelson extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
        
    @Override
    public void start(Stage primaryStage) {
       BorderPane root = new BorderPane();
       GridPane gp = new GridPane();
       gp.setHgap(10);
       gp.setVgap(10);
       gp.setPadding(new Insets(25, 25, 25, 25));
       root.setCenter(gp);
       
       Label fn = new Label("First Name: ");
       gp.add(fn, 0, 0);
       
       TextField fnTextField = new TextField();
       gp.add(fnTextField, 1, 0);
       
       Label ln = new Label("Last Name: ");
       gp.add(ln, 0, 1);
       
       TextField lnTextField = new TextField();
       gp.add(lnTextField, 1, 1);
       
       Label email = new Label("Email: ");
       gp.add(email, 0, 2);
       
       TextField emailTextField = new TextField();
       gp.add(emailTextField, 1, 2);
       
       Label pw = new Label("Email: ");
       gp.add(pw, 0, 3);
       
       PasswordField pwBox = new PasswordField();
       gp.add(pwBox, 1, 3);
       
       
       
       Scene scene = new Scene(root, 275, 300);
       primaryStage.setTitle("User Registration Form");
       primaryStage.setScene(scene);
       primaryStage.show();

    }   
}
