package com.nitish.api.b;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileReadWriteRunner {

	public static void main(String[] args) throws IOException {
		Path path = Paths.get("./resources/Sample.txt");
		
		//String fileContent = Files.readString(path);
		String fileContent = Files.readString(path);
		System.out.println(fileContent);

		String newFile = fileContent.replace("Line2", "Linre8");
		Path path1 = Paths.get("./resources/Sample-new.txt");

		Path newFilelistString = Files.writeString(path1, newFile);

	}

}
