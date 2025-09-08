package com.gts.tests;


import org.apache.logging.log4j.*;

public class LoggingDemoSecond {

    private static Logger demoLogger = LogManager.getLogger(LoggingDemoSecond.class.getName());

    public static void main(String[] args) {

        demoLogger.info("Click successful");
        demoLogger.error("DB Connection failed");
        demoLogger.debug("This is debug");
        demoLogger.fatal("This is fatal");

        demoLogger.info("Click successful");
        demoLogger.error("DB Connection failed");
        demoLogger.debug("This is debug");
        demoLogger.fatal("This is fatal");

        demoLogger.info("Click successful");
        demoLogger.error("DB Connection failed");
        demoLogger.debug("This is debug");
        demoLogger.fatal("This is fatal");
    }
}
