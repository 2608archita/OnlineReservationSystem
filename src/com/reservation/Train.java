package com.reservation;

import java.io.Serializable;

public class Train implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String trainNumber;
    private String trainName;

    public Train(String trainNumber, String trainName) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
    }

    public String getTrainNumber() { return trainNumber; }
    public String getTrainName() { return trainName; }
}
