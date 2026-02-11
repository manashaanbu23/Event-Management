package com.wipro.ems.entity; 
 
public class Event { 
  private String eventId; 
     private String name; 
     private String venue; 
     private String date; 
     private String description; 
 
     public Event() { 
     } 
 
     public Event(String eventId, String name, String venue, 
                  String date, String description) { 
         this.eventId = eventId; 
         this.name = name; 
         this.venue = venue; 
         this.date = date; 
         this.description = description; 
     } 
 
     public String getEventId() { 
         return eventId; 
     } 
 
     public void setEventId(String eventId) { 
         this.eventId = eventId; 
     } 
 
     public String getName() { 
         return name; 
     } 
 
     public void setName(String name) { 
         this.name = name; 
     } 
 
     public String getVenue() { 
         return venue; 
     } 
 
     public void setVenue(String venue) { 
         this.venue = venue; 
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
}