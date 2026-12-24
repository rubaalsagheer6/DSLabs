package Singlelinkedlist;

public class Singlelinkedlist<E> {

    private node<E> head=null;
    private node<E> tail=null;
    private int size=0;

    //دوال مساعدة :
    public int size(){
        return size;
    }

    public boolean isempty(){
        return  size()==0;
    }

    public void addfrist(E data){
        node<E> newnode=new node(data,head);
        head=newnode;
        if (isempty())
            head=tail;


        size++;
    }

    public E getfrist(){
        if(isempty())
            return null;
        return head.getData();
    }
    public E removefrist(){
        E delete = head.getData();
        head=head.getNext();
        size--;
        if (isempty())
            tail=head;
        return delete;
    }

    public void addlast(E data){
        node<E> newnode=new node(data,null);
        if (isempty())
            head=newnode;
        else
            tail.setNext(newnode);
        tail=newnode;
        size++;

    }

    public E getlast(){
        if(isempty())
            return null;
        return tail.getData();
    }

    public E removelast(){
        if(isempty())return null;

        E delete = tail.getData();


        if(tail==head){
            head=null;
            tail=null;
        }

        else {
            node<E> temp=head;
            while (temp.getNext()!=tail){
                temp=temp.getNext();
            }
            temp.setNext(null);
            tail=temp ;
        }
        size--;
        return delete;
    }

    public  void addatposition(E data , int position){
        if(position<0 || position>size+1)
            throw new IllegalArgumentException("invaild position ");

        node<E> newnode=new node(data , null);
        node<E> temp=head;
        int count=1;
        while (count<position-1){
            temp=temp.getNext();
            count++;
        }
        newnode.setNext(temp.getNext());
        temp.setNext(newnode);

        if(newnode.getNext()==null)
            tail=newnode;
        size++;
    }

    public void display(){
        node<E> temp=head;
        while(temp!=null){
            System.out.print(temp.getData()+"--->");
            temp=temp.getNext();
        }
        System.out.println("null \n");
    }






    class node<E> {
        private E data;
        private node<E> next;

        public node(E data, node<E> next) {
            this.data = data;
            this.next = next;
        }

        public E getData() {
            return data;
        }

        public void setData(E data) {
            this.data = data;
        }

        public node<E> getNext() {
            return next;
        }

        public void setNext(node<E> next) {
            this.next = next;
        }
    }


}



