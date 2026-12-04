package HomeWork4;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.StringReader;
import java.sql.ClientInfoStatus;
import java.util.Locale;

public class FileAnalyzer {

    public String readFile(String path) throws IOException {
        StringBuilder text = new StringBuilder();

        BufferedReader reader = new BufferedReader(new FileReader(path));

        String line;

        while ((line = reader.readLine()) !=null){
            text.append(line).append("\n");
        }

        reader.close();

        return text.toString();
    }

    public int countWords(String path) throws IOException{
        String text = readFile(path);
        text = text.replaceAll("[^\\p{L}\\p{N}\\s]", " ");

        text = text.trim();

        if (text.isEmpty()) {

            return 0;
        }

        String[] works = text.split("\\s+");
        return works.length;
    }

    public int countCharacters(String path) throws IOException{
        String text = readFile(path);

        return text.length();

    }

    public int countLines(String path) throws IOException {
        String text = readFile(path);

        int lines = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == '\n') {
                lines++;
            }
        }
        return lines;
    }

    public int countWordOccurrences(String path, String word )
        throws IOException{
        String text = readFile(path);

        text = text.replaceAll("[^\\p{L}\\p{N}\\s]", " ");

        text = text.trim();

        if (text.isEmpty()){
            return 0;
        }

        String[] words = text.split("\\s+");

        int count = 0;

        for (int i = 0; i < word.length(); i++) {
            if (words[i].equalsIgnoreCase(word)){
                count++;
            }
        }
        return count;
    }

    public String findLongestWord(String path) throws IOException{
        String text = readFile(path);

        text = text.replaceAll("[^\\p{L}\\p{N}\\s]", " ");

        text = text.trim();

        if (text.isEmpty()){
            return "";
        }
        String[] words = text.split("\\s+");

        String longesWord = words[0];

        for (int i = 1; i < words.length; i++) {
            if (words[i].length() > longesWord.length()){
                longesWord = words[i];
            }
        }
        return longesWord;
    }

    public int countCharacter(String path,char c)throws IOException{
        String text = readFile(path);

        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == c){
                count++;
            }
        }
        return count;
    }

    public String findLongestLine(String path) throws IOException{
        String text = readFile(path);

        if (text.isEmpty()){
            return "";
        }
        String[] lines = text.split("\\n", -1);

        String longestLine = lines[0];

        for (int i = 1; i < lines.length; i++) {
            if (lines[i].length() > longestLine.length()){
                longestLine = lines[i];
            }
        }
        return longestLine;
    }

}

