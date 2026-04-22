package com.huang.eventapi.event;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long event_id;

    private String name;
    private String venue;
    private LocalDate date;

    //Getters
    public String getName() {
        return name;
    }

    public String venue() {
        return venue;
    }

    public LocalDate date() {
        return date;
    }

    //Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
