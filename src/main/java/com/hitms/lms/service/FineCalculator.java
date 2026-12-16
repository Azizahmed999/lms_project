package com.hitms.lms.service;

/**
 * Lab 11 - Refactoring and Code Optimization.
 *
 * <p>The original calculateFine method had two code smells: magic numbers
 * (5, 0.5 and 20 with no explanation) and three mixed responsibilities
 * (grace-period check, fine computation and cap) in one block. This
 * refactored version replaces the literals with named constants and
 * extracts the grace-period and cap logic into their own private
 * methods. Behaviour is unchanged, which the JUnit tests verify.
 */
public class FineCalculator {

    /** Days after the due date before any fine is charged. */
    private static final int GRACE_PERIOD_DAYS = 5;

    /** Fine charged for each chargeable overdue day, in rupees. */
    private static final double FINE_PER_DAY = 0.5;

    /** Upper limit on the total fine, in rupees. */
    private static final double MAX_FINE = 20.0;

    /**
     * Calculates the fine for an overdue library item.
     *
     * @param daysOverdue how many days past the due date the item is
     * @return the fine to charge, never more than {@code MAX_FINE}
     */
    public double calculateFine(int daysOverdue) {
        int chargeableDays = chargeableDays(daysOverdue);
        double fine = chargeableDays * FINE_PER_DAY;
        return capFine(fine);
    }

    private int chargeableDays(int daysOverdue) {
        return Math.max(0, daysOverdue - GRACE_PERIOD_DAYS);
    }

    private double capFine(double fine) {
        return Math.min(fine, MAX_FINE);
    }
}