package Java_topic;

class Movie {
    int movieId;
    String  title, language, category;
    int likes = 0;
    String videoPath;
    String duration;

    public Movie(int movieId, String title, String language, String category, String videoPath, String duration, int likes) {
        this.movieId = movieId;
        this.title = title;
        this.language = language;
        this.category = category;
        this.videoPath = videoPath;
        this.duration = duration;
        this.likes = likes;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "movieId=" + movieId +
                ", title='" + title + '\'' +
                ", language='" + language + '\'' +
                ", category='" + category + '\'' +
                ", likes=" + likes +
                ", videoPath='" + videoPath + '\'' +
                ", duration='" + duration + '\'' +
                '}';
    }
}