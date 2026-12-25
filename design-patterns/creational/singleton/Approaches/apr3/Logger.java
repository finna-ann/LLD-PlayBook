package Creational.Singleton.Approaches.apr3;

// problem in apr2 -- > because of synchronized block , threads are locked out and waiting for resource to release
// sol -- use double-checked locking

// follow up -- since objects are stored in main memory (non-volatile) , the instances are still not thread safe.

public class Logger {
    private static Logger logger = null;

    private Logger() {};

    public static Logger getLogger() {
        if (logger == null) {
            synchronized (Logger.class) {
                if (logger == null) {
                    logger = new Logger();
                }
            }
        }
        return logger;
    }
}
