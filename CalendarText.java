import java.io.*;
import java.util.*;

// calendar class for file manipulation
public class CalendarText
{
  public File cal;

  // creates file
  public CalendarText(String filename)
  {
    try
    {
      cal = new File(filename + ".txt");
      if (cal.createNewFile())
      {
        System.out.println("File created: " + cal.getName());
      }
      else
      {
        System.out.println("File " + cal.getName() + " already exists.");
      }
    }
    catch (IOException e)
    {
      System.out.println("An error occurred.");
      e.printStackTrace(); // Print error details
    }
  }

  // take data from parseCalender and create event array
  public Event[] parseEvents() throws IOException
  {
    // get lines using ParseCalendar and start event array
    String[] readLines = parseCalendar();
    Event[] events = new Event[readLines.length];

    // loop to extract values based on Event's toString() output
    int referenceIndex = 0;
    for (int i = 0; i < readLines.length; i++)
    {
      String line = readLines[i];
      // title, day, time, month
      referenceIndex = line.indexOf(" .");
      String title = line.substring(0, referenceIndex);
      // month
      referenceIndex = line.indexOf("...", referenceIndex) + 4;
      int month = Integer.parseInt(line.substring(referenceIndex, referenceIndex + 2));
      // day
      referenceIndex = line.indexOf("/", referenceIndex) + 1;
      int day = Integer.parseInt(line.substring(referenceIndex, referenceIndex + 2));
      // time
      // hour
      referenceIndex = line.indexOf("at", referenceIndex) + 3;
      int time = 100 * Integer.parseInt(line.substring(referenceIndex, line.indexOf(":")));
      // minute
      referenceIndex = line.indexOf(":", referenceIndex) + 1;
      time += Integer.parseInt(line.substring(referenceIndex, referenceIndex + 2));
      // note
      referenceIndex = line.indexOf("note:", referenceIndex) + 6;
      String note = line.substring(referenceIndex);

      // create Event
      events[i] = new Event(title, month, day, time, note);
    }

    // return array
    return events;
  }

  // creates strings of each line of the calendar, unprocessed
  public String[] parseCalendar() throws IOException
  {
    // scanner and list to get data
    Scanner read = new Scanner(cal);
    ArrayList<String> lines = new ArrayList<String>();

    while (read.hasNext())
    {
      // read lines
      String line = read.nextLine();
      if (line.length() == 0) continue;
      lines.add(line);
    }

    // to array
    String[] out = lines.toArray(new String[lines.size()]);

    // close file and return array
    read.close();
    return out;
  }

  // write to file function
  public void writeToCal(Event event) throws IOException
  {
    // write to calendar using an existing event
    FileWriter write = new FileWriter(cal, true);
    write.write(event.toString() + "\n");
    write.close();
    // message of what happened
    System.out.println("\n" + event.getTitle() + " written to " + cal.getName());
  }

}
