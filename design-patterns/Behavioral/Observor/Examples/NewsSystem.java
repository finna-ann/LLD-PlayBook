package Behavioral.Observor.Examples;

import java.util.ArrayList;
import java.util.List;

interface Observer{
    void update(String news);
}

class Subject{
    private List<Observer> observerList = new ArrayList<>();

    public void registerObserver(Observer observer){
        observerList.add(observer);
    }

    public void unregisterObserver(Observer observer){
        observerList.remove(observer);
    }

    public void notifyObservers(String news){
        for(Observer observer:observerList){
            observer.update(news);
        }
    }

    public void publishNews(String news){
        System.out.println("News published : "+ news);
        notifyObservers(news);
    }
}

class EmailObserver implements Observer{
    @Override
    public void update(String news){
        // code to send email
        System.out.println("Sending Email notification :"+ news);
    }
}

public class NewsSystem {
    static void main(String[] args) {
        Subject newsPublisher = new Subject();
        Observer emailObserver = new EmailObserver();

        newsPublisher.registerObserver(emailObserver);
        newsPublisher.publishNews("News Reporting Live");



    }
}
