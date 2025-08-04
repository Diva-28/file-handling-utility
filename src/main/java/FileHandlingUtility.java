import java.io.*; // Import for file handling

public class FileHandlingUtility {
    public static void main(String[] args) {
        // ===== 1. Write to a File =====
        try {
            FileWriter writer = new FileWriter("sample.txt");
            writer.write("Hello, CodTech Intern!\nThis is your file handling task.");
            writer.close();
            System.out.println("✅ File created and written successfully.");
        } catch (IOException e) {
            System.out.println("❌ Error writing to file.");
            e.printStackTrace();
        }

        // ===== 2. Read from the File =====
        try {
            FileReader reader = new FileReader("sample.txt");
            BufferedReader bufferedReader = new BufferedReader(reader);
            String line;
            System.out.println("\n📄 Reading from file:");
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("❌ Error reading file.");
            e.printStackTrace();
        }

        // ===== 3. Append (Modify) the File =====
        try {
            FileWriter writer = new FileWriter("sample.txt", true); // append mode
            writer.write("\nThis line was appended to the file.");
            writer.close();
            System.out.println("\n✏ Text appended successfully.");
        } catch (IOException e) {
            System.out.println("❌ Error appending to file.");
            e.printStackTrace();
        }
    }
}