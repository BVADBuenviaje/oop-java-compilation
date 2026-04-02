/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buenviaje_activity_4;

public class IntSLList {
    protected IntSLLNode head, tail;
    
    public IntSLList () {
        head = tail = null;
    }
    
    public boolean isEmpty() {
        return head == null;
    }
    
    public void addToHead(int x) {
        head = new IntSLLNode(x, head);
        if (tail == null)
            tail = head;
    }
    
    public void addToTail(int x) {
        if (!isEmpty()) {
            tail.next = new IntSLLNode(x);
            tail = tail.next;
        } else head = tail = new IntSLLNode(x);
    }
    
    public int deleteFromHead() {
        int x = head.info;
        if (head == tail) 
            head = tail = null;
        else head = head.next;
        return x;
    }
    
    public int deleteFromTail() {
        int x = tail.info;
        if (head == tail)
            head = tail = null;
        else {
            IntSLLNode tmp;
            for (tmp = head; tmp.next != tail; tmp = tmp.next);
            tail = tmp;
            tail.next = null;
        }
        return x;
    }
    
    public void printAll() {
        for (IntSLLNode tmp = head; tmp != null; tmp = tmp.next)
            System.out.print(tmp.info + " ");       
    }
    
    public boolean isInList(int x) {
        IntSLLNode tmp;
        for(tmp = head; tmp != null && tmp.info != x; tmp = tmp.next);
        return tmp != null;
    }
    
    public void delete(int x) {
        if(!isEmpty())
            if (head == tail && x == head.info)
                head = tail = null;
            else if (x == head.info)
                head = head.next;
            else {
                IntSLLNode pred, tmp;
                for (pred = head, tmp = head.next; tmp != null && tmp.info != x; pred = pred.next, tmp = tmp.next);
                if (tmp != null) {
                    pred.next = tmp.next;
                    if (tmp == tail)
                        tail = pred;
                }
            }
    }
}
