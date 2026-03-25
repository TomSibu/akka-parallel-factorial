package com.example;

import akka.actor.*;
import java.util.*;

public class MasterActor extends AbstractActor {

    private final Map<Integer, Long> results = new HashMap<>();

    @Override
    public void preStart() {
        for (int i = 1; i <= 10; i++) {

            ActorRef worker = getContext().actorOf(
                Props.create(WorkerActor.class),
                "worker" + i
            );

            worker.tell(new ComputeFactorial(i), getSelf());
        }
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder()
            .match(FactorialResult.class, msg -> {

                results.put(msg.number, msg.result);

                if (results.size() == 10) {
                    results.forEach((k, v) ->
                        System.out.println(k + "! = " + v)
                    );

                    getContext().getSystem().terminate();
                }

            })
            .build();
    }
}