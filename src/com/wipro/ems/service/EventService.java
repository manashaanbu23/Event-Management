package com.wipro.ems.service;

import java.util.ArrayList;

import com.wipro.ems.entity.*;
import com.wipro.ems.util.*;

public class EventService {

    private ArrayList<Event> events;
    private ArrayList<Task> tasks;
    private ArrayList<Staff> staffList;
    private ArrayList<TaskUpdate> updates;

    public EventService(ArrayList<Event> events,
                        ArrayList<Task> tasks,
                        ArrayList<Staff> staffList,
                        ArrayList<TaskUpdate> updates) {

        this.events = events;
        this.tasks = tasks;
        this.staffList = staffList;
        this.updates = updates;
    }

    public Event findEvent(String eventId) throws EventNotFoundException {

        for (Event e : events) {
            if (e.getEventId().equals(eventId)) {
                return e;
            }
        }

        throw new EventNotFoundException(eventId);
    }
    public void addTask(Task t) throws EventNotFoundException {
        findEvent(t.getEventId());

        tasks.add(t);

        System.out.println("Task added successfully for Event " + t.getEventId());
    }
    public Task findTask(String taskId) throws TaskNotFoundException {

        for (Task t : tasks) {
            if (t.getTaskId().equals(taskId)) {
                return t;
            }
        }

        throw new TaskNotFoundException(taskId);
    }
    public void assignStaffToTask(String taskId, String staffId)
            throws TaskNotFoundException, InvalidTaskOperationException {

        Task task = findTask(taskId);

        if (task.getAssignedStaffId() != null) {
            throw new InvalidTaskOperationException("Staff already assigned to this task");
        }
        boolean staffExists = false;
        for (Staff s : staffList) {
            if (s.getStaffId().equals(staffId)) {
                staffExists = true;
                break;
            }
        }

        if (!staffExists) {
            throw new InvalidTaskOperationException("Staff ID not found");
        }

        task.setAssignedStaffId(staffId);
        task.setStatus("IN_PROGRESS");

        System.out.println("Staff " + staffId + " assigned to Task " + taskId);
    }
    public void recordTaskUpdate(String updateId, String taskId,
                                 String date, String notes)
            throws TaskNotFoundException, InvalidTaskOperationException {

        if (notes == null || notes.trim().isEmpty()) {
            throw new InvalidTaskOperationException("Notes cannot be empty");
        }
        findTask(taskId);

        updates.add(new TaskUpdate(updateId, taskId, date, notes));

        System.out.println("Task update recorded successfully");
    }
    public String generateEventSummary(String eventId) {

        int total = 0;
        int completed = 0;
        int pending = 0;

        for (Task t : tasks) {

            if (t.getEventId().equals(eventId)) {

                total++;

                if ("COMPLETED".equalsIgnoreCase(t.getStatus())) {
                    completed++;
                } else {
                    pending++;
                }
            }
        }

        String status;
        if (total == 0) {
            status = "No Tasks";
        } else if (pending == 0) {
            status = "Completed";
        } else {
            status = "In Progress";
        }

        return "\n----- EVENT SUMMARY REPORT -----\n" +
               "Event ID        : " + eventId + "\n" +
               "Total Tasks     : " + total + "\n" +
               "Completed Tasks : " + completed + "\n" +
               "Pending Tasks   : " + pending + "\n" +
               "Event Status    : " + status + "\n" +
               "--------------------------------";
    }
}
