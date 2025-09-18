package com.alipay.sofa.demo;

import org.junit.Test;
import org.reactivestreams.Subscription;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.BaseSubscriber;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class FluxTest {
    @Test
    public void testFlux1() {
        Flux<Integer> ints = Flux.range(0, 3);
        ints.subscribe(System.out::println);
    }

    @Test
    public void testFlux2() {
        Flux<Integer> ints = Flux.range(1, 4)
                .map(i -> {
                    if (i <= 3) return i;
                    throw new RuntimeException("Got to 4");
                });
        ints.subscribe(System.out::println,
                e -> System.err.println("Error: " + e));
    }

    @Test
    public void testFlux3() {
        Flux<Integer> ints = Flux.range(1, 4);
        ints.subscribe(System.out::println,
                error -> System.err.println("Error " + error),
                () -> System.out.println("Done"));
    }

    @Test
    public void testFlux4() {
        Flux<Integer> ints = Flux.range(1, 4);
        ints.subscribe(System.out::println,
                error -> System.err.println("Error " + error),
                () -> System.out.println("Done"),
                sub -> sub.request(3));
    }

    @Test
    public void testFlux5() {
        SampleSubscriber<Integer> ss = new SampleSubscriber<Integer>();
        Flux<Integer> ints = Flux.range(1, 4);
        ints.subscribe(ss);
    }

    @Test
    public void testFlux6() {
        Flux<Object> flux = Flux.generate(
                () -> 0,
                (cur, sink) -> {
                    sink.next(cur + 1);
                    if (cur == 10) sink.complete();
                    System.out.println(cur);
                    return cur + 1;
                }).limitRate(10);
        flux.subscribe((i) -> {
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
    }

    @Test
    public void test() {
        // 创建发布者
        Mono.just(1)
                // 在流上将 Monojust 发布的数据转换为 String
                .map(String::valueOf)
                // 调用发布者的订阅方法 传入一个lambda订阅者 消费发布的数据
                .subscribe(System.out::println);
    }

    @Test
    public void testFlux7() {
        Long time1 = System.currentTimeMillis();
        try {
            Mono<String> mn1 = Mono.just("图片资源").map(s -> {
                try {
                    System.out.println(1);
                    TimeUnit.SECONDS.sleep(2);
                    return s;
                } catch (Exception e) {
                    e.printStackTrace();
                    return "";
                }
            }).defaultIfEmpty("").map(s -> {
                try {
                    System.out.println(2);
                    TimeUnit.SECONDS.sleep(2);
                    if (s.isEmpty()) {
                        return "";
                    }
                    return "获取到:" + s;
                } catch (Exception e) {
                    e.printStackTrace();
                    return "";
                }
            });
            System.out.println(3);
            String result = mn1.block();
            Long time2 = System.currentTimeMillis();
            System.out.println(result);
            System.out.println(time2 - time1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    public void fluxTest8() {
        Flux.just("key1", "key2")
                .flatMap(k -> {
                    System.out.println(k);
                    return Flux.just("key2");
                })
                .onErrorResume(e -> {
                    e.printStackTrace();
                    return Flux.empty();
                });
    }

    @Test
    public void fluxTest9() throws InterruptedException {
        Flux.interval(Duration.ofMillis(250))
                .map(input -> {
                    if (input < 3) return "tick " + input;
                    throw new RuntimeException("boom");
                })
                .elapsed()
                .retry(1)
                .subscribe(System.out::println, System.err::println);
        TimeUnit.SECONDS.sleep(5);
    }
}

class SampleSubscriber<T> extends BaseSubscriber<T> {
    @Override
    public void hookOnSubscribe(Subscription subscription) {
        System.out.println("Subscribed");
        request(1);
    }

    @Override
    public void hookOnNext(T value) {
        System.out.println(value);
        request(1);
    }
}
