package Creational.Singleton.Approaches.apr1;

// Eager Instantiation
// cons -- 1. expensive object may occupy unnecessary memory
// sol -- use lazy initialization

class Logger {
    private static Logger logger = null;
    private Logger() {};
    public static Logger getLogger() {
        if (logger == null) {
            logger = new Logger();
        }
        return logger;
    }
    public void log(String message) {
        System.out.println(message);
    }
}
