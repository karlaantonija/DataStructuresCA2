package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import org.controllers.AuctionLotSystemAPI;
import org.models.AuctionLot;
import org.models.Bid;
import org.models.Bidder;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * JavaFX App
 *
 */
//
public class App extends Application {

    public static AuctionLotSystemAPI auctionLotSystemAPI = new AuctionLotSystemAPI();

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("homepage.fxml"));
        Pane p = fxmlLoader.load();
        scene = new Scene(p, 720, 620);

        stage.setScene(scene);
        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

    public static String getBidderNameFromId(int ID) {
        for (Bidder b : auctionLotSystemAPI.getBidders()) {
            if (b.bidderIdentifier == ID) {
                return b.name;
            }
        }
        return null;
    }

}