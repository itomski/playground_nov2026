package de.lubowiecki.patterns.adapter;

public class PostItToMessageAdapter extends Message {

    private PostIt postIt;

    public PostItToMessageAdapter(PostIt postIt) {
        super("Unbekannt", postIt.getInhalt());
        this.postIt = postIt;
    }
}
