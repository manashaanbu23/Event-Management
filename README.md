🎯 Event Management & Task Coordination System

A structured Java application to plan events, assign tasks, track progress, and generate readiness reports for event organizers.

📌 Project Objective

The Event Management & Task Coordination System helps organizers efficiently manage events by coordinating tasks, assigning staff, tracking progress, and generating event readiness reports. 



A professional event coordination platform should:

Register events with venue, timeline, and description

Maintain task lists for each event

Assign staff members to tasks

Track task completion and delays

Prevent duplicate assignments

Log progress updates

Generate readiness summary reports 


🚀 Key Features

✔ Event registration and management
✔ Task tracking system
✔ Staff assignment validation
✔ Progress monitoring
✔ Exception-based error handling
✔ Real-time readiness summary
✔ Structured layered architecture

🛠️ Technologies Used
Category	Technology
Language	Java
Data Storage	ArrayList (In-Memory)
Architecture	Layered Architecture
Concepts	OOP + Exception Handling
IDE	Eclipse / IntelliJ
## 📂 Project Structure

```
com.wipro.ems
│
├── entity
│   ├── Event.java
│   ├── Task.java
│   ├── Staff.java
│   └── TaskUpdate.java
│
├── util
│   ├── EventNotFoundException.java
│   ├── TaskNotFoundException.java
│   └── InvalidTaskOperationException.java
│
├── service
│   └── EventService.java
│
└── main
    └── Main.java
```

🧱 System Design Layers
Package	Responsibility
entity	Data models
util	Custom exceptions
service	Business logic
main	Application execution
📊 Entity Classes
🔹 Event

Represents event details such as ID, name, venue, date, and description. 


🔹 Task

Stores task information including status, assigned staff, and estimated hours. 


🔹 Staff

Contains staff member ID, name, and role. 


🔹 TaskUpdate

Stores task progress logs with date and notes. 



⚠️ Custom Exceptions
Exception	Purpose

EventNotFoundException	Invalid event reference

TaskNotFoundException	Invalid task reference

InvalidTaskOperationException	Invalid operations (duplicate assignment, empty notes, etc.)

⚙️ Core Service Methods

Method	Function

addEvent()	Register event

findEvent()	Retrieve event

addTask()	Add task to event

findTask()	Retrieve task

assignStaffToTask()	Assign staff

updateTaskStatus()	Update progress

recordTaskUpdate()	Log updates

getTasksForEvent()	List event tasks

generateEventSummary()	Readiness report

▶️ Sample Execution Flow

Add Event → Add Task → Assign Staff → Update Task → Generate Summary

<img width="976" height="408" alt="image" src="https://github.com/user-attachments/assets/d6d166cb-9314-47a5-9625-80b34ddeb341" />


🔮 Future Enhancements

Database integration (MySQL / Oracle)

Web interface

Real-time dashboard

Notification system

Team collaboration module

👩‍💻 Author

Manasha
Java Developer | OOP & Backend Enthusiast
