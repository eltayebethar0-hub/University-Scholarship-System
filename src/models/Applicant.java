package models;

import java.util.ArrayList;

public class Applicant extends Person {
    private double cgpa;
    private double familyIncome;
    private ArrayList<String> extracurricularActivities;

    public Applicant(String name, String id, String email, double cgpa, double familyIncome) {
        super(name, id, email);
        this.cgpa = cgpa;
        this.familyIncome = familyIncome;
        this.extracurricularActivities = new ArrayList<>();
    }

    public double getCgpa() { return cgpa; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }
    public double getFamilyIncome() { return familyIncome; }
    public void setFamilyIncome(double familyIncome) { this.familyIncome = familyIncome; }
    public ArrayList<String> getActivities() { return extracurricularActivities; }
    public void addActivity(String activity) { extracurricularActivities.add(activity); }

    public double calculateEligibilityScore() {
        return (cgpa * 10) + (extracurricularActivities.size() * 2);
    }

    public boolean isEligible() {
        return cgpa >= 2.0;
    }

    @Override
    public void displayInfo() {
        System.out.println("Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("CGPA: " + cgpa);
        System.out.println("Income: RM " + familyIncome);
        System.out.println("Activities: " + extracurricularActivities);
    }
}