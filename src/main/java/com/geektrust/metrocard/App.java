package com.geektrust.metrocard;

import java.io.BufferedReader;
import java.io.FileReader;
import com.geektrust.metrocard.command.CommandInvoker;
import com.geektrust.metrocard.command.commands.BalanceCommand;
import com.geektrust.metrocard.command.commands.CheckINCommand;
import com.geektrust.metrocard.command.commands.PrintSummaryCommand;
import com.geektrust.metrocard.service.BalanceService;
import com.geektrust.metrocard.service.CheckInService;
import com.geektrust.metrocard.service.impls.BalanceServiceImpls;
import com.geektrust.metrocard.service.impls.CheckInServiceImpl;

public class App {
    CommandInvoker commandInvoker = new CommandInvoker();

    private void register() {
        BalanceService balanceService = new BalanceServiceImpls();
        CheckInService checkInService = new CheckInServiceImpl(balanceService);

        commandInvoker.registerCommand("BALANCE", new BalanceCommand(balanceService));
        commandInvoker.registerCommand("CHECK_IN", new CheckINCommand(checkInService,balanceService));
        commandInvoker.registerCommand("PRINT_SUMMARY", new PrintSummaryCommand(checkInService));
    }



    
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Input file not provided");
            return;
        }
        App app = new App();
        app.register();

        String file = args[0];
        //MetroService metroService = new MetroService();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                app.commandInvoker.invoke(line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
