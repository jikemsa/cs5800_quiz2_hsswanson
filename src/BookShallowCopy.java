import java.util.Collections;
import java.util.List;

public class BookShallowCopy extends Book implements Cloneable{

    public BookShallowCopy(String title, String author, List<String> chapters) {
        super(title, author, chapters);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
