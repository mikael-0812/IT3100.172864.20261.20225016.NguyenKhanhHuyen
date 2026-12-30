package hust.soict.computerscience.aims.screen.manager;

import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JPanel;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;

@SuppressWarnings("this-escape")
public class AddBookToStoreScreen extends AddItemToStoreScreen {
    private static final long serialVersionUID = 1L;

    private final JTextField authorsField = new JTextField(24);
    private final JTextArea contentArea = new JTextArea(5, 24);

    public AddBookToStoreScreen(Store store) {
        super(store);
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        initializeScreen("Add Book to Store");
    }

    @Override
    protected int addSpecificFields(JPanel form, int startRow) {
        int row = startRow;
        addFormRow(form, row++, "Authors separated by commas", authorsField);
        addFormRow(form, row++, "Content", new JScrollPane(contentArea));
        return row;
    }

    @Override
    protected Media createMediaFromFields() {
        return buildBook(
                titleField.getText(),
                categoryField.getText(),
                costField.getText(),
                authorsField.getText(),
                contentArea.getText());
    }

    public static Book buildBook(
            String title, String category, String cost,
            String authors, String content) {
        Book book = new Book(
                requireText(title, "Title"),
                requireText(category, "Category"),
                parseNonNegativeCost(cost));

        String normalizedAuthors = requireText(authors, "Authors");
        for (String author : normalizedAuthors.split(",")) {
            String normalizedAuthor = author.trim();
            if (!normalizedAuthor.isEmpty()) {
                book.addAuthor(normalizedAuthor);
            }
        }
        if (book.getAuthors().isEmpty()) {
            throw new IllegalArgumentException("At least one author is required.");
        }
        book.setContent(content == null ? "" : content.trim());
        return book;
    }
}
