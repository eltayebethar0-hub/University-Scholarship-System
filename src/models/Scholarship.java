package models;

public abstract class Scholarship {
    private String scholarshipName;
    private double amount;
    private int maxRecipients;
    private int awardedCount;

    public Scholarship(String scholarshipName, double amount, int maxRecipients) {
        this.scholarshipName = scholarshipName;
        this.amount = amount;
        this.maxRecipients = maxRecipients;
        this.awardedCount = 0;
    }

    public String getScholarshipName() { return scholarshipName; }
    public double getAmount() { return amount; }
    public int getMaxRecipients() { return maxRecipients; }
    public int getAwardedCount() { return awardedCount; }

    public boolean canAwardMore() {
        return awardedCount < maxRecipients;
    }

    public int getAvailableSlots() {
        return maxRecipients - awardedCount;
    }

    public void awardScholarship() {
        if (canAwardMore()) {
            awardedCount++;
        }
    }

    public abstract boolean isApplicantEligible(Applicant applicant);
}