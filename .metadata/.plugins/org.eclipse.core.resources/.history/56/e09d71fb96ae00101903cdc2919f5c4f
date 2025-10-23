package files;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class FileReadRunner {

	public static void main(String[] args) throws IOException {
		Path pathFiletoRead = Paths.get("./resources/data.txt");
		List<String> allLines = Files.readAllLines(pathFiletoRead);
		System.out.println(allLines);
		Files.lines(pathFiletoRead).filter(s -> s.contains("")).map(String::toUpperCase).toList()
				.forEach(System.out::println);





	}

}
