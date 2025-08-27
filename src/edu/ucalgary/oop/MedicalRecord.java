package edu.ucalgary.oop;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class MedicalRecord {
    private Location location;
    private String treatmentDetails;
    private String dateOfTreatment;

    public MedicalRecord(Location location, String treatmentDetails, String dateOfTreatment) {
        if (location == null || treatmentDetails == null || dateOfTreatment == null || !isValidDateFormat(dateOfTreatment)) {
            throw new IllegalArgumentException();
        }
        this.location = location;
        this.treatmentDetails = treatmentDetails;
        this.dateOfTreatment = dateOfTreatment;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public String getTreatmentDetails() {
        if (treatmentDetails == null) {
            throw new IllegalArgumentException();
        }
        return treatmentDetails;
    }

    public void setTreatmentDetails(String treatmentDetails) {
        this.treatmentDetails = treatmentDetails;
    }

    public String getDateOfTreatment() {
        return dateOfTreatment;
    }

    public void setDateOfTreatment(String dateOfTreatment) {
        if (dateOfTreatment == null || !isValidDateFormat(dateOfTreatment)) {
            throw new IllegalArgumentException();
        }
        this.dateOfTreatment = dateOfTreatment;
    }
    
    private static boolean isValidDateFormat(String date) {
    if (date == null || !date.matches("\\d{4}-\\d{2}-\\d{2}")) {
        return false;
    }
    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
    format.setLenient(false);
    try {
        format.parse(date.trim());
        return true;
    } catch (ParseException e) {
        return false;
     }
    }
}
