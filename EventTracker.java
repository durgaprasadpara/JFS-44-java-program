package com.codegnan.oop;

import java.util.Scanner;

class EventTracker {
    private static int totalAttendees = 0;  // shared across all events
    private int eventAttendees = 0;         // specific to this event

    // Static method to update total attendees (shared)
    public static void updateTotalAttendees(int count) {
        if (count >= 0 && totalAttendees + count <= 300) {
            totalAttendees += count;
        }
    }

    // Non-static method to update attendees for a specific event
    public void updateEventAttendees(int count) {
        if (count >= 0 && eventAttendees + count <= 300) {
            eventAttendees += count;
        }
    }

    // Getters
    public static int getTotalAttendees() {
        return totalAttendees;
    }

    public int getEventAttendees() {
        return eventAttendees;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int staticAttendees = sc.nextInt();   // input for total attendees
        int instanceAttendees = sc.nextInt(); // input for event attendees

        // update total (static)
        EventTracker.updateTotalAttendees(staticAttendees);

        // update specific event attendees
        EventTracker event = new EventTracker();
        event.updateEventAttendees(instanceAttendees);

        // print updated totals
        System.out.println(EventTracker.getTotalAttendees() + " " + event.getEventAttendees());

        sc.close();
    }
}
