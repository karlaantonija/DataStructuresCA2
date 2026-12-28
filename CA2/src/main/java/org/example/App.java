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

        sampleTests(); //TODO remove at some point

        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("homepage.fxml"));
        Pane p = fxmlLoader.load();
        scene = new Scene(p, 720, 620);

        stage.setScene(scene);
        stage.show();
    }

    private static void sampleTests() {
        AuctionLot al1 = new AuctionLot("Karla's Couch", "Hard surface blue couch", "Furniture", LocalDate.of(2006,6,25), 150, "url link");
        auctionLotSystemAPI.addAuctionLot(al1);

        AuctionLot al2 =new AuctionLot("Karla's Vase", "flower/animal designs", "Porcelain" ,LocalDate.of(2007,10,6), 10, "url link");
        auctionLotSystemAPI.addAuctionLot(al2);


        auctionLotSystemAPI.addAuctionLot(new AuctionLot("Karla's Painting", "plantsss", "Art", LocalDate.of(1965,6,30), 150, "url link"));
        auctionLotSystemAPI.addAuctionLot(new AuctionLot("Aimee's Vase", "much nicer than Karla's vase", "Porcelain", LocalDate.of(2026,12,12), 360, "url link"));

        auctionLotSystemAPI.addBidder(new Bidder("Aimee Kelly", "11 street", "555939673", "aimee@gmail"));
        auctionLotSystemAPI.addBidder(new Bidder("Karla Lucic", "98 street", "578246754", "karla@gmail"));

        Bid bid1 = new Bid(150, LocalDateTime.now(), 1);
        Bid bid2 = new Bid(160, LocalDateTime.now(), 2);
        Bid bid3 = new Bid(180, LocalDateTime.now(), 1);
        Bid bid4 = new Bid(270, LocalDateTime.now(), 2);

        al1.addBid(bid1);
        al1.addBid(bid2);
        al1.addBid(bid3);
        al1.addBid(bid4);

        Bid bid5 = new Bid(40, LocalDateTime.now(), 2);
        al2.addBid(bid5);
        auctionLotSystemAPI.addBidder(new Bidder("Karla", "43 BlackHill", "0874636", "karla@gmail.com"));
        auctionLotSystemAPI.addBidder(new Bidder("Aimee", "11 Scotland", "08936363", "aimee@gmail.com"));
        auctionLotSystemAPI.addBidder(new Bidder("Amy", "12 Scotland", "08936353", "amy@gmail.com"));
        auctionLotSystemAPI.addBidder(new Bidder("Klara", "44 BlackHill", "08936663", "klara@gmail.com"));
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