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
import org.utils.MyIterator;

import javax.swing.*;
import java.io.IOException;
import java.time.LocalDate;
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

    //SELLING AN AUCTION LOT
    public Button acceptHighestBid;
    public Label highestBidLabel;
    public Label highestBidderLabel;
    public Label saleStatusLabel;

    //EDITING AN AUCTION LOT
    public TextField editLotTitle;
    public TextField editLotDescription;
    public ComboBox<String> editLotType;
    public DatePicker editLotDateOfOrigin;
    public TextField editLotAskingPrice;
    public TextField editLotImage;
    public VBox editVboxForm;

    // BID VARIABLES
    public TextField BidAmountField;
    public ComboBox<String> BidBidderField;
    public Button BidAddButton;
    public VBox placeBidForm;
    public VBox BidDeleteForm;
    public Button withdrawBidButton;
    
    // EDITING BID VARIABLES
    public TextField editBidAmountField;
    public ComboBox<String> editBidBidderField;
    public Button editBidButton;


    @FXML
    public void initialize() {

        if (ALVboxForm != null) {
            hideAllForms();
            ALVboxForm.setVisible(true);
        }

        //for AL type combobox
        if (ALtypeBox != null) {
            ALtypeBox.getItems().addAll("Porcelain","Art", "Furniture", "Tech", "Literature");
        }

        //for AL edit type combobox
        if (editLotType != null) {
            editLotType.getItems().addAll("Porcelain","Art", "Furniture", "Tech", "Literature");
        }

        // Add to bidder combo box
        if (BidBidderField != null) {
            for (Bidder b : AuctionLotSystemAPI.bidderList) {
                BidBidderField.getItems().add(String.format("%04d", b.bidderIdentifier) + ": " + b.name);
            }
        }

        // Add to bidder edit combo box
        if (editBidBidderField != null) {
            for (Bidder b : AuctionLotSystemAPI.bidderList) {
                editBidBidderField.getItems().add(String.format("%04d", b.bidderIdentifier) + ": " + b.name);
            }
        }

        if (ALtreeView != null) {
            refreshTree();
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

        ALtitleField.setText(null);
        ALdescriptionField.setText(null);
        ALtypeBox.setValue(null);
        ALoriginDate.setValue(null);
        ALaskingPriceField.setText(null);
        ALimageField.setText(null);
    }

    public void addBidClick(ActionEvent actionEvent) {
        double bidAmount;
        try {
            bidAmount = Double.parseDouble(BidAmountField.getText().trim());
        } catch (NumberFormatException e) {
            System.out.println("Amount must be a number");
            return;
        }

        Bid bid = new Bid(bidAmount, LocalDateTime.now(), Integer.parseInt(BidBidderField.getValue().substring(0,4)));
        AuctionLot al = (AuctionLot) ALtreeView.getSelectionModel().getSelectedItem().getValue();

        if (al.isSold) return;

        al.addBid(bid);

        BidAmountField.setText(null);
        BidBidderField.setValue(null);

        selectItem();
        refreshTree();

    }

    // EDITING METHODS
    public void saveLotChanges(ActionEvent event) {

        //retrieves the item the user clicked
        TreeItem<?> selected = ALtreeView.getSelectionModel().getSelectedItem();

        if (selected == null || !(selected.getValue() instanceof AuctionLot)) {
            detailsArea.setText("Select an Auction Lot first");
            return;
        }

        //selectedLot refrences the existing AL
        AuctionLot selectedLot = (AuctionLot) selected.getValue();

        String newName = editLotTitle.getText();
        String newDescription = editLotDescription.getText();
        String newType = editLotType.getValue();
        LocalDate newDateOfOrigin = editLotDateOfOrigin.getValue();
        double newAskingPrice;

        try {
            newAskingPrice = Double.parseDouble(editLotAskingPrice.getText());
        } catch (NumberFormatException e) {
            detailsArea.setText("Asking price must be a number");
            return;
        }
        String newImage = editLotImage.getText();

        App.auctionLotSystemAPI.editAuctionLot(
                selectedLot,
                newName,
                newDescription,
                newType,
                newDateOfOrigin,
                newAskingPrice,
                newImage
        );

        refreshTree();
        detailsArea.setText("Auction Lot updated successfully");
    }

    public void editBidButtonClick(ActionEvent actionEvent) {
        TreeItem<?> selected = ALtreeView.getSelectionModel().getSelectedItem();
        Object obj = selected.getValue();

        if(!(obj instanceof String) || !((String) obj).contains("Bid")) {
            detailsArea.setText("Select an Bid first");
            return;
        }

        // get bid key
        String s = (String) obj;
        int key = Integer.parseInt(s.substring(4));

        // get auction lot parent
        AuctionLot a = (AuctionLot) selected.getParent().getValue();

        // get bid with hashing
        Bid bid = a.bidList.getBid(key);

        // get new fields
        double newAmount;
        try {
            newAmount = Double.parseDouble(editBidAmountField.getText());
        } catch (NumberFormatException e) {
            detailsArea.setText("Amount must be a number");
            return;
        }
        int newBidderID = Integer.parseInt(editBidBidderField.getValue().substring(0,4));

        App.auctionLotSystemAPI.editBid(bid, newAmount, newBidderID);

        refreshTree();
        detailsArea.setText("Bid updated successfully");


    }

    //SELECTING METHOD
    public void selectItem() {
        TreeItem<Object> item = ALtreeView.getSelectionModel().getSelectedItem();

        if (item == null) return;

        Object obj = item.getValue();

        hideAllForms();

        if (obj instanceof AuctionLot) {
            ALVboxForm.setVisible(false);
            bidVboxForm.setVisible(true);

            AuctionLot a = (AuctionLot) obj;

            double highestAmount = 0;
            String bidderName = "";

            for (int i = 1; i <= a.bidIDCounter-1; i++) {
                Bid bid = a.bidList.getBid(i);
                if (bid.amount > highestAmount) {
                    highestAmount = bid.amount;
                    bidderName = App.getBidderNameFromId(bid.bidderID);
                }
            }

            highestBidLabel.setText(highestAmount != 0  ? " €" + highestAmount : " No bids yet");
            saleStatusLabel.setText(a.isSold ? " SOLD" : " FOR SALE");
            highestBidderLabel.setText(" " + bidderName);

            String detailsText =  "Title: " + a.getTitle() +
                    "\nDescription: " + a.getDescription() +
                    "\nOrigin Date: " + a.getDateOfOrigin().getDayOfMonth() + "-" + a.getDateOfOrigin().getMonthValue() + "-" + a.getDateOfOrigin().getYear() +
                    "\nAsking Price: €" + a.getAskingPrice() +
                    "\nImage: " + a.getImage();

            if (a.isSold) {
                detailsText += "\n\nDate Sold: " +  a.dateTimeOfSale.getDayOfMonth() + "-" + a.dateTimeOfSale.getMonthValue() + "-" + a.dateTimeOfSale.getYear() +
                        "\nTime Sold: " + a.dateTimeOfSale.getHour() + ":" + a.dateTimeOfSale.getMinute() + ":" + a.dateTimeOfSale.getSecond() +
                        "\nFinal Price: €" + a.finalPrice;
            }

            detailsArea.setText(detailsText);

            //so that clicking a white space in the treeView does not give an error
            if (item == null) return;
        }

        else if(obj instanceof String && ((String) obj).contains("Bid")) {
            //System.out.println("BID CLICKED");
            BidDeleteForm.setVisible(true);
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

            // fill in bid edit fields
            editBidAmountField.setText(String.valueOf(bid.getAmount()));
            editBidBidderField.setValue(String.format("%04d", bid.bidderID) + ": " + App.getBidderNameFromId(bid.bidderID));


            } else {// the "Auction Lot" root node in TreeView: this is where you add a new Auction lot
                ALVboxForm.setVisible(true);
                detailsArea.setText("Select an Auction lot or Bid to view details.");
            }
    }

    //SELLING AUCTION LOT METHODS
    public void acceptHighestBid(ActionEvent actionEvent) {
        TreeItem<Object> item = ALtreeView.getSelectionModel().getSelectedItem();

        if (item == null) return;

        Object obj = item.getValue();
        AuctionLot al = (AuctionLot) obj;

        if (al.isSold || al.bidList.getBid(1) == null) return;

        al.isSold = true;
        acceptHighestBid.setDisable(al.isSold);
        placeBidForm.setDisable(al.isSold);
        al.dateTimeOfSale = LocalDateTime.now();
        al.finalPrice = Double.parseDouble(highestBidLabel.getText().substring(2));
        System.out.println(al.finalPrice);

        selectItem();

    }

    //REMOVING METHODS
    public void removeAuctionLot(ActionEvent event) {
        TreeItem<Object> selected = ALtreeView.getSelectionModel().getSelectedItem();

        if (selected == null || !(selected.getValue() instanceof AuctionLot)) {
            detailsArea.setText("Select an Auction Lot first");
            return;
        }

        AuctionLot auctionLot = (AuctionLot) selected.getValue();
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Remove " + auctionLot.title + " and all its Bids?",
                ButtonType.YES, ButtonType.NO);
        confirm.showAndWait().ifPresent(answer -> {
            if (answer == ButtonType.YES) {
                App.auctionLotSystemAPI.removeAuctionLot(auctionLot);
                refreshTree();
                hideAllForms();
                ALVboxForm.setVisible(true);
                detailsArea.setText("Auction Lot removed");
            }
        });
    }

    //once plot is selected to be removed, it returns its AuctionLot and shows Yes/No confirmation.
    public void removeBid(ActionEvent event) {
        TreeItem<Object> selected = ALtreeView.getSelectionModel().getSelectedItem();

        if (selected == null || !(selected.getValue() instanceof String)
                || !((String) selected.getValue()).startsWith("Bid ")) {
            detailsArea.setText("Select a Bid first");
            return;
        }

        //returns whats selected. E.g. "Bid 2"
        String bidText = (String) selected.getValue();
        //removes first 4 characters. E.g. "2" and converts it into an int
        int bidID = Integer.parseInt(bidText.substring(4));

        //finds which auction lot owns the Bid
        AuctionLot auctionLot = (AuctionLot) selected.getParent().getValue();
        //retrieves the Bid using hashing
        Bid bid = auctionLot.bidList.getBid(bidID);

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Remove " + bid.bidID + "?",
                ButtonType.YES, ButtonType.NO);
        confirm.showAndWait().ifPresent(answer -> {
            if (answer == ButtonType.YES) {
                boolean removed = App.auctionLotSystemAPI.removeBid(auctionLot, bid);
                refreshTree();
                hideAllForms();
                ALVboxForm.setVisible(true);
                detailsArea.setText(removed ? "Bid removed" : "Could not remove the Bid");
            }
        });
    }

    // REFRESH METHOD
    private void refreshTree() {
        if (ALtreeView == null) return;

        TreeItem<Object> root = new TreeItem<>("Auction Lots");
        root.setExpanded(true);

        for (AuctionLot currentLot : App.auctionLotSystemAPI.getAuctionLots()) {
            TreeItem<Object> AuctionLotObject = new TreeItem<>(currentLot);
            AuctionLotObject.setExpanded(true);


            for (int i = 1; i <= currentLot.bidIDCounter-1; i++) {

                Bid bid = currentLot.bidList.getBid(i);
                if (bid != null) {
                    AuctionLotObject.getChildren().add(new TreeItem<>("Bid " + i));
                }
            }
            root.getChildren().add(AuctionLotObject);

        }
        ALtreeView.setRoot(root);
    }


    // OTHER METHODS
    private void hideAllForms() {
        if (ALVboxForm != null) {
            ALVboxForm.setVisible(false);
        }

        if (bidVboxForm != null) {
            bidVboxForm.setVisible(false);
        }

        if (editVboxForm != null) {
            editVboxForm.setVisible(false);
        }

        if (BidDeleteForm != null) {
            BidDeleteForm.setVisible(false);
        }
    }

    public void ALeditView(ActionEvent event) {
        editVboxForm.setVisible(true);
        bidVboxForm.setVisible(false);

        // fill in AL edit fields
        AuctionLot al = (AuctionLot) ALtreeView.getSelectionModel().getSelectedItem().getValue();

        editLotTitle.setText(al.title);
        editLotDescription.setText(al.description);
        editLotType.setValue(al.type);
        editLotDateOfOrigin.setValue(al.dateOfOrigin);
        editLotAskingPrice.setText(String.valueOf(al.askingPrice));
        editLotImage.setText(al.image);

    }

    public void editGoBackButtonClick(ActionEvent event) {
        bidVboxForm.setVisible(true);
        editVboxForm.setVisible(false);
    }

    public void backButtonClick()  throws IOException {
        App.setRoot("homepage");
    }
}
