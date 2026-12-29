package org.models;

import org.utils.MyHashTable;
import org.utils.MyLinkedList;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class AuctionLot {
    public String title;
    public String description;
    public String type;
    public LocalDate dateOfOrigin;
    public double askingPrice;
    public String image;

    public Boolean isSold;

    public LocalDateTime dateTimeOfSale;
    public double finalPrice;

    //auction lot identifier needed for hashing
    public int auctionLotIdentifier;
    public int bidIDCounter = 1;

    public MyHashTable bidList;

    public AuctionLot(String title, String description, String type, LocalDate dateOfOrigin, double askingPrice, String image) {
        this.title = title;
        this.description = description;
        this.type = type;
        this.dateOfOrigin = dateOfOrigin;
        this.askingPrice = askingPrice;
        this.image = image;
        this.isSold = false;

        bidList = new MyHashTable(100);
    }


    //GETTERS
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getType() {
        return type;
    }

    public LocalDate getDateOfOrigin() {
        return dateOfOrigin;
    }

    public double getAskingPrice() {
        return askingPrice;
    }

    public String getImage() {
        return image;
    }

    //SETTERS necessary for editing information because we don't want to affect Bids

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setDateOfOrigin(LocalDate dateOfOrigin) {
        this.dateOfOrigin = dateOfOrigin;
    }

    public void setAskingPrice(double askingPrice) {
        this.askingPrice = askingPrice;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setAuctionLotIdentifier(int auctionLotIdentifier) {
        this.auctionLotIdentifier = auctionLotIdentifier;
    }


    public MyHashTable getBids() {
        return bidList;
    }

    public void addBid(Bid bid) {
        bid.bidID = bidIDCounter;
        bidIDCounter++;
        bidList.add(bid);
    }


    //displays the title in the treeview
    @Override
    public String toString() {
        return title;
    }
}
