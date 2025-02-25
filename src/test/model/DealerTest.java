package model;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class DealerTest {
    private Dealer testDealer;
    private Shoe testShoe;

    @BeforeEach
    void runBefore() {
        testShoe = new Shoe(4);
        testDealer = new Dealer(testShoe);
    }
}
