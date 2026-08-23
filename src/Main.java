import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {

        StudentFileReader.readStudents("data/students.txt")
                .stream()
                .peek(System.out::println)
                .map(Student::getBooks)
                .flatMap(List::stream)
                .sorted()
                .distinct()
                .filter(book -> book.getPublicationYear() > 2000)
                .limit(3)
                .map(Book::getPublicationYear)
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println(
                                "Publication year: " + year
                        ),
                        () -> System.out.println(
                                "Book not found"
                        )
                );
    }
}