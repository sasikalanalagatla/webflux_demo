package com.webflux.reactiveProgramming;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class MonoFluxDemo {

    @Test
    public void testMono(){

//        Mono<String> stringMono = Mono.just("java").log();
//        stringMono.subscribe((ele) -> {
//            System.out.println(ele);
//        });

        //for error
        Mono<?> stringMono = Mono.just("java")
                .then(Mono.error(new RuntimeException("exception")))
                .log();
        stringMono.subscribe((ele) -> {
            System.out.println(ele);
        });
    }

    @Test
    public void testFlux(){
        Flux<String> stringFlux = Flux.just("a","b","c").log();
        stringFlux.subscribe((ele)->{
            System.out.println(ele);
        });
    }
}
