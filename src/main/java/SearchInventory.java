import java.util.HashMap;
import java.io.*;

public class SearchInventory {
    public static void main(String[] args) {
        HashMap<Integer, String> inventory = new HashMap<Integer, String>();

        loadInventory(inventory);
        System.out.println(inventory);


    }

    public static void loadInventory(HashMap<Integer, String> inventory) {
        try {
            FileReader fileReader = new FileReader("filename");
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String print;
            while ((print = bufferedReader.readLine()) != null) {

                String[] parts = print.split("\\|");

                if (parts.length >= 2) {
                    Integer id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();

                    inventory.put(id, name);
                }
            }
            System.out.println("Successfully loaded " + inventory.size() + " items.");
        } catch (Exception e) {
            System.err.println("Error loading file: " + e.getMessage());;
        }
    }
}