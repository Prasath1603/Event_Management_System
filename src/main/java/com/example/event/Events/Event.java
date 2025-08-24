package com.example.event.Events;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "events")
public class Event
{
    @Id
    private int id;
    private String name;
    private String description;
    private String date;
    private String venue;
    private double price;
    private int availableSeats;

    public Event(int availableSeats, String date, String description, int id, String name, double price, String venue) {
        this.availableSeats = availableSeats;
        this.date = date;
        this.description = description;
        this.id = id;
        this.name = name;
        this.price = price;
        this.venue = venue;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    @Override
    public String toString() {
        return "Event{" +
                "availableSeats=" + availableSeats +
                ", id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", date='" + date + '\'' +
                ", venue='" + venue + '\'' +
                ", price=" + price +
                '}';
    }
}
