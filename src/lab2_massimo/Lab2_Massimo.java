package lab2_massimo;

import javafx.application.Application;
import javafx.stage.Stage;
import java.util.Random;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
/**
 *
 * @author massi
 */
public class Lab2_Massimo extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        BorderPane borderpane = new BorderPane();
        Label topLabel = new Label("Random Game");
        borderpane.setTop(topLabel);

        Label bottomLabel = new Label("Waiting...");
        borderpane.setBottom(bottomLabel);

        VBox middle = new VBox();

        Label lblImage = new Label();
        
        middle.getChildren().add(lblImage);
        
        borderpane.setCenter(middle);
        Random rand = new Random();
        int randomNumber = rand.nextInt(20) + 101; 
        String imagePath = "src\\lab2_massimo\\images\\" + randomNumber + ".jpg"; 

        Image img = new Image("file:" + imagePath);

        lblImage.setGraphic(new ImageView(img));

        Scene scene = new Scene(borderpane, 250, 300);

        stage.setTitle("Java Games");

        stage.setScene(scene);
        stage.show();
    }
    
}
