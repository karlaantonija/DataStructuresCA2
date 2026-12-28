package org.controllers;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.example.App;
import org.models.AuctionLot;
import org.utils.MyLinkedList;
import org.utils.MySearch;
import org.utils.MySort;

import java.io.IOException;
import java.util.Objects;

import static org.utils.MySort.printlist;

public class SearchAuctionController {
    public TextField searchName;
    public ComboBox<String> searchType;
    public DatePicker searchYear;
    public TextField searchMaxPrice;
    
    public ComboBox<String> sortOptions;
    public ToggleButton ascendingButton;

    public Button searchButton;
    
    public TextArea searchDetailsArea;
    public TreeView<AuctionLot> treeView;

    public Button clearTypeButton;
    public Button clearSortButton;
    public Button clearDateButton;
    public Button clearPriceButton;

    public Button backButton;


    MyLinkedList<AuctionLot> searchResults;

    public void initialize() {
        searchType.getItems().addAll("Porcelain","Art", "Furniture", "Tech", "Literature");

        sortOptions.getItems().addAll("Name", "Type", "Year of Origin", "Price");

    }

    public void searchButtonClick(ActionEvent actionEvent) {
        AuctionLot ALtoSearchFor = new AuctionLot(searchName.getText(), "", searchType.getValue(), searchYear.getValue(), !Objects.equals(searchMaxPrice.getText(), "") ? Double.parseDouble(searchMaxPrice.getText()) : 0,"");

        // clear list view and details area
        searchDetailsArea.setText("");

        // create empty list for search results / reset previous search results list
        searchResults = new MyLinkedList<>();

        // search partially by name and max price
        if (!searchName.getText().isEmpty() || !searchMaxPrice.getText().isEmpty()) {
            for (AuctionLot au : AuctionLotSystemAPI.auctionLotList) {
                if ( (au.title.toLowerCase().contains(searchName.getText().toLowerCase())) &&
                        (searchMaxPrice.getText().isEmpty() || au.askingPrice <= Double.parseDouble(searchMaxPrice.getText())) ) {
                    searchResults.add(au);
                }
            }
//            System.out.println("\nfound by name:");
//            printlist(searchResults.first);
        } else {
            searchResults = AuctionLotSystemAPI.auctionLotList;
        }

        // search by type
        if (searchType.getValue() != null) {
            // sort list by type for binary search
            searchResults.first = MySort.insertionSort(searchResults.first, (a, b) -> a.type.compareTo(b.type));

            searchResults = MySearch.searchForList(searchResults.first, ALtoSearchFor, (a, b) -> a.type.compareTo(b.type));
//            System.out.println("\nfound by type:");
//            printlist(searchResults.first);
        }

        // search by year
        if (searchYear.getValue() != null) {
            // sort list by year for binary search
            searchResults.first = MySort.insertionSort(searchResults.first, (a, b) -> a.dateOfOrigin.compareTo(b.dateOfOrigin));

            searchResults = MySearch.searchForList(searchResults.first, ALtoSearchFor, (a, b) -> Integer.compare(a.dateOfOrigin.getYear(), b.dateOfOrigin.getYear()));
//            System.out.println("\nfound by year:");
//            printlist(searchResults.first);
        }

        // Stop if search results are empty
        if (searchResults == null) {
            System.out.println("No matching items found");
            searchDetailsArea.setText("No matching items found");
            return;
        }

        System.out.println("\nfound items:");
        printlist(searchResults.first);

        sortList();

    }

    public void sortList() {
        // sorting
        if (sortOptions.getValue() != null) {
            switch(sortOptions.getValue()) {
                case "Name":
                    System.out.println("\nSorting by Name");
                    if (!ascendingButton.isSelected())
                        searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  a.title.compareTo(b.title));
                    else
                        searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  b.title.compareTo(a.title));
                    break;
                case "Type":
                    System.out.println("\nSorting by Type");
                    if (!ascendingButton.isSelected())
                        searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  a.type.compareTo(b.type));
                    else
                        searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  b.type.compareTo(a.type));
                    break;
                case "Year of Origin":
                    System.out.println("\nSorting by Year");
                    if (!ascendingButton.isSelected())
                        searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  a.dateOfOrigin.compareTo(b.dateOfOrigin));
                    else
                        searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  b.dateOfOrigin.compareTo(a.dateOfOrigin));
                    break;
                case "Price":
                    System.out.println("\nSorting by Price");
                    if (!ascendingButton.isSelected())
                        searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  Double.compare(a.askingPrice, b.askingPrice));
                    else
                        searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  Double.compare(b.askingPrice, a.askingPrice));
                    break;
            }
        } else {
            System.out.println("\nSorting by Default");
            if (!ascendingButton.isSelected())
                searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  a.title.compareTo(b.title));
            else
                searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  b.title.compareTo(a.title));
        }

        // display found items in list view
        TreeItem<AuctionLot> rootItem = new TreeItem<>();
        for (AuctionLot au : searchResults) {
            TreeItem<AuctionLot> newAL = new TreeItem<> (au);
            rootItem.getChildren().add(newAL);
        }

        treeView.setShowRoot(false);
        treeView.setRoot(rootItem);
    }


    public void selectItem() {
        AuctionLot selectedLot = treeView.getSelectionModel().getSelectedItem().getValue();

        searchDetailsArea.setText(
                "Title: " + selectedLot.getTitle() +
                        "\nDescription: " + selectedLot.getDescription() +
                        "\nOrigin Date: " + selectedLot.getDateOfOrigin() +
                        "\nAsking Price: " + selectedLot.getAskingPrice() +
                        "\nImage: " + selectedLot.getImage()
        );
    }

    public void backButtonClick(ActionEvent actionEvent) throws IOException {
        App.setRoot("homepage");
    }


    // CLEAR METHODS
    public void clearTypeButtonClick(ActionEvent actionEvent) {
        searchType.setValue(null);
    }

    public void clearSortButtonClick(ActionEvent actionEvent) {
        sortOptions.setValue(null);
        ascendingButton.setSelected(false);
        ascendingButton.setText("Asc ↑");
    }

    public void clearDateButtonClick(ActionEvent actionEvent) {
        searchYear.setValue(null);
    }

    public void clearPriceButtonClick(ActionEvent actionEvent) {
        searchMaxPrice.setText(null);
    }

    // OTHER METHODS
    public void ascendingButtonClick(ActionEvent actionEvent) {
        if (ascendingButton.isSelected()) {
            ascendingButton.setText("Des ↓");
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
