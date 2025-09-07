package com.adarsh.service;

import com.adarsh.eventProducer.EventProducer;
import com.adarsh.model.EventModel;
import com.adarsh.scrapping.DevpostScrapper;
import com.adarsh.scrapping.InternshalaScrapeInternship;
import com.adarsh.scrapping.InternshalaScrapeJob;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScrapingService {
    @Autowired
    private InternshalaScrapeJob internshalaScrapeJob;

    @Autowired
    private InternshalaScrapeInternship internshalaScrapeInternship;

    @Autowired
    private DevpostScrapper devpostScrapper;

    @Autowired
    private EventProducer eventProducer;

    public List<EventModel> scrapIntenshalaJobs() throws Exception{
        List<EventModel> jobs = internshalaScrapeJob.scrapWebPage();
        for (EventModel event : jobs ) {
            eventProducer.sendEventToKafka(event);
        }
        return jobs;
    }

    public List<EventModel> scrapIntenshalaInternships() {
        List<EventModel> internships = internshalaScrapeInternship.scrapWebPage();
        for (EventModel event : internships ) {
            eventProducer.sendEventToKafka(event);
        }
        return internships;
    }

    public List<EventModel> scrapDevPostHackthons(){
        List<EventModel> hackthons = devpostScrapper.scrapWebPage();
        for (EventModel event : hackthons ) {
            eventProducer.sendEventToKafka(event);
        }
        return hackthons;
    }
}
