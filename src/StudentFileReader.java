import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class StudentFileReader {

    public static List<Student> readStudents(String filePath)
            throws IOException {

        List<Student> students = new ArrayList<>();

        try (BufferedReader reader =
                     Files.newBufferedReader(Path.of(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }

                String[] studentData = line.split("\\|");
                String studentName = studentData[0];

                List<Book> books = new ArrayList<>();

                for (int i = 1; i < studentData.length; i++) {
                    String[] bookData = studentData[i].split(";");

                    String title = bookData[0];
                    int pages = Integer.parseInt(bookData[1]);
                    int publicationYear =
                            Integer.parseInt(bookData[2]);

                    books.add(
                            new Book(title, pages, publicationYear)
                    );
                }

                students.add(
                        new Student(studentName, books)
                );
            }
        }

        return students;
    }
}