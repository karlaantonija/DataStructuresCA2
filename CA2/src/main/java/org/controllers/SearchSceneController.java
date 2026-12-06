package org.controllers;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.example.App;

import java.awt.*;
import java.io.IOException;

public class SearchSceneController {


    //AUCTION LOT SEARCH SCENE
    public TextField ALsearchBar;
    public ComboBox<String> ALsearchType;
    public ComboBox ALsearchYear;
    public ComboBox ALsortOptions;
    public ListView ALsearchListView;
    public TextArea ALsearchDetailsArea;
    public Button ALsearchBackButton;

    //BIDDER SEARCH SCENE
    public TextField BiddersearchBar;
    public ComboBox<String> BiddersearchType;
    public ComboBox BiddersearchYear;
    public ComboBox BiddersortOptions;
    public ListView BiddersearchListView;
    public TextArea BiddersearchDetailsArea;
    public Button BiddersearchBackButton;

    public void backButtonClick(ActionEvent actionEvent) throws IOException {
        App.setRoot("homepage");
    }
}
