import java.util.Collections;
import java.util.List;

public class BookDeepCopy extends Book{

    public BookDeepCopy(String title, String author, List<String> chapters) {
        super(title, author, chapters);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        BookDeepCopy clonedBook = new BookDeepCopy("","", Collections.emptyList());
        clonedBook.setAuthor(this.getAuthor());
        clonedBook.setChapters(this.getChapters());
        clonedBook.setTitle(this.getTitle());
        return clonedBook;
    }
}
