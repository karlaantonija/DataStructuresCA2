package org.controllers;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import org.example.App;

import java.io.IOException;

public class HomepageController {

    //HOMEPAGE VARIABLES
    public Button addAuctionLotPageButton;
    public Button addBidderPageButton;
    public Button searchAuctionLotScene;
    public Button searchBidderScene;
    public Button quitButton;

    //SCENE CHANGES METHODS
    public void addAuctionLotView(ActionEvent event) throws IOException {
        App.setRoot("AuctionLot");
    }

    public void addBidderView(ActionEvent event) throws IOException {
       App.setRoot("bidder");
    }

    public void searchAuctionLotsView(ActionEvent event) throws IOException {
        App.setRoot("searchAuctionLot");
    }

    public void searchBiddersView(ActionEvent event) throws IOException {
        App.setRoot("searchBidder");
    }

    public void quitPage(){
        Stage stage = (Stage) quitButton.getScene().getWindow();
        stage.close();
    }
}
