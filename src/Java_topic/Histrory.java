package Java_topic;

public class Histrory {
    int history_id;
    String date;
    String time;
    long userid;
    String content;

    public Histrory(int history_id, String date, String time, long userid, String content) {
        this.history_id = history_id;
        this.date = date;
        this.time = time;
        this.userid = userid;
        this.content = content;
    }

    @Override
    public String toString() {
        return "Histrory{" +
                "history_id=" + history_id +
                ", date='" + date + '\'' +
                ", time='" + time + '\'' +
                ", userid=" + userid +
                ", content='" + content + '\'' +
                '}';
    }
}