package Singlelinkedlist;

public class Main {
    public static void main(String[] args) {
        Singlelinkedlist<Integer> list= new Singlelinkedlist<Integer>();
        list.addfrist(10);
        list.addfrist(20);
        list.addfrist(30);
        list.removefrist();
        list.addatposition(34,2);
        list.display();
    }
}