class MyLinkedList {
    int val;
    MyLinkedList next;
    MyLinkedList head;

    public MyLinkedList() {
        head=null;
    }

    public MyLinkedList(int val) {
        this.val=val;
    }

    public int get(int index) {
        MyLinkedList temp=head;
        for(int i=0;i<index;i++) {
            if(temp==null) return -1;
            temp=temp.next;
        }
        if(temp==null) return -1;
        return temp.val;
    }

    public void addAtHead(int val) {
        MyLinkedList newnode=new MyLinkedList(val);
        newnode.next=head;
        head=newnode;
    }

    public void addAtTail(int val) {
        MyLinkedList newnode=new MyLinkedList(val);
        if(head==null) {
            head=newnode;
            return;
        }
        MyLinkedList temp=head;
        while(temp.next!=null) {
            temp=temp.next;
        }
        temp.next=newnode;
    }

    public void addAtIndex(int index,int val) {
        if(index<0) return;
        if(index==0) {
            addAtHead(val);
            return;
        }
        MyLinkedList temp=head;
        for(int i=0;i<index-1;i++) {
            if(temp==null) return;
            temp=temp.next;
        }
        if(temp==null) return;
        MyLinkedList newnode=new MyLinkedList(val);
        newnode.next=temp.next;
        temp.next=newnode;
    }

    public void deleteAtIndex(int index) {
        if(index<0 || head==null) return;
        if(index==0) {
            head=head.next;
            return;
        }
        MyLinkedList temp=head;
        for(int i=0;i<index-1;i++) {
            if(temp==null) return;
            temp=temp.next;
        }
        if(temp==null || temp.next==null) return;
        temp.next=temp.next.next;
    }
}
