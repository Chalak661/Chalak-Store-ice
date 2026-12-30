
package com.chalak.store;

import org.junit.Test;

import static org.junit.Assert.*;

public class StoreValidationTest {

    @Test
    public void emptyNameIsInvalid() {
        assertFalse(StoreValidation.isValidName(""));
    }

    @Test
    public void shortNameIsInvalid() {
        assertFalse(StoreValidation.isValidName("A"));
    }

    @Test
    public void validNameIsAccepted() {
        assertTrue(StoreValidation.isValidName("Milk"));
    }

    @Test
    public void validPriceIsAccepted() {
        assertTrue(StoreValidation.isValidPrice("1500"));
    }

    @Test
    public void zeroPriceIsInvalid() {
        assertFalse(StoreValidation.isValidPrice("0"));
    }

    @Test
    public void negativePriceIsInvalid() {
        assertFalse(StoreValidation.isValidPrice("-100"));
    }

    @Test
    public void validQuantityIsAccepted() {
        assertTrue(StoreValidation.isValidQuantity("25"));
    }

    @Test
    public void negativeQuantityIsInvalid() {
        assertFalse(StoreValidation.isValidQuantity("-5"));
    }

    @Test
    public void validPhoneIsAccepted() {
        assertTrue(StoreValidation.isValidPhone("07501234567"));
    }

    @Test
    public void invalidPhoneIsRejected() {
        assertFalse(StoreValidation.isValidPhone("123"));
    }

    @Test
    public void zeroAmountIsAccepted() {
        assertTrue(StoreValidation.isValidAmount(0));
    }

    @Test
    public void negativeAmountIsRejected() {
        assertFalse(StoreValidation.isValidAmount(-100));
    }
}
