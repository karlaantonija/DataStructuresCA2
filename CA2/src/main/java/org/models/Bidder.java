package org.models;

public class Bidder {
    public String name;
    public String address;
    public String telephone;
    public String email;

    public int bidderIdentifier;



    public Bidder(String name, String address, String telephone, String email) {
        this.name = name;
        this.address = address;
        this.telephone = telephone;
        this.email = email;
    }

    //GETTERS AND SETTERS
    public void setBidderIdentifier(int bidderIdentifier) {
        this.bidderIdentifier = bidderIdentifier;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //displays the name in the treeview
    @Override
    public String toString() {
        return name;
    }
}
