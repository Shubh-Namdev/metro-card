package com.geektrust.metrocard.service;

import java.util.HashMap;
import java.util.Map;
import com.geektrust.metrocard.model.*;
import com.geektrust.metrocard.summary.StationSummary;

public class MetroService {

    private final Map<String, MetroCard> cards = new HashMap<>();
    private final Map<Station, StationSummary> summaries = new HashMap<>();
    private final Map<String, Station> lastJourney = new HashMap<>();

    public MetroService() {
        summaries.put(Station.CENTRAL, new StationSummary());
        summaries.put(Station.AIRPORT, new StationSummary());
    }

    public void processCommand(String command) {
        String[] parts = command.split(" ");
        switch (parts[0]) {
            case "BALANCE":
                String id = parts[1];
                int balance = Integer.parseInt(parts[2]);
                cards.put(id, new MetroCard(id, balance));
                break;

            case "CHECK_IN":
                String cardId = parts[1];
                PassengerType type = PassengerType.valueOf(parts[2]);
                Station station = Station.valueOf(parts[3]);
                checkIn(cards.get(cardId), type, station);
                break;

            case "PRINT_SUMMARY":
                summaries.get(Station.CENTRAL).printSummary("CENTRAL");
                summaries.get(Station.AIRPORT).printSummary("AIRPORT");
                break;
        }
    }

    public void checkIn(MetroCard card, PassengerType type, Station station) {
        StationSummary summary = summaries.get(station);
        int baseFare = new FareCalculator().getBaseFare(type);
        int fare = baseFare;

        // Return journey check
        if (lastJourney.containsKey(card.getId()) && lastJourney.get(card.getId()) != station) {
            fare = baseFare / 2;
            summary.addDiscount(baseFare - fare);
        }

        // Insufficient balance
        if (card.getBalance() < fare) {
            int rechargeAmount = fare - card.getBalance();
            int serviceFee = (int) Math.ceil(rechargeAmount * 0.02);
            summary.addCollection(serviceFee);
            card.recharge(rechargeAmount);
        }

        card.deduct(fare);
        summary.addCollection(fare);
        summary.addPassenger(type);
        lastJourney.put(card.getId(), station);
    }

    public StationSummary getStationSummary(Station station) {
        return summaries.get(station);
    }
}
