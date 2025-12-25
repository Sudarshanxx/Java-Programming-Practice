public  class LinkedList1{
public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int  size;

public void print(){
    if(head==null){
        System.out.println("LL is empty");
        return;
    }
    Node temp=head;
    while(temp!=null){
        System.out.print(temp.data+"-> ");
        temp=temp.next;
    }
    System.out.println("null");
}



public void reverse(){
    Node prev=null;
    Node curr=tail=head;
    Node next;
    while(curr!=null){
        next=curr.next;
        curr.next=prev;
        prev=curr;
        curr=next;
    }
    head=prev;
}
public void deleteNthNodeFromEnd(int n){
    //calculate size
    int sz=0;
    Node temp=head;
    while(temp!=null){
        temp=temp.next;
        sz++;

    }
    if(n==sz){
        head=head.next; //removeFirst
        return;
    }
    //sz-n
    int i=1;
    int iToFind=sz-n;
    Node prev=head;
    while(i<iToFind){
        prev=prev.next;
        i++;
    }
    prev.next=prev.next.next;
    return;
}

//slow-fast Approach
private Node findMid(Node head){//helper
Node slow=head;
Node fast=head;
while(fast!=null && fast.next!=null){
    slow =slow.next;  //+1
    fast=fast.next.next;  //+2

}
return slow;  //slow is my midNode;
}

public boolean checkPalindrome(){
    if(head==null || head.next==null){
        return true;
    }

// step1 -find mid
Node midNode=findMid(head);

//step2 -reverse 2 nd half
Node prev =null;
Node curr=midNode;
Node next;
while(curr!=null){
    next= curr.next;
    curr.next=prev;
    prev=curr;
    curr=next;

}
Node right=prev ;// right half head;
Node left= head;

//steps-2 check left half& right half
while(right !=null){
    if(left.data!= right.data){
        return false;
    }
    left =left.next;
    right=right.next;
}
return true;
}

 public static void main(String args[]){
    LinkedList ll=new LinkedList();
     ll.addlast(1);
     ll.addlast(2);
     ll.addlast(2);
     ll.addlast(1);
    
    ll.print();
    System.out.println(ll.checkPalindrome());
}
}
