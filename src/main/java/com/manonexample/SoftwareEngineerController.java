package com.manonexample;

import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Handle HTTP requests, parse request, return response
 */
@RestController
@RequestMapping("api/v1/software-engineers")
public class SoftwareEngineerController {
    private final SoftwareEngineerService softwareEngineerService;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    @GetMapping
    public List<SoftwareEngineer> getEngineers() {
        // Start testing GET method from below. Uncomment and try sending a GET requrest
//        return List.of(
//                new SoftwareEngineer(1, "Alex", "JavaScript, Express, NodeJS"),
//                new SoftwareEngineer(2, "James", "Java, Spring, AWS")
//        );
        return softwareEngineerService.getAllSoftwareEngineers();
    }

    @GetMapping("{id}")
    public SoftwareEngineer getEngineerById(@PathVariable final Integer id) {
        return softwareEngineerService.getSoftwareEngineerById(id);
    }

    @PostMapping
    public void addNewSoftwareEngineer(@RequestBody final SoftwareEngineer softwareEngineer) {
        softwareEngineerService.insertSoftwareEngineer(softwareEngineer);
    }

    @DeleteMapping("{id}")
    public void removeSoftwareEngineerById(@PathVariable final Integer id) {
        softwareEngineerService.deleteSoftwareEngineerById(id);
    }
}
