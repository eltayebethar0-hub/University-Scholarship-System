package models;

public class NeedBasedScholarship extends Scholarship {
    private double maxIncome;

    public NeedBasedScholarship(String name, double amount, int maxRecipients, double maxIncome) {
        super(name, amount, maxRecipients);
        this.maxIncome = maxIncome;
    }

    public double getMaxIncome() { return maxIncome; }
    public void setMaxIncome(double maxIncome) { this.maxIncome = maxIncome; }

    @Override
    public boolean isApplicantEligible(Applicant applicant) {
        return applicant.getFamilyIncome() <= maxIncome;
    }

    @Override
    public String toString() {
        return "Need-Based: " + getScholarshipName() + " | RM " + getAmount() + " | Max Income: RM " + maxIncome;
    }
}