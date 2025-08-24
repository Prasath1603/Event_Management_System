package com.example.event.Events;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EventService {
    EventRepository eventRepository;
    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }


    public void addEvent(Event event){
        eventRepository.save(event);
        System.out.print(event.toString());
    }

    public List<Event> getAllEvents(){
        return eventRepository.findAll();
    }

    public void deleteEvent(int id){
        eventRepository.deleteById(id);
    }

    public void updateEvent(Event event){
        eventRepository.save(event);
    }

    public void updateSeats(int id , int seats){
        Event found =  eventRepository.findById(id).get();
        if(found != null){
            found.setAvailableSeats(seats);
            eventRepository.save(found);
        }
        return;
    }

    public List<Event> filterByPrice(int price){
        List<Event> events = eventRepository.findAll();
        List<Event> filteredEvents = new ArrayList<>();

        for(Event e : events){
            if(e.getPrice() <= price){
                filteredEvents.add(e);
            }
        }

        return filteredEvents;
    }
}
