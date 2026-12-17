import java.util.ArrayList;
import java.util.List;

public class Diary {

    private String username;
    private String password;
    private boolean isLocked;
    private List<Entry> entries = new ArrayList<>();

    public String getUsername() {
        return username;
    }

    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public void unlockDiary(String password) {
        if (!this.password.equals(password)) {
            throw new IllegalArgumentException("Invalid Password, Try again!");
        } else {
            isLocked = true;
            System.out.println("Diary unlocked.");
        }
    }

    public void lockDiary() {
        isLocked = false;
        System.out.println("Diary locked.");
    }

    public boolean isLocked() {
        return isLocked;
    }


    public void updateEntry(int id, String title, String body) {
        if(!isLocked) {
            throw new IllegalArgumentException("Unlock Diary");
        }

        Entry entry = findEntryById(id);

        if (entry != null) {

            entry.setTitle(title);
            entry.setBody(body);

            System.out.println("Successfully Updated!!!");

        } else {
            System.out.println("Entry not found.");
        }

    }


    public void createEntry(String title, String body) {

        if (!isLocked) {
            throw new IllegalArgumentException("Unlock Diary");
        }
        int id = entries.size() + 1;
        Entry entry = new Entry(id, title, body);
        entries.add(entry);
    }

    public int numberOfEntries() {
        return entries.size();
    }

    public void deleteEntry(int id) {
        if(!isLocked) {
            throw new IllegalArgumentException("Unlock Diary");
        }
        Entry entry = findEntryById(id);

        if (entry != null) {
            entries.remove(entry);
            System.out.println("Entry deleted successfully!!!");
        } else {
            throw new IllegalArgumentException("Entry does not exist.");
        }
    }

    public Entry findEntryById(int id) {
        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }
        return null;
    }

}
