package com.reactiveprogramming.playground.sec02;

import com.reactiveprogramming.playground.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

public class Lec05MonoFromSupplier {
    private static final Logger log = LoggerFactory.getLogger(Lec05MonoFromSupplier.class);
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3);
        Mono.just(sum(list)).subscribe(Utils.subscriber());

    }
    private static int sum(List<Integer> list){
        log.info("calculating the sum {}",list);
        return list.stream().mapToInt(a->a).sum();

    }
}
