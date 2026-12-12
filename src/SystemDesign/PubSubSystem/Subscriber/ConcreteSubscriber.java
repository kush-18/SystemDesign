package SystemDesign.PubSubSystem.Subscriber;

import SystemDesign.PubSubSystem.core.Subscriber;
import SystemDesign.PubSubSystem.model.Message;

public class ConcreteSubscriber implements Subscriber {
    private final String name;

    public ConcreteSubscriber(String name) {
        this.name = name;
    }

    @Override
    public void onMessage(Message message) {
        System.out.println("    >> [" + name + "] received: " + message);
    }

    @Override
    public String toString() { return name; }
}