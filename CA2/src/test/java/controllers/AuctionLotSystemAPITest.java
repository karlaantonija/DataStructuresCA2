package controllers;

import org.controllers.AuctionLotSystemAPI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.models.AuctionLot;
import org.models.Bid;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class AuctionLotSystemAPITest {

    private AuctionLotSystemAPI system;

    @BeforeEach
    void setUp() {
        system = new AuctionLotSystemAPI();      // a fresh, empty system for every test
    }

    //tests that withdraw bid actually removes the bid from the auction lot's linked list
    @Test
    void withdrawBidRemoved() {
        //creates an AL
        AuctionLot lot = new AuctionLot("Karla's Vase", "flower/animal designs", "Porcelain" ,LocalDate.of(2007,10,6), 10, "url link");
        //creates a Bid
        Bid b = new Bid(150, LocalDateTime.now(), 1);
        //adds the bid to the hash table
        lot.getBids().add(b);

        //tests if the bid is removed
        assertTrue(system.removeBid(lot, b));
        assertNull(lot.getBids().getBid(b.bidID)); //checks that the bid no longer exists by looking at the hash table and the bid ID
    }
}
