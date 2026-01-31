public class TimeOfDay implements Comparable<TimeOfDay>{
    //часы (от 0 до 23)
    private int hours;
    //минуты (от 0 до 59)
    private int minutes;

    public TimeOfDay(int hours, int minutes) {
        this.hours = hours;
        this.minutes = minutes;
    }

    public int getHours() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }

    @Override
    public int compareTo(TimeOfDay t) {
        return this.hours - t.hours;
    }
    @Override
    public int hashCode() {
        int result = Integer.hashCode(hours);
        result = result + Integer.hashCode(minutes);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TimeOfDay time = (TimeOfDay) o;
        return hours == time.hours && minutes == time.minutes;
    }

    @Override
    public String toString() {
        return "Time " + hours + ":" + minutes;
    }
}
