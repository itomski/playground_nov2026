package de.lubowiecki.http;

public class Entry {

    private String id;
    private String name;
    private String language;
    private String bio;
    private String version;

    public Entry() {
    }

    public Entry(String id, String name, String language, String bio, String version) {
        this.id = id;
        this.name = name;
        this.language = language;
        this.bio = bio;
        this.version = version;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLanguage() {
        return language;
    }

    public String getBio() {
        return bio;
    }

    public String getVersion() {
        return version;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Entry{");
        sb.append("id='").append(id).append('\'');
        sb.append(", name='").append(name).append('\'');
        sb.append(", language='").append(language).append('\'');
        sb.append(", bio='").append(bio).append('\'');
        sb.append(", version='").append(version).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
