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
       gp.setAlignment(Pos.CENTER);
       gp.setHgap(10);
       gp.setVgap(10);
       gp.setPadding(new Insets(25, 25, 25, 25));
       root.setCenter(gp);
       
       Scene scene = new Scene(root, 275, 300);
       primaryStage.setTitle("");
       primaryStage.setScene(scene);
       primaryStage.show();

    }   
}
