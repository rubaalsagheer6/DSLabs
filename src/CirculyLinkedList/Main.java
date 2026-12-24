package CirculyLinkedList;

public class Main {
    public static void main(String[] args) {
        CirculyLinkedList<Integer> clist=new CirculyLinkedList<Integer>();
        clist.addFirst(10);
        clist.addFirst(20);
        clist.addLast(30);
        clist.addLast(40);
        clist.addLast(60);  //  10 30 40 60
        clist.addLast(50);
        clist.removeFirst();
        clist.removeLast();
        System.out.println(clist.getLast());// 60
        clist.display();  // 10-->30-->40-->60-->go first 10
        clist.rotate();
        clist.display();

    }
}