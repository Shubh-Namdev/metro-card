package com.geektrust.metrocard.summary;

import java.util.*;
import com.geektrust.metrocard.model.PassengerType;

public class StationSummary {
    private int totalCollection;
    private int totalDiscount;
    private final Map<PassengerType, Integer> passengerCounts = new HashMap<>();

    public void addCollection(int amount) {
        this.totalCollection += amount;
    }

    public void addDiscount(int discount) {
        this.totalDiscount += discount;
    }

    public void addPassenger(PassengerType type) {
        passengerCounts.put(type, passengerCounts.getOrDefault(type, 0) + 1);
    }

    public int getTotalCollection() { return totalCollection; }
    public int getTotalDiscount() { return totalDiscount; }
    public Map<PassengerType, Integer> getPassengerCounts() { return passengerCounts; }

    public void printSummary(String stationName) {
        System.out.println("TOTAL_COLLECTION " + stationName + " " + totalCollection + " " + totalDiscount);
        System.out.println("PASSENGER_TYPE_SUMMARY");

        passengerCounts.entrySet().stream()
            .sorted((a, b) -> {
                int cmp = b.getValue().compareTo(a.getValue());
                if (cmp == 0) return a.getKey().name().compareTo(b.getKey().name());
                return cmp;
            })
            .forEach(entry -> System.out.println(entry.getKey().name() + " " + entry.getValue()));
    }
}
