package org.utils;

import org.models.Bid;

import java.time.LocalDateTime;
import java.util.Iterator;

import static java.lang.Math.floor;

// Linear Probing Technique
public class MyHashTable implements Iterable {
   // create hash table
   Pair[] hashTable;

   // constructor
   public MyHashTable(int size) { hashTable = new Pair[size]; }

   // hash function
   public int hash(int key) {
      return (int) floor(hashTable.length * (key * 0.697 % 1));
   }

   public void add(Bid bid) {
      int loc = hash(bid.bidID);

      while(hashTable[loc] != null) {
         System.out.println("Location "+loc+" is full. Probing ahead...");
         loc = (loc+1) % hashTable.length;
      }
      System.out.println("Storing "+bid.bidID+" in location "+loc);
      hashTable[loc] = new Pair(bid.bidID, bid);
   }

   public void displayHashTable(){
      System.out.println("\nHash Table (with Linear Probing)\n==================");
      for(int i=0;i<hashTable.length;i++)
         System.out.println(i+". "+hashTable[i]);
   }

   public static void main(String[] args){
      MyHashTable x=new MyHashTable(100);

      Bid bid1 = new Bid(150, LocalDateTime.now(), 1);
      bid1.bidID = 1;

      Bid bid2 = new Bid(150, LocalDateTime.now(), 1);
      bid2.bidID = 2;

      Bid bid3 = new Bid(150, LocalDateTime.now(), 1);
      bid3.bidID = 3;

      Bid bid4 = new Bid(150, LocalDateTime.now(), 1);
      bid4.bidID = 4;

      x.add(bid1);
      x.add(bid2);
      x.add(bid3);
      x.add(bid4);

      x.displayHashTable();

   }

   @Override
   public MyIterator<Pair> iterator() {
      return  new MyIterator<>(new Node<>(hashTable[0]));
   }

   public Bid getBid(int key) {
      int index = hash(key);

      Pair current = hashTable[index];

      while (current != null) {
         if (current.key == key) {
            return current.value;
         }
         current = current.next;
      }
      // key not found
      return null;
   }

   public Pair[] getList() {
      return hashTable;
   }

   public boolean remove(Bid bid) {

      //loops through the hashTable and checks whether the position contains a bid
      for (int i = 0; i < hashTable.length; i++) {
         if (hashTable[i] != null && hashTable[i].key == bid.bidID) { //compares its ID with the bid we want to remove
            hashTable[i] = null; //sets position to null
            return true; //returns true if removed
         }
      }
      return false;
   }
}
