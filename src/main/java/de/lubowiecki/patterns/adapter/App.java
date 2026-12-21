package de.lubowiecki.patterns.adapter;

public class App {

    public static void main(String[] args) {

        MessageBoard board = new MessageBoard();
        board.pin(new Message("p.parker", "Altes Nokia Handy zu verkaufen."));
        board.pin(new Message("b.banner", "Testpersonen im Gamma-Strahl-Labor gesucht"));
        board.pin(new PostItToMessageAdapter(new PostIt("Nur noch 6 Monate bis zum Sommer.")));

        System.out.println(board.display());
    }
}
