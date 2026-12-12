package SystemDesign.PubSubSystem.model;

public class Message {
    private  final String payload;
    private  final String topicName;
    private  final long timeStamp;

    public Message(String payload, String topicName, long timeStamp) {
        this.payload = payload;
        this.topicName = topicName;
        this.timeStamp = System.currentTimeMillis();
    }

    public String getPayload() {
        return payload;
    }

    public String getTopicName() {
        return topicName;
    }

    public long getTimeStamp() {
        return timeStamp;
    }

    @Override
    public String toString() {
        return "[ " + topicName + "] " + payload + " @ " + timeStamp;
    }
}
