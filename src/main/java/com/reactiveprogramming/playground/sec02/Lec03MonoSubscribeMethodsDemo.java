package com.reactiveprogramming.playground.sec02;

import org.reactivestreams.Subscription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class Lec03MonoSubscribeMethodsDemo {
    private static final Logger log = LoggerFactory.getLogger(Lec03MonoSubscribeMethodsDemo.class);

    public static void main(String[] args) {
        //var mono = Mono.just(1);
        var mono = Mono.just(1).map(i->i+10);
//        mono.subscribe(i->log.info("recieved {}",i)
//        ,err->log.info("error")
//        ,()->log.info("Completed!"));

        mono.subscribe(
                i->log.info("recieved {}",i),
                err->log.info("error"),
                ()->log.info("Completed!"),
                subscription -> subscription.cancel()


        );
    }
}
