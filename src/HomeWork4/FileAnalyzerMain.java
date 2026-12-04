package HomeWork4;

import java.io.IOException;

public class FileAnalyzerMain {

    public static void main(String[] args) {
        FileAnalyzer analyzer = new FileAnalyzer();

        String path = "sample.text";

         try {
             System.out.println("File content:");
             System.out.println(analyzer.readFile(path));

             System.out.println("Total words: " + analyzer.countWords(path));
         }
    }




}
