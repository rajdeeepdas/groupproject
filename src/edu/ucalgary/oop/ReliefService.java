package edu.ucalgary.oop;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class ReliefService {
    private Inquirer inquirer;
    private DisasterVictim missingPerson;
    private String dateOfInquiry;
    private String infoProvided;
    private Location lastKnownLocation;

    public ReliefService(Inquirer inquirer,
                         DisasterVictim missingPerson,
                         String dateOfInquiry,
                         String infoProvided,
                         Location lastKnownLocation) {
        setInquirer(inquirer);
        setMissingPerson(missingPerson);
        setDateOfInquiry(dateOfInquiry);
        setInfoProvided(infoProvided);
        setLastKnownLocation(lastKnownLocation);
    }

    public Inquirer getInquirer() {
        return inquirer;
    }

    public void setInquirer(Inquirer inquirer) {
        this.inquirer = inquirer;
    }

    public DisasterVictim getMissingPerson() {
        return missingPerson;
    }

    public void setMissingPerson(DisasterVictim missingPerson) {
        this.missingPerson = missingPerson;
    }

    public String getDateOfInquiry() {
        return dateOfInquiry;
    }

    public void setDateOfInquiry(String dateOfInquiry) {
        if (dateOfInquiry == null || !isValidDateFormat(dateOfInquiry)) {
            throw new IllegalArgumentException("Invalid dateOfInquiry: " + dateOfInquiry);
        }
        this.dateOfInquiry = dateOfInquiry;
    }

    public String getInfoProvided() {
        return infoProvided;
    }

    public void setInfoProvided(String infoProvided) {
        this.infoProvided = infoProvided;
    }

    public Location getLastKnownLocation() {
        return lastKnownLocation;
    }

    public void setLastKnownLocation(Location lastKnownLocation) {
        this.lastKnownLocation = lastKnownLocation;
    }

    public String getLogDetails() {
        return "Inquirer: " + inquirer.getFirstName()
             + ", Missing Person: " + missingPerson.getFirstName()
             + ", Date of Inquiry: " + dateOfInquiry
             + ", Info Provided: " + infoProvided
             + ", Last Known Location: " + lastKnownLocation.getName();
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
