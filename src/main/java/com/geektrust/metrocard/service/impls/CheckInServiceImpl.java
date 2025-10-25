package com.geektrust.metrocard.service.impls;

import java.util.HashMap;
import java.util.Map;
import com.geektrust.metrocard.model.MetroCard;
import com.geektrust.metrocard.model.PassengerType;
import com.geektrust.metrocard.model.Station;
import com.geektrust.metrocard.model.StationDiscount;
import com.geektrust.metrocard.service.BalanceService;
import com.geektrust.metrocard.service.CheckInService;
import com.geektrust.metrocard.service.FareCalculator;
import com.geektrust.metrocard.summary.StationSummary;

public class CheckInServiceImpl implements CheckInService{
    private final Map<Station, StationSummary> summaries = new HashMap<>();
    private final Map<String, StationDiscount> lastJourney = new HashMap<>();

    private BalanceService balanceService;

    public CheckInServiceImpl(BalanceService balanceService) {
        summaries.put(Station.CENTRAL, new StationSummary());
        summaries.put(Station.AIRPORT, new StationSummary());

        this.balanceService = balanceService;
    }

    @Override
    public void checkIn(MetroCard card, PassengerType type, Station station) {
        StationSummary summary = summaries.get(station);
        int baseFare = new FareCalculator().getBaseFare(type);
        int fare = baseFare;
        StationDiscount stationDiscount = new StationDiscount(station, false);

        // Return journey check
        if (lastJourney.containsKey(card.getId()) && 
                lastJourney.get(card.getId()).getStation() != station &&
                    !lastJourney.get(card.getId()).isCustomerDiscounted() ) {

            fare = baseFare / 2;
            summary.addDiscount(baseFare - fare);

            stationDiscount = new StationDiscount(station, true);
        }

        // Insufficient balance
        if (card.getBalance() < fare) {
            int rechargeAmount = fare - card.getBalance();
            int serviceFee = (int) Math.ceil(rechargeAmount * 0.02);
            summary.addCollection(serviceFee);
            card.recharge(rechargeAmount);
        }

        card.deduct(fare);

        //save updated card
        balanceService.updateCard(card);

        summary.addCollection(fare);
        summary.addPassenger(type);

        //update journey
        lastJourney.put(card.getId(), stationDiscount);

        //update summary
        summaries.put(station, summary);
    }

    @Override
    public StationSummary getStationSummary(Station station) {
        
        return summaries.get(station);
    }
    
}
