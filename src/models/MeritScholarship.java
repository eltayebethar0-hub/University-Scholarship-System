package models;

public class MeritScholarship extends Scholarship {
    private double minCGPA;

    public MeritScholarship(String name, double amount, int maxRecipients, double minCGPA) {
        super(name, amount, maxRecipients);
        this.minCGPA = minCGPA;
    }

    public double getMinCGPA() { return minCGPA; }
    public void setMinCGPA(double minCGPA) { this.minCGPA = minCGPA; }

    @Override
    public boolean isApplicantEligible(Applicant applicant) {
        return applicant.getCgpa() >= minCGPA;
    }

    @Override
    public String toString() {
        return "Merit: " + getScholarshipName() + " | RM " + getAmount() + " | Min CGPA: " + minCGPA;
    }
}