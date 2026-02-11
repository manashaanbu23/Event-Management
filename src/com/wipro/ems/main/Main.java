package com.wipro.ems.main; 
 
import java.util.ArrayList; 
import com.wipro.ems.entity.*; 
import com.wipro.ems.service.EventService; 
 
public class Main { 
  public static void main(String[] args) { 
 
         ArrayList<Event> events = new ArrayList<>(); 
         events.add(new Event("EV001", "Wedding Reception", 
                 "Grand Palace Hall", "2025-08-20", 
                 "Reception for 500 guests")); 
 
         ArrayList<Task> tasks = new ArrayList<>(); 
         ArrayList<Staff> staffList = new ArrayList<>(); 
         staffList.add(new Staff("ST001", "Ramesh Kumar", "Sound Engineer")); 
 
         ArrayList<TaskUpdate> updates = new ArrayList<>(); 
 
         EventService service = new EventService(events, tasks, staffList, updates); 
 
         try { 
             Task task = new Task("T001", "EV001", "Audio Setup", 
                     null, "PENDING", 4); 
             service.addTask(task); 
 
             service.assignStaffToTask("T001", "ST001"); 
 
             service.recordTaskUpdate("UP001", "T001", 
                     "2025-08-15", "Audio system tested successfully"); 
 
             System.out.println(service.generateEventSummary("EV001")); 
 
         } catch (Exception e) { 
             System.out.println(e.getMessage()); 
         } 
} 
} 
 
 
 
 
 
 
