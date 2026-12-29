public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = isValid(date) ? date.trim() : "TBD";
        this.time = isValid(time) ? time.trim() : "TBD";
        this.room = isValid(room) ? room.trim() : "TBD";
    }

    private boolean isValid(String value) {
        return value != null && !value.isBlank();
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    public void displayInfo() {
        System.out.println("  Details -> Date: " + date + " | Time: " + time + " | Room: " + room);
    }
}