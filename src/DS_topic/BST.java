package DS_topic;

import Java_topic.ConsoleColors;

public class BST {
    BSTNode root;

    public void insert(int likeCount, String title, String type) {
        root = insertRec(root, likeCount, title, type);
    }

    private BSTNode insertRec(BSTNode root, int likeCount, String title, String type) {
        if (root == null) return new BSTNode(likeCount, title, type);
        if (likeCount < root.likeCount)
            root.left = insertRec(root.left, likeCount, title, type);
        else
            root.right = insertRec(root.right, likeCount, title, type);
        return root;
    }

    public void printDescending() {
        System.out.println(ConsoleColors.GREEN_BOLD + "\n🏆 Top Rated Content Rankings:" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.CYAN_BOLD + "══════════════════════════════════════════════════════════════════════════════════════════════════════" + ConsoleColors.RESET);
        printDescendingRec(root);
        System.out.println(ConsoleColors.CYAN_BOLD + "══════════════════════════════════════════════════════════════════════════════════════════════════════" + ConsoleColors.RESET);
    }

    private void printDescendingRec(BSTNode root) {
        if (root != null) {
            printDescendingRec(root.right);
            String typeIcon = root.type.equals("Movie") ? "🎬" : "📺";
            String likeIcon = "❤️";
            System.out.println(ConsoleColors.YELLOW_BOLD + typeIcon + " " + ConsoleColors.WHITE_BOLD + root.title + ConsoleColors.RESET +
                    ConsoleColors.CYAN_BOLD + " | " + ConsoleColors.RESET +
                    ConsoleColors.RED_BOLD + likeIcon + " " + root.likeCount + " likes" + ConsoleColors.RESET +
                    ConsoleColors.CYAN_BOLD + " | " + ConsoleColors.RESET +
                    ConsoleColors.GREEN_BOLD + "Type: " + root.type + ConsoleColors.RESET);
            printDescendingRec(root.left);
        }
    }
}