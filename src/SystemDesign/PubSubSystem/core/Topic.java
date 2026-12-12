package SystemDesign.PubSubSystem.core;

import SystemDesign.PubSubSystem.model.Message;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Topic {
    private final String name;
    private final List<Subscriber> subscribers;

    public Topic(String name, List<Subscriber> subscribers) {
        this.name = name;
        this.subscribers = new CopyOnWriteArrayList<>();
    }

    public String getName() {
        return name;
    }
    public synchronized void subscribe(Subscriber subscriber) {
        if(!subscribers.contains(subscriber)) {
            subscribers.add(subscriber);
            System.out.println("  [ Topic: " + name  +" ] Subscribed" + subscriber);
        }
    }
    public synchronized void unSubscribe(Subscriber subscriber) {
        if(subscribers.contains(subscriber)) {
            subscribers.remove(subscriber);
            System.out.println("  [ Topic: " + name  +" ] UnSubscribed" + subscriber);
        }
    }

    public void notifyUsers(Message message) {
        for(Subscriber subscriber : subscribers) {
            try {
                subscriber.onMessage(message);
            } catch (Exception e) {
                System.out.println("Error notifying the subscriber" + e.getMessage());
            }
        }
    }

    public int subscriberCount() {
        return subscribers.size();
    }

}

