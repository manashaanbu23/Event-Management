package com.wipro.ems.util;

public class EventNotFoundException extends Exception {
	public EventNotFoundException() {
		super("Event ID does not exist in the system");
	}

	public EventNotFoundException(String eventId) {
		super("Event with ID " + eventId + " not found");
	}
}