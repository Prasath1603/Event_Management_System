package com.example.event.Events;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
@CrossOrigin(origins = "http://localhost:3000")
public class EventController {

    EventService eventService;
    @Autowired
    public EventController(EventService eventService) {
        this.eventService = eventService;
    }
    @PostMapping("/addEvent")
    public void addEvent(@RequestBody Event event){
        eventService.addEvent(event);
    }

    @GetMapping("/getEvents")
    public List<Event> getAllEvents(){
        return eventService.getAllEvents();
    }

    @DeleteMapping("/deleteEvent/{id}")
    public void deleteEvent(@PathVariable int id){
        eventService.deleteEvent(id);
        System.out.println("Event deleted successfully");
    }

    @PutMapping("/updateEvent")
    public void updateEvent(@RequestBody Event event){
        eventService.updateEvent(event);
    }

    @PutMapping("/updateSeats/{id}")
    public void updateSeats(@PathVariable int id ,@RequestBody int seats){
        System.out.println("Remaining seats" + seats);
        eventService.updateSeats(id,seats);
    }
    @PostMapping("/filter")
    public List<Event> filterByPrice(@RequestBody int price){
        return eventService.filterByPrice(price);
    }
}
