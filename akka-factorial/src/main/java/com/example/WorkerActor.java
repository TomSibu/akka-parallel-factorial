package com.example;

import akka.actor.AbstractActor;

public class WorkerActor extends AbstractActor {

    private long factorial(int n) {
        long res = 1;
        for (int i = 1; i <= n; i++) {
            res *= i;
        }
        return res;
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder()
            .match(ComputeFactorial.class, msg -> {
                long result = factorial(msg.number);

                getSender().tell(
                    new FactorialResult(msg.number, result),
                    getSelf()
                );
            })
            .build();
    }
}