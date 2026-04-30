import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SemanticErrorReporter {
    private final List<String> errors = new ArrayList<>();

    public void report(String msg) {
        errors.add(msg);
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }

    public List<String> getErrors() {
        return Collections.unmodifiableList(errors);
    }

    public void printAll() {
        errors.forEach(System.out::println);
    }
}