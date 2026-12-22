package org.utils;

import org.models.Bid;

public class Pair {
    int key;
    Bid value;
    Pair next;

    Pair(int key, Bid value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }

}
