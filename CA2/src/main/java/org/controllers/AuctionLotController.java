package org.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import org.example.App;
import org.models.AuctionLot;
import org.models.Bid;
import org.models.Bidder;

import java.io.IOException;
import java.time.LocalDateTime;

public class AuctionLotController {

    //AUCTION LOT VARIABLES
    public Button ALdeleteButton;
    public TextField ALtitleField;
    public TextField ALdescriptionField;
    public ComboBox<String> ALtypeBox;
    public DatePicker ALoriginDate;
    public TextField ALaskingPriceField;
    public TextField ALimageField;
    public Button ALaddButton;
    public TextArea detailsArea;
    public VBox ALVboxForm;
    public VBox bidVboxForm;
    public TreeView<Object> ALtreeView;
    public Button backButton;

    // BID VARIABLES
    public TextField BidAmountField;
    public ComboBox<String> BidBidderField;
    public Button BidAddButton;


    @FXML
    public void initialize() {

        if (bidVboxForm != null) {
            bidVboxForm.setVisible(false);
        }

        //for Plot type combobox
        if (ALtypeBox != null) {
            ALtypeBox.getItems().addAll("Porcelain","Art", "Furniture", "Tech", "Literature");
        }

        // Add to bidder combo box
        for (Bidder b : AuctionLotSystemAPI.bidderList) {
            BidBidderField.getItems().add(String.format("%04d", b.bidderIdentifier)+ ": " + b.name);
        }


        //for TreeView. If statement is necessary because this controller is used by homepage.fxml too, and it doesn't have a treeView.
        //It allows the user to select a campsite they added, so that they can add an auction lot to it.
        if (ALtreeView != null) {
            refreshTree();
            //TreeItem<Object> rootItem = new TreeItem<>("Auction Lots");
            //rootItem.setExpanded(true);
            //ALtreeView.setRoot(rootItem);

            ALtreeView.getSelectionModel()
                    .selectedItemProperty()
                    .addListener((obs, oldItem, newItem) -> {

                        if (newItem != null) {
                            System.out.println("Selected: "
                                    + newItem.getValue());
                        }
                    });

        }
    }

    //ADDING METHODS
    public void addAuctionLot(ActionEvent event) {
        double askingPrice;
        try {
            askingPrice = Double.parseDouble(ALaskingPriceField.getText().trim());
        } catch (NumberFormatException e) {
            System.out.println("Asking price must be a number");
            return;
        }

        AuctionLot auctionLot = new AuctionLot(
                ALtitleField.getText(), ALdescriptionField.getText(),
                ALtypeBox.getValue(), ALoriginDate.getValue(),
                askingPrice, ALimageField.getText());
        App.auctionLotSystemAPI.addAuctionLot(auctionLot);
        refreshTree();
    }

    public void addBid(ActionEvent actionEvent) {
        double bidAmount;
        try {
            bidAmount = Double.parseDouble(BidAmountField.getText().trim());
        } catch (NumberFormatException e) {
            System.out.println("Amount must be a number");
            return;
        }

        Bid bid = new Bid(bidAmount, LocalDateTime.now(), Integer.parseInt(BidBidderField.getValue().substring(0,4)));
        AuctionLot al = (AuctionLot) ALtreeView.getSelectionModel().getSelectedItem().getValue();

        al.addBid(bid);

        BidAmountField.setText(null);
        BidBidderField.setValue(null);

        refreshTree();

    }

    //SELECTING
    public void selectItem() {
        TreeItem<Object> item = ALtreeView.getSelectionModel().getSelectedItem();

        if (item != null) {
            System.out.println(item.getValue());
        }

        Object obj = item.getValue();
        if (obj instanceof AuctionLot) {
            ALVboxForm.setVisible(false);
            bidVboxForm.setVisible(true);

            AuctionLot a = (AuctionLot) obj;

            detailsArea.setText(
                    "Title: " + a.getTitle() +
                            "\nDescription: " + a.getDescription() +
                            "\nOrigin Date: " + a.getDateOfOrigin() +
                            "\nAsking Price: " + a.getAskingPrice() +
                            "\nImage: " + a.getImage()
            );

            //so that clicking a white space in the treeView does not give an error
            if (item == null) return;
        }

        else if(obj instanceof String && ((String) obj).contains("Bid")) {
            System.out.println("BID CLICKED");
            ALVboxForm.setVisible(false);
            bidVboxForm.setVisible(false);

            // get bid key
            String s = (String) obj;
            int key = Integer.parseInt(s.substring(4));

            // get auction lot parent
            AuctionLot a = (AuctionLot) item.getParent().getValue();

            // get bid with hashing
            Bid bid = a.bidList.getBid(key);

            // display bid information
            LocalDateTime date = bid.dateTimeOfBid;
            detailsArea.setText(
                    "Amount: " + bid.getAmount() +
                    "\nBidder ID: " + bid.bidderID +
                    "\nDate: " + date.getDayOfMonth() + "-" + date.getMonthValue() + "-" + date.getYear() +
                    "\nTime: " + date.getHour() + ":" + date.getMinute() + ":" + date.getSecond()
            );
            }
    }

    //REMOVING METHODS

    //Kianna
    public void removeAuctionLot(MouseEvent event) {

    }

    private void refreshTree() {
        if (ALtreeView == null) return;

        TreeItem<Object> root = new TreeItem<>("Auction Lots");
        root.setExpanded(true);

        for (AuctionLot currentLot : App.auctionLotSystemAPI.getAuctionLots()) {
            TreeItem<Object> AuctionLotObject = new TreeItem<>(currentLot);

            for (int i = 1; i <= currentLot.bidIDCounter-1; i++) {
                AuctionLotObject.getChildren().add(new TreeItem<>("Bid " + i));
            }
            root.getChildren().add(AuctionLotObject);

        }
        ALtreeView.setRoot(root);
    }

    public void backButtonClick()  throws IOException {
        App.setRoot("homepage");
    }


}
