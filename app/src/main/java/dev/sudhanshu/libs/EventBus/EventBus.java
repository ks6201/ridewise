package dev.sudhanshu.libs.EventBus;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public class EventBus implements IEventBus {

    private final Map<String, Set<Consumer<? super Object>>> eventMap = new ConcurrentHashMap<>();

    @SuppressWarnings("unchecked")
    public <T> void subscribe(String event, Consumer<T> subscriber) {
        var subscribers = this.eventMap
                .computeIfAbsent(event, k -> ConcurrentHashMap.newKeySet());
                
        subscribers.add((Consumer<? super Object>) subscriber);
    }

    public <T> void publish(String event, T data) {
        var subscribers = this.eventMap.get(event);
        if (subscribers == null) return;

        for (var sub : subscribers) {
            sub.accept(data);
        }
    }

    public void push(String event) {
        var subscribers = this.eventMap.get(event);
        if (subscribers == null) return;

        for (var sub : subscribers) {
            sub.accept(null);
        }
    }
}
