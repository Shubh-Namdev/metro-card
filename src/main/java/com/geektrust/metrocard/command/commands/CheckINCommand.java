package com.geektrust.metrocard.command.commands;

import com.geektrust.metrocard.command.ICommand;
import com.geektrust.metrocard.model.MetroCard;
import com.geektrust.metrocard.model.PassengerType;
import com.geektrust.metrocard.model.Station;
import com.geektrust.metrocard.service.BalanceService;
import com.geektrust.metrocard.service.CheckInService;

public class CheckINCommand implements ICommand{

    private CheckInService checkInService;
    private BalanceService balanceService;

    public CheckINCommand(CheckInService checkInService, BalanceService balanceService) {
        this.checkInService = checkInService;
        this.balanceService = balanceService;
    }

    @Override
    public void invoke(String line) {
        String[] parts = line.split(" ");
        if (parts.length != 4) {
            throw new IllegalArgumentException("incorrect parameters");
        }

        String cardId = parts[1];
        MetroCard card = balanceService.getCardbyId(cardId);
        if (card == null) 
           throw new IllegalArgumentException("incorrect card id");

        PassengerType type = PassengerType.valueOf(parts[2]);
        Station station = Station.valueOf(parts[3]);

        checkInService.checkIn(card, type, station);
        
    }
    
}
