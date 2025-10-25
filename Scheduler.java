import java.util.*;
import java.io.*;

// main class for scheduler program
public class Scheduler
{
  public void main(String[] args) throws IOException
  {
    // args can auto start a mode, or it will ask
    testCal();
  }

  // test function to explore if CalendarText works lmao
  public void testCal() throws IOException
  {
    CalendarText test = new CalendarText("test");
    Event utest1 = userEvent();
    test.writeToCal(utest1);
    Event utest2 = new Event("Example", 01, 01, 1000, "testing");
    test.writeToCal(utest2);
    Event[] eventsTest = test.parseEvents();
    System.out.println();
    todaysEvents(01, 01, eventsTest);
    System.out.println();
    allEvents(eventsTest);
  }

  // create event from user input
  public Event userEvent()
  {
    // scanner and validator
    Scanner user = new Scanner(System.in);
    boolean invalid = true;

    // title is simple as a string
    System.out.print("\nEnter the title of this event: ");
    String title = user.nextLine();

    // get whole date
    String date = "";
    while (invalid)
    {
      System.out.print("\nEnter the date of this event in the format MM/DD: ");
      date = user.nextLine();
      if (date.length() == 5)
      {
        if (date.indexOf("/") == 2 && date.substring(0, 2).matches("[0-9]+") && date.substring(3, 5).matches("[0-9]+")) invalid = false;
      }
      else
      {
        System.out.println("Invalid input.");
      }
    }
    // reset invalid
    invalid = true;
    // get int values for date
    int month = Integer.parseInt(date.substring(0, 2));
    int day = Integer.parseInt(date.substring(3, 5));

    // get time
    String timeIn = "";
    while (invalid)
    {
      System.out.print("\nEnter the time of this event as HHMM, 24 hour only: ");
      timeIn = user.nextLine();
      if (timeIn.length() == 4 && timeIn.matches("[0-9]+")) invalid = false;
      else System.out.println("Invalid input.");
    }
    // reset invalid
    invalid = true;
    // int for time
    int time = Integer.parseInt(timeIn);

    // note is also simple as a string
    System.out.print("\nEnter a short note: ");
    String note = user.nextLine();

    // create and return event
    Event userCreated = new Event(title, month, day, time, note);
    return userCreated;
  }

  // print a list of events based on a given month / date and event array
  public void todaysEvents(int mo, int day, Event[] events)
  {
    System.out.println("Events for " + mo + "/" + day + ":");
    int printed = 0;
    for (int i = 0; i < events.length; i++)
    {
      int[] date = events[i].getDate();
      if (date[0] == mo && date[1] == day)
      {
        System.out.println(events[i].toString());
        printed++;
      }
    }
    if (printed == 0) System.out.println("No events for that date.");
  }

  // print a list of events based on a given month / date and event array
  public void allEvents(Event[] events)
  {
    System.out.println("All events:");
    for (int i = 0; i < events.length; i++)
    {
      System.out.println(events[i].toString());
    }
  }
}
