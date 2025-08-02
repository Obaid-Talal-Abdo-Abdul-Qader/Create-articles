package articledatastructuresystem;

public class Article {

    private final String title;
    private final String content;
    private final String category;
    private final String date;

    public Article(String title, String content, String category, String date) {
        this.title = title;
        this.content = content;
        this.category = category;
        this.date = date;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getCategory() {
        return category;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Title: " + title + "\nCategory: " + category + "\nDate: " + date + "\nContent:\n" + content;
    }
}
