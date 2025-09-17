package com.reactiveprogramming.playground.sec02;

import com.reactiveprogramming.playground.common.Utils;
import reactor.core.publisher.Mono;

public class MonoEmptyError {
    public static void main(String[] args) {
//        getUserName(1)
//                .subscribe(Utils.subscriber("SayanChatterjee"));

        getUserName(3)
                .subscribe(i-> System.out.println(i));
    }
    private static Mono<String> getUserName(int userId){
        return switch (userId){
            case 1-> Mono.just("sam");
            case 2-> Mono.empty();
            default -> Mono.error(new RuntimeException("Invalid input"));
        };
    }
}
