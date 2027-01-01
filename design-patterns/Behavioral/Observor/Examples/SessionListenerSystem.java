package Behavioral.Observor.Examples;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface EventListener{}

abstract class ApplicationContext{
    private final long timestamp = System.currentTimeMillis();

    public long getTimestamp(){
        return timestamp;
    }
}

class SessionCreatedEvent extends ApplicationContext{
    private final String sessionId;

    public SessionCreatedEvent(String sessionId){
        this.sessionId = sessionId;
    }

    public String getSessionId(){
        return sessionId;
    }
}

class SessionDestroyedEvent extends ApplicationContext{
    private final String sessionId;

    public SessionDestroyedEvent(String sessionId){
        this.sessionId = sessionId;
    }

    public String getSessionId(){return sessionId;}
}

public class SessionListenerSystem{
    @EventListener
    public void onCreation(SessionCreatedEvent event){
        System.out.println(event.getSessionId() + event.getTimestamp());
    }

}
