package Java_topic;

class Episode {
    int episodeId;
    String season;
    String title;
    int episodeNo;
    String videoPath, duration;

    Episode(int episodeId, String season, String title, int episodeNo, String videoPath, String duration) {
        this.episodeId = episodeId;
        this.season=season;
        this.title = title;
        this.episodeNo = episodeNo;
        this.videoPath = videoPath;
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "Episode{" +
                "episodeId=" + episodeId +
                ", title='" + title + '\'' +
                ", episodeNo=" + episodeNo +
                ", videoPath='" + videoPath + '\'' +
                ", duration='" + duration + '\'' +
                '}';
    }
}