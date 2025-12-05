import java.io.*;
import java.util.ArrayList;

public class AddressBook {
    private ArrayList<Contact> contacts = new ArrayList<>();
    private String filename;

    public AddressBook(String filename) {
        this.filename = filename;
        loadFromFile(); 
    }

    public void addContact(String name, String phone, String email) {
        contacts.add(new Contact(name, phone, email));
        saveToFile();
    }

    public boolean updateContact(int index, String name, String phone, String email) {
        if (index < 0 || index >= contacts.size()) return false;
        Contact c = contacts.get(index);
        c.setName(name);
        c.setPhone(phone);
        c.setEmail(email);
        saveToFile();
        return true;
    }

    public boolean deleteContact(int index) {
        if (index < 0 || index >= contacts.size()) return false;
        contacts.remove(index);
        saveToFile();
        return true;
    }

    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        for (int i = 0; i < contacts.size(); i++) {
            System.out.println(i + ": " + contacts.get(i));
        }
    }

    private void saveToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(contacts);
        } catch (IOException e) {
            System.out.println("Error saving contacts: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        File file = new File(filename);
        if (!file.exists()) return; 

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            contacts = (ArrayList<Contact>) in.readObject();
        } catch (Exception e) {
            System.out.println("Could not load contacts: " + e.getMessage());
        }
    }
}
