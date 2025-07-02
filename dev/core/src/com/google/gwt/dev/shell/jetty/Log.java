package com.google.gwt.dev.shell.jetty;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Log {
    private static Logger logger = LoggerFactory.getLogger(Log.class);

    public static void setLog(Logger logger) {
        Log.logger = logger;
    }

    public static Logger getLog() {
        return logger;
    }
}