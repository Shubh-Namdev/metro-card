package com.geektrust.metrocard.command.commands;

import com.geektrust.metrocard.command.ICommand;
import com.geektrust.metrocard.service.BalanceService;

public class BalanceCommand implements ICommand{

    private BalanceService balanceService;

    public BalanceCommand(BalanceService balanceService) {
        this.balanceService = balanceService;
    }

    @Override
    public void invoke(String line) {
        String [] parts = line.split(" ");
        String id = parts[1];
        int balance = Integer.parseInt(parts[2]);

        balanceService.add(id, balance);
    }
    
}
