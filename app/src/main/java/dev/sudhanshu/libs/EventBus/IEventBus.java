package dev.sudhanshu.libs.EventBus;

import java.util.function.Consumer;

public interface IEventBus {
    void push(String event);
    <T> void subscribe(String event, Consumer<T> subscriber);
    <T> void publish(String event, T data);
}
