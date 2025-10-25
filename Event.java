// event data type, holds event information
public class Event
{
  private String title;
  private int month;
  private int day;
  private int time;
  private String note;

  // input each value
  public Event(String ti, int m, int d, int t, String n)
  {
    title = ti;
    month = m;
    day = d;
    time = t;
    note = n;
  }

  // overwrite toString
  public String toString()
  {
    int hour = time / 100;
    int minute = time % 100;

    String event = String.format("%s ... %02d/%02d at %02d:%02d ... note: %s", title, month, day, hour, minute, note);
    return event;
  }

  // allow user to edit all values
  public void edit(String ti, int m, int d, int t, String n)
  {
    title = ti;
    month = m;
    day = d;
    time = t;
    note = n;
  }

  // exports the date as an int array
  public int[] getDate()
  {
    int[] date = new int[2];
    date[0] = month;
    date[1] = day;
    return date;
  }

  // export title
  public String getTitle()
  {
    return title;
  }

}
