//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws CloneNotSupportedException {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Quiz 2, hsswanson"));

    List<String> princeChapters = List.of((new String[]{"Chapter 1", "Chapter 2", "Chapter 3"}));
    BookShallowCopy originalBook = new BookShallowCopy("Prince","Niccolò Machiavelli",princeChapters);
    BookShallowCopy copiedBook= (BookShallowCopy) originalBook.clone();
    IO.println("Before changing chapters:");
    IO.println(String.format(String.valueOf(originalBook)));
    IO.println(String.format(String.valueOf(copiedBook)));

    List<String> newChapters = List.of((new String[]{"Table of Contents","Introduction","Mercenaries"}));
    originalBook.setChapters(newChapters);
    IO.println("After changing chapters:");
    IO.println(String.format(String.valueOf(originalBook)));
    IO.println(String.format(String.valueOf(copiedBook)));

    List<String> princeChapters2 = List.of((new String[]{"Chapter 4", "Chapter 5", "Chapter 6"}));
    BookDeepCopy originalBook2 = new BookDeepCopy("Prince","Niccolò Machiavelli",princeChapters2);
    BookDeepCopy copiedBook2= (BookDeepCopy) originalBook2.clone();

    IO.println("Before changing chapters:");
    IO.println(String.format(String.valueOf(originalBook2)));
    IO.println(String.format(String.valueOf(copiedBook2)));

    List<String> newChapters2 = List.of((new String[]{"Table of Contents","Introduction","Mercenaries"}));
    originalBook2.setChapters(newChapters2);

    IO.println("After changing chapters:");
    IO.println(String.format(String.valueOf(originalBook2)));
    IO.println(String.format(String.valueOf(copiedBook2)));
}
