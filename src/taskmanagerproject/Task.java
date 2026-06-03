package taskmanagerproject;

public class Task {
    private int id;
    private boolean concluded = false;
    private String title = "";
    private String description = "";

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isConcluded() {
        return concluded;
    }

    public void setConcluded(boolean isConcluded) {
        this.concluded = isConcluded;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
       
}
