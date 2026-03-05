package ru.filenko.service.service;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class DataService {

    public Mono<String> getData() {
        return Mono.just("String data!");
    }
}
