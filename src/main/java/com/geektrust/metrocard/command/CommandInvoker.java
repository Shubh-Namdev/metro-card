package com.geektrust.metrocard.command;

import java.util.HashMap;
import java.util.Map;

public class CommandInvoker {
    Map<String, ICommand> commands = new HashMap<>();

    public ICommand getObject(String key) {
        return commands.get(key);
    }

    public void registerCommand(String command, ICommand object) {
        commands.put(command, object);
    }

    public void invoke(String line) {
        String []parts = line.split(" ");
        String command = parts[0];
        
        ICommand commandObject = commands.get(command);
        if (commandObject == null){
            System.out.println("Commands map : "+commands);
            throw new RuntimeException("invalid command - "+command);
        }

        commandObject.invoke(line);
    }
}
