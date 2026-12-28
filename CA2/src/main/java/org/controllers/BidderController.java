package org.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import org.example.App;
import org.models.AuctionLot;
import org.models.Bid;
import org.models.Bidder;
import org.utils.MyIterator;

import java.io.IOException;

public class BidderController {

    public TextField BidderNameField;
    public TextField BidderAddressField;
    public TextField BidderPhoneField;
    public TextField BidderEmailField;
    public Button BidderAddButton;
    public Button backButton;
    public VBox bidderVbox;
    public TreeView<Object> bidderTreeView;
    public TextArea bidderDetailsArea;


    @FXML
    public void initialize() {

        if (bidderTreeView != null) {
            refreshTree();
        }
    }

    //SELECTING
    public void selectItem() {
        TreeItem<Object> item = bidderTreeView.getSelectionModel().getSelectedItem();

        if (item == null) return;

        Bidder bidder = (Bidder) item.getValue();

        bidderDetailsArea.setText(
                "Bidder ID: " + bidder.bidderIdentifier +
                        "\nName: " + bidder.name +
                        "\nAddress: " + bidder.address +
                        "\nTelephone: " + bidder.telephone +
                        "\nEmail: " + bidder.email

        );
    }

    //ADDING METHODS
    public void addBidder(ActionEvent event) {

        Bidder bidder = new Bidder(
                BidderNameField.getText(),
                BidderAddressField.getText(),
                BidderPhoneField.getText(),
                BidderEmailField.getText()
        );

        App.auctionLotSystemAPI.addBidder(bidder);
        System.out.println("Bidder Added");
        refreshTree();

        BidderNameField.clear();
        BidderAddressField.clear();
        BidderPhoneField.clear();
        BidderEmailField.clear();
    }

    private void refreshTree() {
        if (bidderTreeView == null) return;

        TreeItem<Object> root = new TreeItem<>("Bidders");
        root.setExpanded(true);

        MyIterator<Bidder> it = App.auctionLotSystemAPI.getBidders().iterator();
        while (it.hasNext()) {
            root.getChildren().add(new TreeItem<>(it.next()));
        }
        bidderTreeView.setRoot(root);
    }

    public void backButtonClick(ActionEvent actionEvent) throws IOException {
        App.setRoot("homepage");
    }
}
