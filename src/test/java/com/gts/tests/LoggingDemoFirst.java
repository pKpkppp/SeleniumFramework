package com.gts.tests;

import org.apache.logging.log4j.*;

public class LoggingDemoFirst {

    private static Logger demoLogger = LogManager.getLogger(LoggingDemoFirst.class.getName());
    
    public static void main(String[] args) {

        System.out.println("This is syso");
        demoLogger.info("Click successfull");
        demoLogger.error("DB Conection failed");
        demoLogger.debug("This is debug");
    }
}