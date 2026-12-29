package org.models;

import java.time.LocalDateTime;

public class Bid {
    public double amount;
    public LocalDateTime dateTimeOfBid;
    public int bidderID;

    public int bidID;

    public Bid(double amount, LocalDateTime dateOfBid, int bidderID) {
        this.amount = amount;
        this.dateTimeOfBid = dateOfBid;
        this.bidderID = bidderID;
    }

    //GETTERS AND SETTERS
    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getBidderID() {
        return bidderID;
    }

    public void setBidderID(int bidderID) {
        this.bidderID = bidderID;
    }

    public LocalDateTime getDateOfBid() {
        return dateTimeOfBid;
    }

    public void setDateOfBid(LocalDateTime dateOfBid) {
        this.dateTimeOfBid = dateOfBid;
    }
}
