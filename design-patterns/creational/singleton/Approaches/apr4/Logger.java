package Creational.Singleton.Approaches.apr4;

public class Logger {
    private static volatile Logger logger = null;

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
