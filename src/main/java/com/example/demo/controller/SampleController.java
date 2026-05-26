package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
@RequestMapping("/sample")
public class SampleController {

    @GetMapping
    public ResponseEntity<HashMap> index() {

        HashMap<String, Object> map = new HashMap<>();
        map.put("hh", "hh");

        return ResponseEntity.ok(map);
    }
}
