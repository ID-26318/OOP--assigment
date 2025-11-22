package _26318.q8;

public class Book extends Section {
    private String title;
    private String author;
    private String ISBN;

    public Book(int id, String createdDate, String updatedDate,
                String libraryName, String location, String phoneNumber,
                String sectionName, String sectionCode,
                String title, String author, String ISBN) {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber,
                sectionName, sectionCode);
        setTitle(title);
        setAuthor(author);
        setISBN(ISBN);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new LibraryException("Title cannot be empty");
        }
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new LibraryException("Author cannot be empty");
        }
        this.author = author;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        if (ISBN == null || ISBN.trim().length() < 10) {
            throw new LibraryException("ISBN must have at least 10 characters");
        }
        this.ISBN = ISBN;
    }
}
