package com.reservation;

import java.io.Serializable;

public class Reservation implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String pnr;
    private String trainNumber;
    private String trainName;
    private String classType;
    private String dateOfJourney;
    private String source;
    private String destination;
    private String passengerName;
    private int age;

    public Reservation(String pnr, String trainNumber, String trainName, String classType, 
                       String dateOfJourney, String source, String destination, 
                       String passengerName, int age) {
        this.pnr = pnr;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.classType = classType;
        this.dateOfJourney = dateOfJourney;
        this.source = source;
        this.destination = destination;
        this.passengerName = passengerName;
        this.age = age;
    }

    public String getPnr() { return pnr; }
    public String getTrainNumber() { return trainNumber; }
    public String getTrainName() { return trainName; }
    public String getClassType() { return classType; }
    public String getDateOfJourney() { return dateOfJourney; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public String getPassengerName() { return passengerName; }
    public int getAge() { return age; }
    
    @Override
    public String toString() {
        return "PNR: " + pnr + " | Passenger: " + passengerName + " | Train: " + trainNumber + " (" + trainName + ")" +
               "\nDate: " + dateOfJourney + " | From: " + source + " To: " + destination + " | Class: " + classType + " | Age: " + age;
    }
}
