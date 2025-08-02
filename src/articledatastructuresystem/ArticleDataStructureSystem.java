package articledatastructuresystem;

import java.util.Scanner;

public class ArticleDataStructureSystem {

    public static void main(String[] args) {
        ArticleManager manager = new ArticleManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n Article Management System");
            System.out.println("1. Add an article");
            System.out.println("2. View an article");
            System.out.println("3. Show important words in an article");
            System.out.println("4. Show globally unique important words");
            System.out.println("5. Show word indexing table");
            System.out.println("6. Show browsing history");
            System.out.println("7. Delete article by partial title");
            System.out.println("0. Exit");
            System.out.print(" Your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Content: ");
                    String content = sc.nextLine();
                    System.out.print("Category: ");
                    String category = sc.nextLine();
                    System.out.print("Date: ");
                    String date = sc.nextLine();
                    manager.addArticle(new Article(title, content, category, date));
                }
                case 2 -> {
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    manager.openArticle(title);
                }
                case 3 -> {
                    System.out.print("Article title: ");
                    String title = sc.nextLine();
                    System.out.println(manager.displayImportantWords(title));
                }
                case 4 -> {
                    System.out.println(manager.displayUniqueImportantWords());
                }
                case 5 -> {
                    System.out.println(manager.getWordIndexTableAsText());
                }
                case 6 -> {
                    System.out.println(manager.getBrowsingHistoryText());
                }
                case 7 -> {
                    System.out.print("Partial title: ");
                    String key = sc.nextLine();
                    manager.deleteArticleByPartialTitle(key);
                }
                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> {
                    System.out.println("Invalid option.");
                }
            }
        }
    }
}
