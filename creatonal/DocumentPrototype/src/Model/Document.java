
package Model;

import Prototype.Copyable;

import java.util.ArrayList;
import java.util.List;

public class Document implements Copyable<Document> {

    private int id;
    private String title;
    private String content;
    private String author;
    private List<String> tags;


    public Document(int id, String title, String content,
                    String author, List<String> tags) {

        this.id = id;
        this.title = title;
        this.content = content;
        this.author = author;
        this.tags = new ArrayList<>(tags);
    }


    public Document(Document other) {
        this.id = other.id;
        this.title = other.title;
        this.content = other.content;
        this.author = other.author;


        this.tags = new ArrayList<>(other.tags);
    }


    @Override
    public Document clone() {
        return new Document(this);
    }


    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getAuthor() {
        return author;
    }

    public List<String> getTags() {
        return tags;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setTags(List<String> tags) {
        this.tags = new ArrayList<>(tags);
    }

    @Override
    public String toString() {
        return "Document{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", author='" + author + '\'' +
                ", tags=" + tags +
                '}';
    }
}
