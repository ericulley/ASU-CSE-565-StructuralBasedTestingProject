package edu.asu.cse565;

import edu.asu.cse565.VendingMachine;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VendingMachineTest {
    
    @Test
    void candyWithThirtyCents() {
        // Candy costs 20 cents
        assertEquals(
            "Item dispensed and change of 10 returned",
            VendingMachine.dispenseItem(30, "candy"));
    }

    @Test
    void cokeWithTwentyFiveCents() {
        // Coke costs 25 cents
        assertEquals(
            "Item dispensed.",
            VendingMachine.dispenseItem(25, "coke"));
    }

    @Test
    void coffeeWithFortyCents() {
        // Coffee costs 45 cents
        assertEquals(
            "Item not dispensed, missing 5 cents. Can purchase candy or coke.",
            VendingMachine.dispenseItem(40, "coffee"));
    }

    @Test
    void coffeeWithTwentyFourCents() {
        assertEquals(
            "Item not dispensed, missing 21 cents. Can purchase candy.",
            VendingMachine.dispenseItem(24, "coffee"));
    }

    @Test
    void coffeeWithNineteenCents() {
        assertEquals(
            "Item not dispensed, missing 26 cents. Cannot purchase item.",
            VendingMachine.dispenseItem(19, "coffee"));
    }
    
}
