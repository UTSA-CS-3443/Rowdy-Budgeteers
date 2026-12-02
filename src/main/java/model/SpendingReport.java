package main.java.model;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Locale;
import java.time.format.DateTimeParseException;
public class SpendingReport {

    // Attributes from UML
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalSpending;
    private double totalIncome;

    // Constructor
    public SpendingReport(LocalDate startDate, LocalDate endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalSpending = 0.0;
        this.totalIncome = 0.0;
    }

    private boolean isWithinDateRange(Transaction transaction) {
        if (transaction == null || transaction.getDate() == null) {
            return false;
        }
        LocalDate date = transaction.getDate();
        return !date.isBefore(startDate) && !date.isAfter(endDate);
    }

    // Calculate total spending within the selected date range
    public double calculateTotal(List<Transaction> transactions) {
        totalSpending = 0.0;
        if (transactions == null) {
            return totalSpending;
        }

        for (Transaction transaction : transactions) {
            LocalDate transactionDate = transaction.getDate();

            if (transactionDate != null
                    && !transactionDate.isBefore(startDate)
                    && !transactionDate.isAfter(endDate)) {

                totalSpending += transaction.getCost();
            }
        }
        return totalSpending;

    }
    // Group spending by transaction category
    public Map<String, Double> spendingByCategory(
            List<Transaction> transactions) {

        Map<String, Double> spending = new HashMap<>();

        if (transactions == null) {
            return spending;
        }

        for (Transaction transaction : transactions) {
            LocalDate transactionDate = transaction.getDate();

            if (transactionDate != null
                    && !transactionDate.isBefore(startDate)
                    && !transactionDate.isAfter(endDate)) {

                String category = transaction.getPurchaseType();
                double cost = transaction.getCost();
                spending.put(category, spending.getOrDefault(category, 0.0) + cost);
            }
        }
        return spending;

    }

    // Generate a report for a specific budget
    public String generateMonthlyBudgetReport(
            Budget budget, List<Transaction> transactions) {
        if (budget == null) {
            return "Unable to generate report: Budget not found.";
        }
        double budgetSpending = 0.0;

        if (transactions != null) {
            for (Transaction transaction : transactions) {
                LocalDate transactionDate = transaction.getDate();

                if (transactionDate != null
                        && !transactionDate.isBefore(startDate)
                        && !transactionDate.isAfter(endDate)
                        && transaction.getPurchaseType() != null
                        && transaction.getPurchaseType()
                        .equalsIgnoreCase(budget.getBudgetType())) {
                    budgetSpending += transaction.getCost();
                }
            }
        }


        double remaining = budget.getBudgetLimit() - budgetSpending;

        String status;

        if (remaining < 0) {
            status = "Over Budget";
        } else if (remaining <= budget.getBudgetLimit() * 0.10) {
            status = "Near Budget Limit";
        } else {
            status = "On Track";
        }

        return String.format(Locale.US,
                "Budget Report: %s%n"
                        + "Date Range: %s to %s%n"
                        + "Budget Limit: $%.2f%n"
                        + "Total Spending: $%.2f%n"
                        + "Remaining: $%.2f%n"
                        + "Status: %s",
                budget.getBudgetType(),
                startDate,
                endDate,
                budget.getBudgetLimit(),
                budgetSpending,
                remaining,
                status);
    }

    // Calculate income based on a $400 weekly paycheck every Monday.
    public double calculateTotalIncome() {

        double totalIncome = 0.0;

        LocalDate payday = startDate;

        // Find the first Monday within the selected date range.
        while (payday.getDayOfWeek() !=
                java.time.DayOfWeek.MONDAY) {
            payday = payday.plusDays(1);

            if (payday.isAfter(endDate)) {
                return totalIncome;
            }
        }

        // Add $400 for every Monday in the selected period.
        while (!payday.isAfter(endDate)) {
            totalIncome += 400.00;
            payday = payday.plusWeeks(1);
        }

        return totalIncome;
    }

    // Return total spending
    public double getTotalSpending() {
        return totalSpending;
    }
}

//monthly summary and category calculations