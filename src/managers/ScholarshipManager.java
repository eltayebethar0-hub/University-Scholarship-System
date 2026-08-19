package managers;

import models.*;
import java.util.*;

public class ScholarshipManager {
    private ArrayList<Applicant> applicants;
    private ArrayList<Scholarship> scholarships;
    private HashMap<Applicant, Scholarship> awardedScholarships;

    public ScholarshipManager() {
        applicants = new ArrayList<>();
        scholarships = new ArrayList<>();
        awardedScholarships = new HashMap<>();
    }

    public void addApplicant(Applicant applicant) {
        applicants.add(applicant);
        System.out.println("✅ Applicant added: " + applicant.getName());
    }

    public void addScholarship(Scholarship scholarship) {
        scholarships.add(scholarship);
        System.out.println("✅ Scholarship added: " + scholarship.getScholarshipName());
    }

    public void processApplications() {
        System.out.println("\n===== PROCESSING APPLICATIONS =====");
        System.out.println("Total Applicants: " + applicants.size());
        System.out.println("Total Scholarships: " + scholarships.size() + "\n");

        awardedScholarships.clear();

        for (Applicant applicant : applicants) {
            System.out.println("Checking: " + applicant.getName() + " (CGPA: " + applicant.getCgpa() + ")");
            boolean awarded = false;

            for (Scholarship scholarship : scholarships) {
                if (!scholarship.canAwardMore()) continue;

                if (scholarship.isApplicantEligible(applicant)) {
                    awardedScholarships.put(applicant, scholarship);
                    scholarship.awardScholarship();
                    System.out.println("   ✓ " + scholarship.getScholarshipName() + ": ELIGIBLE ✅");
                    awarded = true;
                    break;
                } else {
                    System.out.println("   ✗ " + scholarship.getScholarshipName() + ": NOT ELIGIBLE");
                }
            }

            if (!awarded) {
                System.out.println("   ❌ No scholarship awarded");
            }
            System.out.println();
        }
    }

    public void displayResults() {
        System.out.println("\n===== AWARD RESULTS =====");
        if (awardedScholarships.isEmpty()) {
            System.out.println("No scholarships awarded yet.");
            return;
        }

        for (Map.Entry<Applicant, Scholarship> entry : awardedScholarships.entrySet()) {
            Applicant applicant = entry.getKey();
            Scholarship scholarship = entry.getValue();
            System.out.println("🏆 " + applicant.getName() + " → " + scholarship.getScholarshipName() + " (RM " + scholarship.getAmount() + ")");
        }

        System.out.println("\n📊 Total Awards: " + awardedScholarships.size());
        if (applicants.size() > 0) {
            System.out.println("📊 Success Rate: " + (awardedScholarships.size() * 100 / applicants.size()) + "%");
        }
    }

    public ArrayList<Applicant> getApplicants() { return applicants; }
    public ArrayList<Scholarship> getScholarships() { return scholarships; }
    public HashMap<Applicant, Scholarship> getAwardedScholarships() { return awardedScholarships; }
}