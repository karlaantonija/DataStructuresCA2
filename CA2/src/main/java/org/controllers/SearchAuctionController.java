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

import java.awt.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Objects;

import static java.lang.Double.compare;
import static org.utils.MySort.printlist;

public class SearchAuctionController {
    public TextField searchName;
    public ComboBox<String> searchType;
    public DatePicker searchYear;
    public TextField searchMaxPrice;
    
    public ComboBox<String> sortOptions;
    
    public Button searchButton;
    
    public Button backButton;
    
    public TextArea searchDetailsArea;
    public ListView<AuctionLot> searchListView;

    public Button clearTypeButton;
    public Button clearSortButton;

    MyLinkedList<AuctionLot> searchResults;

    public void initialize() {
        searchType.getItems().addAll("Porcelain","Art", "Furniture", "Tech", "Literature");

        sortOptions.getItems().addAll("Name", "Type", "Year of Origin", "Price");

    }

    public void searchButtonClick(ActionEvent actionEvent) {
        AuctionLot ALtoSearchFor = new AuctionLot(searchName.getText(), "", searchType.getValue(), searchYear.getValue(), !Objects.equals(searchMaxPrice.getText(), "") ? Double.parseDouble(searchMaxPrice.getText()) : 0,"");

        // clear list view and details area
        searchListView.getItems().clear();
        searchDetailsArea.setText("");

        // create empty list for search results / reset previous search results list
        searchResults = new MyLinkedList<>();

        // search partially by name
        if (!searchName.getText().isEmpty()) {
            for (AuctionLot au : AuctionLotSystemAPI.auctionLotList) {
                if (au.title.toLowerCase().contains(searchName.getText().toLowerCase())) {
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

        // search by price
        if (!Objects.equals(searchMaxPrice.getText(), "")) {
            searchResults.first = MySort.insertionSort(searchResults.first, (a, b) -> Double.compare(a.askingPrice, b.askingPrice));

            searchResults = MySearch.searchForList(searchResults.first, ALtoSearchFor, (a, b) -> Double.compare(a.askingPrice, b.askingPrice));
//            System.out.println("\nfound by price:");
//            printlist(searchResults.first);
        }

        // Stop if search results are empty
        if (searchResults == null) {
            System.out.println("No matching items found");
            searchDetailsArea.setText("No matching items found");
            return;
        }

        // sorting
        if (sortOptions.getValue() != null) {
            switch(sortOptions.getValue()) {
                case "Name":
                    System.out.println("\nSorting by Name");
                    searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  a.title.compareTo(b.title));
                    break;
                case "Type":
                    System.out.println("\nSorting by Type");
                    searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  a.type.compareTo(b.type));
                    break;
                case "Year of Origin":
                    System.out.println("\nSorting by Year");
                    searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  a.dateOfOrigin.compareTo(b.dateOfOrigin));
                    break;
                case "Price":
                    System.out.println("\nSorting by Price");
                    searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  Double.compare(a.askingPrice, b.askingPrice));
                    break;
            }
        } else {
            System.out.println("\nSorting by Default");
            searchResults.first = MySort.insertionSort(searchResults.first, (a, b) ->  a.title.compareTo(b.title));
        }

        System.out.println("\nfound items:");
        printlist(searchResults.first);


        // display found items in list view
        for (AuctionLot au : searchResults) {
            searchListView.getItems().add(au);
        }

    }

    public void selectItem() {
        AuctionLot selectedLot = searchListView.getSelectionModel().getSelectedItem();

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

    public void clearTypeButtonClick(ActionEvent actionEvent) {
        searchType.setValue(null);
    }

    public void clearSortButtonClick(ActionEvent actionEvent) {
        sortOptions.setValue(null);
    }
}
