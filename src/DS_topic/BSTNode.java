package DS_topic;

class BSTNode {
    int likeCount;
    String title;
    String type; // "Movie" or "Series"
    BSTNode left, right;

    public BSTNode(int likeCount, String title, String type) {
        this.likeCount = likeCount;
        this.title = title;
        this.type = type;
        this.left = this.right = null;
    }
}
