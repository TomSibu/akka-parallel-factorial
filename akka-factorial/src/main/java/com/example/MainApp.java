package com.example;

import akka.actor.*;

public class MainApp {
    public static void main(String[] args) {

        ActorSystem system = ActorSystem.create("FactorialSystem");

        system.actorOf(
            Props.create(MasterActor.class),
            "master"
        );
    }
}