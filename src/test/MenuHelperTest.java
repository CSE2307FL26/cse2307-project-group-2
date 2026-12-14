package test;

import main.MenuHelper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Scanner;

import org.junit.jupiter.api.Test;

public class MenuHelperTest {

    @Test
    public void testGetUserSelectionSkipsInvalidInput() {
        MenuHelper helper = new MenuHelper(new Scanner("abc 7 2"));
        assertEquals(2, helper.getUserSelection(5));
    }

    @Test
    public void testReadAmountSkipsNegativeAndInvalidInput() {
        MenuHelper helper = new MenuHelper(new Scanner("abc -5 12.5"));
        assertEquals(12.5, helper.readAmount("Amount: "), 0.01);
    }

    @Test
    public void testReadWord() {
        MenuHelper helper = new MenuHelper(new Scanner("lucas password"));
        assertEquals("lucas", helper.readWord("Username: "));
        assertEquals("password", helper.readWord("Password: "));
    }

    @Test
    public void testReadLineKeepsSpacesAfterMenuSelection() {
        MenuHelper helper = new MenuHelper(new Scanner("9\nRainy Day Fund\n"));
        assertEquals(9, helper.getUserSelection(12));
        assertEquals("Rainy Day Fund", helper.readLine("Name: "));
    }
}
