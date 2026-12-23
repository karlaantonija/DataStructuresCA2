package org.controllers;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.example.App;
import org.models.AuctionLot;
import org.models.Bidder;
import org.utils.MyLinkedList;
import org.utils.MySearch;
import org.utils.MySort;

import java.io.IOException;
import java.util.Objects;

import static org.utils.MySort.printBidderlist;
import static org.utils.MySort.printlist;

public class SearchBidderController {
    public TextField searchName;
    public TextField searchAddress;

    public ComboBox<String> sortOptions;
    public ToggleButton ascendingButton;

    public Button searchButton;


    public TextArea searchDetailsArea;
    public ListView<AuctionLot> searchListView;
    public TreeView<Bidder> BidderSearchTreeView;

    public Button clearAllButton;
    public Button backButton;


    MyLinkedList<Bidder> searchResults;

    public void initialize() {
        sortOptions.getItems().addAll("Name", "Address");
    }

    public void searchButtonClick(ActionEvent actionEvent) {

        // clear list view and details area
        //searchListView.getItems().clear();
        searchDetailsArea.setText("");

        // create empty list for search results / reset previous search results list
        searchResults = new MyLinkedList<>();

        // search partially by name
        if (!searchName.getText().isEmpty() || !searchAddress.getText().isEmpty()) {
            for (Bidder bi : AuctionLotSystemAPI.bidderList) {
                if ( (bi.name.toLowerCase().contains(searchName.getText().toLowerCase())) &&
                        (searchAddress.getText().isEmpty() || bi.address.toLowerCase().contains(searchAddress.getText().toLowerCase()))) {
                    searchResults.add(bi);
                }
            }
        } else {
            searchResults = AuctionLotSystemAPI.bidderList;
        }

        // Stop if search results are empty
        if (searchResults.first == null) {
            BidderSearchTreeView.setRoot(null);
            searchDetailsArea.setText("No matching Bidder found");
            return;
        }

        System.out.println("\nfound bidders:");
        printBidderlist(searchResults.first);

        sortList();

    }

    public void sortList() {
        // sorting
        if (sortOptions.getValue() != null) {
            switch(sortOptions.getValue()) {
                case "Name":
                    System.out.println("\nSorting by Name");
                    if (!ascendingButton.isSelected())
                        searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  a.name.compareTo(b.name));
                    else
                        searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  b.name.compareTo(a.name));
                    break;
                case "Address":
                    System.out.println("\nSorting by Address");
                    if (!ascendingButton.isSelected())
                        searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  a.address.compareTo(b.address));
                    else
                        searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  b.address.compareTo(a.address));
                    break;
            }
        } else {
            System.out.println("\nSorting by Default");
            if (!ascendingButton.isSelected())
                searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  a.name.compareTo(b.name));
            else
                searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  b.name.compareTo(a.name));
        }

        // display found items in list view
        TreeItem<Bidder> rootItem = new TreeItem<>();
        for (Bidder bi : searchResults) {
            TreeItem<Bidder> newBidder = new TreeItem<> (bi);
            rootItem.getChildren().add(newBidder);
        }

        BidderSearchTreeView.setShowRoot(false);
        BidderSearchTreeView.setRoot(rootItem);
    }


    public void selectItem() {
        Bidder selectedBidder = BidderSearchTreeView.getSelectionModel().getSelectedItem().getValue();

        searchDetailsArea.setText(
                "Name: " + selectedBidder.getName() +
                        "\nAddress: " + selectedBidder.getAddress() +
                        "\nTelephone Number: " + selectedBidder.getTelephone() +
                        "\nEmail: " + selectedBidder.getEmail()
        );
    }


    public void backButtonClick(ActionEvent actionEvent) throws IOException {
        App.setRoot("homepage");
    }


    public void clearAllButtonClick(ActionEvent actionEvent) {
        searchName.clear();
        searchAddress.clear();
        sortOptions.setValue(null);
        ascendingButton.setSelected(false);
        ascendingButton.setText("Ascending");
        BidderSearchTreeView.setRoot(null);
        searchDetailsArea.clear();
        searchResults = new MyLinkedList<>();
    }


    public void ascendingButtonClick(ActionEvent actionEvent) {
        if (ascendingButton.isSelected()) {
            ascendingButton.setText("Desc ↓");
        } else {
            ascendingButton.setText("Asc ↑");
        }

        if (searchResults != null) {
            sortList();
        }
    }

    public void sortChanged(ActionEvent contextMenuEvent) {
        if (searchResults != null) {
            sortList();
        }
    }
}

