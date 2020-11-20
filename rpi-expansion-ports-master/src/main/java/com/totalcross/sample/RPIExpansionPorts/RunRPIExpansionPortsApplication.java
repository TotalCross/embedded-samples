package com.totalcross.sample.RPIExpansionPorts;

import totalcross.TotalCrossApplication;

public class RunRPIExpansionPortsApplication {
    public static void main(String [] args) {
        TotalCrossApplication.run(RPIExpansionPorts.class, "/scr", "720x480");
    }
}