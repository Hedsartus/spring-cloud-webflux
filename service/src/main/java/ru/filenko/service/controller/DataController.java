package ru.filenko.service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import ru.filenko.service.service.DataService;

@RestController
@RequiredArgsConstructor
public class DataController {
    private final DataService dataService;

    @GetMapping("/api/get/data")
    public Mono<String> getData() {
        return dataService
                .getData();
    }
}
