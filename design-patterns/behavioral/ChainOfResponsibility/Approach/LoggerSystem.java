package Behavioral.ChainOfResponsibility.Approach;

abstract class Logger{
    private LogLevel logLevel;
    private Logger next;

    public Logger(LogLevel logLevel){
        this.logLevel = logLevel;
    }

    public void setNext(Logger logger){
        this.next = logger;
    }

    public void log(LogLevel logLevel, String message){
        if(this.logLevel.getLevel() <= logLevel.getLevel()){
            write(message);
        }
        if(next != null){
            next.log(logLevel,message);
        }
    }

    abstract void write(String message);
}

class InfoLogger extends Logger{
    public InfoLogger(){
        super(LogLevel.INFO);
    }

    @Override
    void write(String message){
        System.out.println("INFO"+message);
    }

}

class ErrorLogger extends Logger{
    public ErrorLogger(){
        super(LogLevel.ERROR);
    }

    @Override
    void write(String message){
        System.out.println("ERROR"+message);
    }

}


class DebugLogger extends Logger{
    public DebugLogger(){
        super(LogLevel.DEBUG);
    }

    @Override
    void write(String message){
        System.out.println("DEBUG"+message);
    }

}

class LoggerFactory{
    private static Logger instance;
    public static synchronized Logger getLogger(){
        if(instance ==null){
            instance = createChain();
        }
        return instance;
    }

    private static Logger createChain(){
        Logger infoLogger = new InfoLogger();
        Logger errorLogger = new ErrorLogger();
        Logger debugLogger = new DebugLogger();

        //setup the chain
        infoLogger.setNext(errorLogger);
        errorLogger.setNext(debugLogger);

        return infoLogger;
    }
}

public class LoggerSystem {
    public static void main(String[] args) {
        Logger logger = LoggerFactory.getLogger();
        logger.log(LogLevel.DEBUG, "First Log");
    }

}
