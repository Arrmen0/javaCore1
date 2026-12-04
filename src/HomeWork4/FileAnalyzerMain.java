package HomeWork4;

import java.io.IOException;

public class FileAnalyzerMain {

    public static void main(String[] args) {
        FileAnalyzer analyzer = new FileAnalyzer();

        String path = "C:\\Users\\user\\IdeaProjects\\javaCore\\src\\HomeWork4\\sample.txt";


         try {
             System.out.println("File content:");
             System.out.println(analyzer.readFile(path));

             System.out.println("Total words: " + analyzer.countWords(path));

             System.out.println("Total characters: " + analyzer.countCharacters(path));

             System.out.println("Total lines: " + analyzer.countLines(path));

             System.out.println("Word occurrences: " + analyzer.countWordOccurrences(path, "java"));

             System.out.println("Longest word: " + analyzer.findLongestWord(path));

             System.out.println("Character count: " + analyzer.countCharacter(path, 'a'));

             System.out.println("Longest lines: " + analyzer.findLongestLine(path));

         }catch (IOException e){
             System.out.println("File error: " + e.getMessage());
         }
    }




}
