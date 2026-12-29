package org.controllers;

import org.models.AuctionLot;
import org.models.Bid;
import org.models.Bidder;
import org.utils.MyLinkedList;

import java.time.LocalDate;

public class AuctionLotSystemAPI {

    public static MyLinkedList<AuctionLot> auctionLotList = new MyLinkedList<>();
    public static MyLinkedList<Bidder> bidderList = new MyLinkedList<>();

    //auction lot identifier needed for hashing
    private int nextAuctionLotId = 1;
    private int nextBidderId = 1;

    public MyLinkedList<AuctionLot> getAuctionLots()    { return auctionLotList; }
    public MyLinkedList<Bidder> getBidders()     { return bidderList; }

    //ADDING METHODS
    public void addAuctionLot(AuctionLot a) {
        a.setAuctionLotIdentifier(nextAuctionLotId++);
        auctionLotList.add(a);
    }

    public void addBidder(Bidder b) {
        b.setBidderIdentifier(nextBidderId++);
        bidderList.add(b);
    }

    //REMOVING METHODS
    public boolean removeAuctionLot(AuctionLot auctionLot) {
        return auctionLotList.removeNode(auctionLot);
    }

    public boolean removeBid(AuctionLot auctionLot, Bid bid) {
        return auctionLot.getBids().remove(bid);
    }

    //EDITING METHODS
    //modifies the same AL without replacing it, ensuring that Bids are left untouched
    public void editAuctionLot(AuctionLot lot, String title, String description, String type,
                               LocalDate dateOfOrigin, double askingPrice, String image) {

        lot.setTitle(title);
        lot.setDescription(description);
        lot.setType(type);
        lot.setDateOfOrigin(dateOfOrigin);
        lot.setAskingPrice(askingPrice);
        lot.setImage(image);
    }

    public void editBid(Bid bid, double amount, int bidderID) {
        bid.setAmount(amount);
        bid.setBidderID(bidderID);
    }
}