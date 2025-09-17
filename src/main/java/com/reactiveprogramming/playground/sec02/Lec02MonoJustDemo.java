package com.reactiveprogramming.playground.sec02;

import ch.qos.logback.core.sift.AppenderFactoryUsingSiftModel;
import com.reactiveprogramming.playground.sec01.subscriber.SubscriberImpl;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.concurrent.Flow;

public class Lec02MonoJustDemo {
    public static void main(String[] args) {
        Publisher<String> mono = Mono.just("Sayan");
        var subscriber = new SubscriberImpl();
        mono.subscribe(subscriber);
        subscriber.getSubscription().request(10);
        subscriber.getSubscription().request(3);
    }
}
