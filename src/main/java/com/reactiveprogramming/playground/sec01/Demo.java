package com.reactiveprogramming.playground.sec01;

import com.reactiveprogramming.playground.sec01.publisher.PublisherImpl;
import com.reactiveprogramming.playground.sec01.subscriber.SubscriberImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Demo {
    private static final Logger log = LoggerFactory.getLogger(Demo.class);
    public static void main(String[] args) {
        //demo1();
        demo2();

    }
    private static void demo1(){
        var publisher = new PublisherImpl();
        var subsciber = new SubscriberImpl();
        publisher.subscribe(subsciber);
    }
    private static void demo2(){
        var publisher = new PublisherImpl();
        var subscriber = new SubscriberImpl();
        publisher.subscribe(subscriber);
        subscriber.getSubscription().request(3);
    }
}
