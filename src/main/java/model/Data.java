package model;

public class Data {
    private int id;
    private String fileName;
    private String email; // user_email in DB
    private String path;  // The local file path, not stored in DB usually

    // Constructor used for reading files from DB (without path)
    public Data(int id, String fileName, String email) {
        this.id = id;
        this.fileName = fileName;
        this.email = email;
    }

    // Constructor for new file to hide (with path)
    public Data(int id, String fileName, String path, String email) {
        this.id = id;
        this.fileName = fileName;
        this.path = path;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
