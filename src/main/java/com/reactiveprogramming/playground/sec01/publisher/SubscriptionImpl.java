package com.reactiveprogramming.playground.sec01.publisher;

import com.github.javafaker.Faker;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SubscriptionImpl implements Subscription {
    private static final Logger log = LoggerFactory.getLogger(SubscriptionImpl.class);

    private final Subscriber<? super String> subscriber;
    private boolean isCancelled;
    private final Faker faker;
    private static final int MAX_SIZE = 10;
    private int count = 0;

    public SubscriptionImpl(Subscriber<? super String> subscriber){
        this.subscriber = subscriber;
        this.faker = Faker.instance();
    }
    @Override
    public void request(long requested) {
        if(isCancelled) return;
        log.info("subscriber requested {} items",requested);
        for(int i =0;i<requested && i<MAX_SIZE;i++){
            count++;
            this.subscriber.onNext(this.faker.internet().emailAddress());
        }
        if(count == MAX_SIZE){
            log.info("no more data to emit");
            this.subscriber.onComplete();
            this.isCancelled=true;
        }

    }

    @Override
    public void cancel() {
        log.info("cancelled!");
        this.isCancelled=true;

    }
}
