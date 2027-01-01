package org.controllers;

import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import org.models.AuctionLot;
import org.models.Bid;
import org.models.Bidder;
import org.utils.MyIterator;
import org.utils.MyLinkedList;
import org.utils.Node;
import org.utils.Pair;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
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

    // PERSISTENCE
    public void loadAll() throws Exception {
        Class<?>[] classes = new Class[] {AuctionLot.class , Node.class, Bid.class, Bidder.class, MyLinkedList.class, MyIterator.class, Pair.class};

        XStream xstream = new XStream(new DomDriver());
        xstream.allowTypes(classes);

        ObjectInputStream is1 = xstream.createObjectInputStream(new FileReader("auctionLots.xml"));
        auctionLotList = (MyLinkedList<AuctionLot>) is1.readObject();
        is1.close();

        ObjectInputStream is2 = xstream.createObjectInputStream(new FileReader("bidders.xml"));
        bidderList = (MyLinkedList<Bidder>) is2.readObject();
        is2.close();
    }

    public void saveAll() throws Exception {
        XStream xstream = new XStream(new DomDriver());

        ObjectOutputStream out1 = xstream.createObjectOutputStream(new FileWriter("auctionLots.xml"));
        out1.writeObject(auctionLotList);
        out1.close();

        ObjectOutputStream out2 = xstream.createObjectOutputStream(new FileWriter("bidders.xml"));
        out2.writeObject(bidderList);
        out2.close();
    }




}