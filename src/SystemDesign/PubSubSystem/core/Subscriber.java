package SystemDesign.PubSubSystem.core;

import SystemDesign.PubSubSystem.model.Message;

public interface Subscriber {
    void onMessage(Message message);
}
