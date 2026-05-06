package com.reservation;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Database implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String FILE_NAME = "database.dat";

    private List<User> users = new ArrayList<>();
    private List<Train> trains = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    private static Database instance;

    private Database() {
        // Initialize with default admin user and some trains
        users.add(new User("admin", "password"));
        trains.add(new Train("12001", "Shatabdi Express"));
        trains.add(new Train("12951", "Rajdhani Express"));
        trains.add(new Train("12810", "Howrah Mail"));
        trains.add(new Train("22691", "Rajdhani (South)"));
        trains.add(new Train("10101", "Fast Passenger"));
    }

    public static Database getInstance() {
        if (instance == null) {
            instance = loadDatabase();
            if (instance == null) {
                instance = new Database();
                instance.save();
            }
        }
        return instance;
    }

    private static Database loadDatabase() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (Database) ois.readObject();
        } catch (FileNotFoundException e) {
            // File not found, means first run
            return null;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean validateUser(String loginId, String password) {
        for (User user : users) {
            if (user.getLoginId().equals(loginId) && user.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    public Train getTrainByNumber(String trainNumber) {
        for (Train train : trains) {
            if (train.getTrainNumber().equals(trainNumber)) {
                return train;
            }
        }
        return null;
    }

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
        save();
    }

    public Reservation getReservationByPnr(String pnr) {
        for (Reservation res : reservations) {
            if (res.getPnr().equals(pnr)) {
                return res;
            }
        }
        return null;
    }

    public List<Reservation> getReservationsByName(String passengerName) {
        List<Reservation> results = new ArrayList<>();
        String lowerCaseName = passengerName.toLowerCase();
        for (Reservation res : reservations) {
            if (res.getPassengerName().toLowerCase().contains(lowerCaseName)) {
                results.add(res);
            }
        }
        return results;
    }

    public boolean cancelReservation(String pnr) {
        Reservation res = getReservationByPnr(pnr);
        if (res != null) {
            reservations.remove(res);
            save();
            return true;
        }
        return false;
    }
}
