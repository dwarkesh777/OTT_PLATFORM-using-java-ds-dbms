package Java_topic;

class Series {
    int seriesId;
    String title;

    Series(int seriesId, String title) {
        this.seriesId = seriesId;
        this.title = title;
    }

    @Override
    public String toString() {
        return "Series{" +
                "seriesId=" + seriesId +
                ", title='" + title + '\'' +
                '}';
    }
}
