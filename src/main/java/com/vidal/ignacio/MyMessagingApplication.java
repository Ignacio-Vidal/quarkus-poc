package com.vidal.ignacio;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.event.Event;
import org.eclipse.microprofile.reactive.messaging.*;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;

import java.util.stream.Stream;

@ApplicationScoped
public class MyMessagingApplication {

    @Inject
    @Channel("words-out")
    Emitter<HelloEvent> emitter;

    /**
     * Sends message to the "words-out" channel, can be used from a JAX-RS resource or any bean of your application.
     * Messages are sent to the broker.
     **/
    void onStart(@Observes StartupEvent ev) {
        Stream.of("Hello", "with", "Quarkus", "Messaging", "message")
                .forEach(string -> emitter.send(new HelloEvent(string)));
    }

    /**
     * Consume the uppercase channel (in-memory) and print the messages.
     **/
    @Incoming("words-in")
    public void sink(HelloEvent word) {
        IO.println("received >> " + word);
    }
}
