/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.command;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author luisr
 */
public class Invoker {

    private final List<Command> commands = new ArrayList<>();

    public void addCommand(Command cmd) {
        commands.add(cmd);
    }

    
    public void executeCommands() {
        for (Command cmd : commands) {
            cmd.ejecutar();
        }
        commands.clear();
    }
}
