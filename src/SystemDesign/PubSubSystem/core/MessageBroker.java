package SystemDesign.PubSubSystem.core;

import SystemDesign.PubSubSystem.model.Message;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MessageBroker {
    public static final MessageBroker INSTANCE = new MessageBroker();

    private MessageBroker() {
    }

    public static MessageBroker getInstance() {
        return INSTANCE;
    }

    private final Map<String, Topic> topics = new ConcurrentHashMap<>();

    public Topic createTopic(String name) {
        topics.putIfAbsent(name, new Topic(name));
        return topics.get(name);
    }

    public Topic getTopics(String name) {
        return topics.get(name);
    }

    public void subscribe(String topicName, Subscriber subscriber) {
        Topic topic = getOrThrow(topicName);
        topic.subscribe(subscriber);
    }

    public void unsubscribe(String topicName, Subscriber subscriber) {
        Topic topic = getOrThrow(topicName);
        topic.unsubscribe(subscriber);
    }

    public void publish(String topicName, String payload) {
        Topic topic = getOrThrow(topicName);
        Message message = new Message(topicName, payload);
        System.out.println("[Broker] Publishing to '" + topicName + "': " + payload);
        topic.notifySubscribers(message);
    }

    private Topic getOrThrow(String name) {
        Topic t = topics.get(name);
        if (t == null) {
            throw new IllegalArgumentException("Topic not found: " + name);
        }
        return t;
    }


}
