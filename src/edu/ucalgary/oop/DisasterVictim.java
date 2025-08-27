package edu.ucalgary.oop;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class DisasterVictim {
    private String firstName;
    private String lastName;
    private String dateOfBirth;
    private final int ASSIGNED_SOCIAL_ID;
    private static int counter;
    private FamilyRelation[] familyConnections;
    private MedicalRecord[] medicalRecords;
    private Supply[] personalBelongings;
    private final String ENTRY_DATE;
    private String gender;
    private String comments;

    public DisasterVictim(String firstName, String ENTRY_DATE) {
        this.ASSIGNED_SOCIAL_ID = generateSocialID();
        this.firstName = firstName;
        if (isValidDateFormat(ENTRY_DATE)){
            this.ENTRY_DATE = ENTRY_DATE;
        } else {
            throw new IllegalArgumentException("ENTRY_DATE must be in YYYY-MM-DD format");
        }
    }

    public DisasterVictim(String firstName, String ENTRY_DATE, String dateOfBirth) {
        this(firstName, ENTRY_DATE);
        setDateOfBirth(dateOfBirth);
    }

    
    public String getFirstName() {
        return firstName;
    }

    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        if (dateOfBirth == null || !isValidDateFormat(dateOfBirth)) {
            throw new IllegalArgumentException("Invalid dateOfBirth: " + dateOfBirth);
        }
        if (convertDateStringToInt(dateOfBirth) > convertDateStringToInt(this.ENTRY_DATE)) {
            throw new IllegalArgumentException("dateOfBirth cannot be after ENTRY_DATE");
        }
        this.dateOfBirth = dateOfBirth;
    }

    public int getAssignedSocialID() {
        return ASSIGNED_SOCIAL_ID;
    }


    public FamilyRelation[] getFamilyConnections() {
        return familyConnections;
    }

    public void setFamilyConnections(FamilyRelation[] connections) {
        this.familyConnections = connections;
    }


    public void addFamilyConnection(FamilyRelation record) {
    if (familyConnections == null) {
        familyConnections = new FamilyRelation[] { record };
    } else {
        FamilyRelation[] expanded = new FamilyRelation[familyConnections.length + 1];
        System.arraycopy(familyConnections, 0, expanded, 0, familyConnections.length);
        expanded[familyConnections.length] = record;
        familyConnections = expanded;
      }
    }    

    public void removeFamilyConnection(FamilyRelation exRelation) {
        if (familyConnections == null || familyConnections.length == 0) {
            return;
        }
        List<FamilyRelation> Relations = new ArrayList<>(Arrays.asList(familyConnections));
        Relations.removeIf(r -> r.equals(exRelation));
        familyConnections = Relations.toArray(new FamilyRelation[0]);
    }


    public MedicalRecord[] getMedicalRecords() {
        return medicalRecords;
    }


    public void setMedicalRecords(MedicalRecord[] records) {
        this.medicalRecords = records;
    }


    public void addMedicalRecord(MedicalRecord record) {
    if (medicalRecords == null) {
        medicalRecords = new MedicalRecord[] { record };
    } else {
        MedicalRecord[] expanded = new MedicalRecord[medicalRecords.length + 1];
        System.arraycopy(medicalRecords, 0, expanded, 0, medicalRecords.length);
        expanded[medicalRecords.length] = record;
        medicalRecords = expanded;
      }
    }



    public Supply[] getPersonalBelongings() {
        return personalBelongings;
    }


    public void setPersonalBelongings(Supply[] belongings) {
        this.personalBelongings = belongings;
    }

    public void addPersonalBelonging(Supply supply) {
    if (personalBelongings == null) {
        personalBelongings = new Supply[] { supply };
    } else {
        Supply[] expanded = new Supply[personalBelongings.length + 1];
        System.arraycopy(personalBelongings, 0, expanded, 0, personalBelongings.length);
        expanded[personalBelongings.length] = supply;
        personalBelongings = expanded;
      }
    }

    public void removePersonalBelonging(Supply unwantedSupply) {
        if (personalBelongings == null || personalBelongings.length == 0) {
            return;
        }
    List<Supply> belongings = new ArrayList<>(Arrays.asList(personalBelongings));
    belongings.removeIf(s -> s.equals(unwantedSupply));
    personalBelongings = belongings.toArray(new Supply[0]);
    }



    public String getEntryDate() {
        return ENTRY_DATE;
    }


    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }


    public String getGender() {
        return gender;
    }


    public void setGender(String gender) {
    if (gender == null) {
        throw new IllegalArgumentException("Gender cannot be null");
    }
    String trimmed = gender.trim();
    if (trimmed.equalsIgnoreCase("male") ||
        trimmed.equalsIgnoreCase("female") ||
        trimmed.equalsIgnoreCase("other")) 
    {
         this.gender = trimmed.toLowerCase();
    } else {
        throw new IllegalArgumentException( "Invalid gender: '" + gender + "'. Valid options are: male, female, other." );
     }
    }

    private static int generateSocialID() {
        return counter++;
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

    private static int convertDateStringToInt(String dateStr) {

    String normalized = dateStr.trim().replace('/', '-');
    String[] parts = normalized.split("-");

    if (parts.length == 3) {
        for (String p : parts) {
            if (!p.matches("\\d+")) {
                return 0;
            }
        }
        int day   = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year  = Integer.parseInt(parts[2]);
        return day * 1_000_000
             + month *   10_000
             + year;
    }
    if (normalized.matches("\\d+")) {
        return Integer.parseInt(normalized);
    } 
    return 0;
  }
}
