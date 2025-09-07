package com.adarsh.controller;

import com.adarsh.eventProducer.EventProducer;
import com.adarsh.model.EventModel;
import com.adarsh.service.ScrapingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/scrap")
public class ScrapingController {

    @Autowired
    private ScrapingService scrapingService;

    @GetMapping("/internshala/jobs")
    public ResponseEntity<?> scrapInternshalaJobs(){
        List<EventModel> events = null;
        try{
            events = scrapingService.scrapIntenshalaJobs();
            return new ResponseEntity<>(events, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Unable to scrap the Internshala Jobs page \n" + events ,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/internshala/internships")
    public ResponseEntity<?> scrapInternshalaInternships(){
        List<EventModel> events = null;
        try{
            events = scrapingService.scrapIntenshalaInternships();
            return new ResponseEntity<>(events, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Unable to scrap the Internshala Internships page+ \n" + events,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/devposts/hackathos")
    public ResponseEntity<?> scrapDevPostHackthons(){
        List<EventModel> events = null;
        try{
            events = scrapingService.scrapDevPostHackthons();
            return new ResponseEntity<>(events, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Unable to scrap the Devpost hackthons page + \n" + events,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @Autowired
    private EventProducer eventProducer;
    @PostMapping("/post")
    public ResponseEntity post(@RequestBody EventModel eventModel ){
        eventProducer.sendEventToKafka(eventModel);
        return new ResponseEntity("True",HttpStatus.OK);
    }

}
