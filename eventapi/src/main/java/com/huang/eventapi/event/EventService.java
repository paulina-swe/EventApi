package com.huang.eventapi.event;

import com.huang.eventapi.exception.EventNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event getEvent(Long id) {
        return eventRepository.findById(id)
                .orElseThrow( () -> new EventNotFoundException(id));
    }

    public Event saveEvent(Event event) {
        return eventRepository.save(event);
    }

    public void deleteById(Long id) {
        Event event = getEvent(id);
        eventRepository.delete(event);
    }
}
