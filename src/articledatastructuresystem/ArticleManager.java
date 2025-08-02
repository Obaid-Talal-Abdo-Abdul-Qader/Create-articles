package articledatastructuresystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class ArticleManager {

    private Hashtable<String, Article> articlesTable = new Hashtable<>();
    private LinkedList<Article> articleList = new LinkedList<>();
    private Stack<Article> browsingHistory = new Stack<>();
    private HashMap<String, HashMap<String, Integer>> wordIndex = new HashMap<>();

    public void addArticle(Article article) {
        String title = article.getTitle();
        if (articlesTable.containsKey(title)) {
            System.out.println("️ This title already exists!");
            return;
        }
        articlesTable.put(title, article);
        articleList.add(article);
        indexArticle(article);
        System.out.println(" Article added successfully.");
    }

    private void indexArticle(Article article) {
        String[] words = article.getContent().toLowerCase().split("\\W+");
        String title = article.getTitle();

        HashMap<String, Integer> localFreq = new HashMap<>();

        for (String word : words) {
            if (word.length() < 2) {
                continue;
            }
            localFreq.put(word, localFreq.getOrDefault(word, 0) + 1);
        }

        for (String word : localFreq.keySet()) {
            wordIndex.putIfAbsent(word, new HashMap<>());
            wordIndex.get(word).put(title, localFreq.get(word));
        }
    }

    public String displayImportantWords(String title) {
        Article article = articlesTable.get(title);
        if (article == null) {
            return "Article not found.";
        }
        StringBuilder sb = new StringBuilder();
        String[] words = article.getContent().toLowerCase().split("\\W+");
        HashMap<String, Integer> freq = new HashMap<>();

        for (String word : words) {
            if (word.length() < 2) {
                continue;
            }
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
        freq.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .limit(10)
                .forEach(e -> sb.append(e.getKey()).append(" : ").append(e.getValue()).append("\n"));
        return sb.toString();
    }

    public String displayUniqueImportantWords() {
        StringBuilder sb = new StringBuilder();
        sb.append("Important unique words across articles:\n");
        for (String word : wordIndex.keySet()) {
            if (wordIndex.get(word).size() == 1) {
                String onlyArticle = wordIndex.get(word).keySet().iterator().next();
                int count = wordIndex.get(word).get(onlyArticle);
                if (count > 2) {
                    sb.append(word).append(" -> ").append(onlyArticle).append(" (x").append(count).append(")\n");
                }
            }
        }
        return sb.toString();
    }

    public String getWordIndexTableAsText() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-15s", "Word"));

        for (Article article : articleList) {
            sb.append(String.format("%-15s", article.getTitle()));
        }
        sb.append("\n");

        for (String word : wordIndex.keySet()) {
            sb.append(String.format("%-15s", word));
            for (Article article : articleList) {
                String title = article.getTitle();
                int count = wordIndex.get(word).getOrDefault(title, 0);
                sb.append(String.format("%-15s", count > 0 ? count : ""));
            }
            sb.append("\n");
        }

        return sb.toString();
    }

    public void openArticle(String title) {
        Article article = articlesTable.get(title);
        if (article == null) {
            System.out.println(" Article not found.");
            return;
        }
        System.out.println(article);
        browsingHistory.push(article);
    }

    public List<String> getBrowsingHistoryTitles() {
        List<String> titles = new ArrayList<>();
        for (Article article : browsingHistory) {
            titles.add(article.getTitle());
        }
        return titles;
    }

    public String getBrowsingHistoryText() {
        StringBuilder sb = new StringBuilder("Recently opened articles:\n");
        Stack<Article> temp = new Stack<>();

        while (!browsingHistory.isEmpty()) {
            Article a = browsingHistory.pop();
            sb.append(a.getTitle()).append("\n");
            temp.push(a);
        }

        while (!temp.isEmpty()) {
            browsingHistory.push(temp.pop());
        }

        return sb.toString();
    }

    public void deleteArticleByPartialTitle(String partial) {
        List<String> toRemove = new ArrayList<>();
        for (String title : articlesTable.keySet()) {
            if (title.toLowerCase().contains(partial.toLowerCase())) {
                toRemove.add(title);
            }
        }

        if (toRemove.isEmpty()) {
            System.out.println(" No matching title found.");
            return;
        }

        for (String title : toRemove) {
            articlesTable.remove(title);
            articleList.removeIf(a -> a.getTitle().equals(title));
            for (HashMap<String, Integer> inner : wordIndex.values()) {
                inner.remove(title);
            }
            System.out.println(" Article deleted: " + title);
        }
    }

    public Article getArticle(String title) {
        for (Article article : articleList) {
            if (article.getTitle().equalsIgnoreCase(title)) {
                return article;
            }
        }
        return null;
    }

    public List<Article> getAllArticles() {
        return new ArrayList<>(articleList);
    }

    public Object[][] getWordIndexTableData() {
        int articleCount = articleList.size();
        Object[][] tableData = new Object[wordIndex.size()][articleCount + 1];

        int row = 0;
        for (String word : wordIndex.keySet()) {
            tableData[row][0] = word;
            for (int col = 0; col < articleCount; col++) {
                String articleTitle = articleList.get(col).getTitle();
                int count = wordIndex.get(word).getOrDefault(articleTitle, 0);
                tableData[row][col + 1] = count > 0 ? count : "";
            }
            row++;
        }
        return tableData;
    }

    public String[] getArticleTitles() {
        String[] titles = new String[articleList.size() + 1];
        titles[0] = "The word";
        for (int i = 0; i < articleList.size(); i++) {
            titles[i + 1] = articleList.get(i).getTitle();
        }
        return titles;
    }
}
