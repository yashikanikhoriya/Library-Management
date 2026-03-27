import java.io.*;
import java.util.*;

public class FileHandler {

    public static void saveBooks(ArrayList<Book> books) {
        try {
            FileWriter fw = new FileWriter("books.txt");
            for (Book b : books) {
                fw.write(b.id + "," + b.title + "," + b.author + "," + b.isIssued + "\n");
            }
            fw.close();
        } catch (Exception e) {
            System.out.println("Error saving");
        }
    }

    public static ArrayList<Book> loadBooks() {
        ArrayList<Book> books = new ArrayList<>();

        try {
            File file = new File("books.txt");
            if (!file.exists()) return books;

            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");

                Book b = new Book(
                    Integer.parseInt(data[0]),
                    data[1],
                    data[2]
                );

                b.isIssued = Boolean.parseBoolean(data[3]);
                books.add(b);
            }

            sc.close();
        } catch (Exception e) {
            System.out.println("Error loading");
        }

        return books;
    }
}
