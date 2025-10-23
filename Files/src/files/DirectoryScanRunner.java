package files;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class DirectoryScanRunner {

	public static void main(String[] args) throws IOException {
		Path newDir = Paths.get(".");
		Files.list(newDir).forEach(System.out::println);

		Predicate<? super Path> predicate = path -> String.valueOf(path).contains(".java");
		Files.walk(newDir, 6).filter(predicate).forEach(System.out::println);

		BiPredicate<Path, BasicFileAttributes> Matcher = (path, attribute) -> attribute.isDirectory();
		Files.find(newDir, 4, Matcher).forEach(System.out::println);


	}

}
