package Creational.Singleton.Approaches.apr2;

// Lazy Initialization
// cons -- not Thread-safe. if two threads enter the getLogger() and find instance to be null, they both create one instance each.
// sol -- use "synchronized" (already implemented here) -- only one thread enters at a time.

// follow up -- how about the performance of class

class Logger {
    private static Logger logger = null;
    private Logger() {};
    public static synchronized Logger getLogger() {
        if (logger == null) {
            logger = new Logger();
        }
        return logger;
    }
    public void log(String message) {
        System.out.println(message);
    }
}
