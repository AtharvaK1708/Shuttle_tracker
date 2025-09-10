package com.ood_project.evening_shuttle.service;

import com.ood_project.evening_shuttle.model.Shuttle;
import com.ood_project.evening_shuttle.repository.ShuttleRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Timer;
import java.util.TimerTask;

// In this implementation i have used timers in java to simulate the real movement of the shuttle

// Implementation Logic to simulate real world shuttle:
/*
1. Initially the shuttle is at the campus stop.
2. Only here the passengers are allowed to be added.
3. Once atleast 1 passenger is added the logic waits for 1 minute to allow any more passengers to be added
4. After the timer of 1 minute the shuttle starts moving now no passengers can be added
5. Within a 2 minute timer the location is incremented automatically and latitude and longitude is updated every 1 second
6. After 2 minute which indicates the trip is completed, the shuttle state is set back to normal and back at campus stop

*/

@Service
public class ShuttleService {

    private static final String SHUTTLE_LOCATION_URL = "http://localhost:8080/shuttleLocation"; // used for the automatic 1 second update of the shuttle location
    private Shuttle shuttle;
    private Boolean allowAddPassengers = true;
    private Timer tripTimer;
    private Timer movementTimer;
    private Timer returnTimer;

    @Autowired
    private ShuttleRepository shuttleRepository;

    // This method finds an existing shuttle in the database, if not present it creates a new with initial state
    public ShuttleService(ShuttleRepository shuttleRepository) {
        this.shuttleRepository = shuttleRepository;
        this.shuttle = shuttleRepository.findAll().stream().findFirst().orElse(new Shuttle());
        saveShuttle();
        scheduleStartTrip(); // Schedule trip start when the service starts
    }

    public String addPassenger(String address) {
        if (isAtCampusStop() && allowAddPassengers) { // Only allow add passenger when this condition is true
            shuttle.addPassenger(address);
            saveShuttle();
            return "Passenger added successfully.";
        } else {
            return "Cannot add passenger. Shuttle is not at the campus stop or passenger addition time has ended.";
        }
    }

    public void startTrip() {
        allowAddPassengers = false;
        shuttle.setStatus("On the way");
        saveShuttle();
        startLocationUpdates();
        scheduleReturnToCampus();
    }

    // Uses a timer to call the method which automatically updates the location
    private void startLocationUpdates() {
        movementTimer = new Timer();
        movementTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                autoUpdateShuttleLocation();
            }
        }, 0, 1000); // Update every second
    }

    private void autoUpdateShuttleLocation() {
        shuttle.setLatitude(shuttle.getLatitude() + 0.01); // get the current latitude and increment
        shuttle.setLongitude(shuttle.getLongitude() + 0.01); // get the current longitude and increment
        shuttleRepository.save(shuttle);  // Save updated shuttle location in the database


        System.out.println("Automatically updated shuttle location to: ("
                + shuttle.getLatitude() + ", " + shuttle.getLongitude() + ")");
    }

    private boolean isAtCampusStop() {
        return Math.abs(shuttle.getLatitude() - Shuttle.CAMPUS_LATITUDE) < 0.0001 &&
                Math.abs(shuttle.getLongitude() - Shuttle.CAMPUS_LONGITUDE) < 0.0001;
    }

    public void resetToCampusStop() {
        // Stop location updates
        if (movementTimer != null) {
            movementTimer.cancel();
        }
        if (returnTimer != null) {
            returnTimer.cancel();
        }

        // Reset shuttle to campus stop
        shuttle.setLatitude(Shuttle.CAMPUS_LATITUDE);
        shuttle.setLongitude(Shuttle.CAMPUS_LONGITUDE);
        shuttle.setStatus("waiting");
        shuttle.getPassengerAddresses().clear(); // Clear the passenger list meaning all passengers dropped off
        allowAddPassengers = true;
        saveShuttle();
        scheduleStartTrip(); // Schedule the next trip start
    }


    private void saveShuttle() {
        shuttleRepository.save(shuttle);
    }

    private void scheduleStartTrip() {
        if (tripTimer != null) {
            tripTimer.cancel();
        }
        tripTimer = new Timer();
        tripTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                if (isAtCampusStop() && shuttle.getStatus().equals("waiting")) {
                    // Only start trip if there are passengers
                    if (shuttle.hasPassengers()) {
                        startTrip();
                    } else {
                        // restart the check if there are no passengers
                        scheduleStartTrip(); // Check again in 10 seconds
                    }
                }
            }
        }, 60000); // wait 1 minute to allow more passengers to be added
    }

    // Method to wait 2 mins and then reset the location of the shuttle
    private void scheduleReturnToCampus() {
        if (returnTimer != null) {
            returnTimer.cancel();
        }
        returnTimer = new Timer();
        returnTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                resetToCampusStop();
            }
        }, 120000);
    }

}
