public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = isValidText(date) ? date : "Not assigned";
        this.time = isValidText(time) ? time : "Not assigned";
        this.room = isValidText(room) ? room : "Not assigned";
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

    private static boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }

    @Override
    public String toString() {
        return "Date: " + date + ", Time: " + time + ", Room: " + room;
    }
}
