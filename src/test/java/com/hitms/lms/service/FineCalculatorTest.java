package com.hitms.lms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Lab 11 - regression tests proving the refactored FineCalculator keeps
 * the original behaviour: no fine inside the grace period, half a rupee
 * per chargeable day, and a hard cap on the total.
 */
class FineCalculatorTest {

    private final FineCalculator calculator = new FineCalculator();

    @Test
    void noFineWithinGracePeriod() {
        assertEquals(0.0, calculator.calculateFine(5));
    }

    @Test
    void fineChargedAfterGracePeriod() {
        assertEquals(2.5, calculator.calculateFine(10));
    }

    @Test
    void fineIsCappedAtMaximum() {
        assertEquals(20.0, calculator.calculateFine(100));
    }

    @Test
    void noFineWhenReturnedEarly() {
        assertEquals(0.0, calculator.calculateFine(0));
    }
}