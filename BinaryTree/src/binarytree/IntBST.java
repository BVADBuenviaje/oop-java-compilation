/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package binarytree;
import java.util.*;
public class IntBST {
    protected IntBSTNode root;

    public IntBST() {
        root = null;
    }

    protected void visit(IntBSTNode p) {
        System.out.print(p.key + " ");
    }

    public IntBSTNode search(int el) {
        return search(root, el);
    }

    public IntBSTNode search(IntBSTNode p, int el) {
        while (p != null) 
            if (el == p.key)
                return p;
            else if (el < p.key)
                p = p.left;
            else p = p.right;
        return null;
    }
    
    // This part of the code displays an error so we use another one. A modified one
    /*
    public void breadthFirst() {
        IntBSTNode p = root;
        Queue queue = new Queue();
        if (p != null) {
            queue.enqueue(p);
            while (!queue.isempty()) {
                p = (IntBSTNode) queue.dequeue();
                visit(p);
                if (p.left != null)
                    queue.enqueue(p.left);
                if (p.right != null)
                    queue.enqueue(p.right);
            }
        }
    }*/
    
    public void breadthFirst() {
        IntBSTNode p = root;
        Queue<IntBSTNode> queue = new LinkedList<>();
        if (p != null) {
            queue.add(p);
            while (!queue.isEmpty()) {
                p = queue.remove();
                visit(p);
                if (p.left != null)
                    queue.add(p.left);
                if (p.right != null)
                    queue.add(p.right);
            }
        }
    }

    public void preorder() {
        preorder(root);
    }

    protected void preorder(IntBSTNode p) {
        if (p != null) {
            visit(p);
            preorder(p.left);
            preorder(p.right);
        }    
    }

    public void inorder() {
        inorder(root);
    }

    protected void inorder(IntBSTNode p) {
        if (p != null) {
            inorder(p.left);
            visit(p);
            inorder(p.right);
        }
    }

    public void postorder() {
        postorder(root);
    }

    protected void postorder(IntBSTNode p) {
        if (p != null) {
            postorder(p.left);
            postorder(p.right);
            visit(p);
        }
    }

    public void iterativePreorder() {
        IntBSTNode p = root;
        Stack travStack = new Stack();
        if (p != null) {
            travStack.push(p);
            while (!travStack.isEmpty()) {
                p = (IntBSTNode) travStack.pop();
                    visit(p);
                if (p.right != null)
                    travStack.push(p.right);
                if (p.left  != null)
                    travStack.push(p.left);
            }
        }
    }

    public void iterativeInorder() {
        IntBSTNode p = root;
        Stack travStack = new Stack();
        while (p != null) {
            while (p != null) {                // stack the right child (if any)
                if (p.right != null)           // and the node itself when going
                    travStack.push(p.right);   // to the left;
                travStack.push(p);
                p = p.left;
            }
            p = (IntBSTNode) travStack.pop();  // pop a node with no left child
            while (!travStack.isEmpty() && p.right == null) { // visit it and all
                visit(p);                      // nodes with no right child;
                p = (IntBSTNode) travStack.pop();
            }
            visit(p);                          // visit also the first node with
            if (!travStack.isEmpty())          // a right child (if any);
                p = (IntBSTNode) travStack.pop();
            else
                p = null;
        }
    }


    public void iterativePostorder() {
        IntBSTNode p = root, q = root;
        Stack travStack = new Stack();
        while (p != null) {
            for ( ; p.left != null; p = p.left)
                travStack.push(p);
            while (p != null && (p.right == null || p.right == q)) {
                visit(p);
                q = p;
                if (travStack.isEmpty())
                    return;
                p = (IntBSTNode) travStack.pop();
            }
            travStack.push(p);
            p = p.right;
        }
    }

    public void MorrisInorder() {
        // Implement Morris inorder traversal here
    }

    public void insert(int el) {
        IntBSTNode p = root, prev = null;
        while (p != null) { // find a place for inserting new node
            prev = p;
            if (p.key < el)
                p = p.right;
            else
                p = p.left;
        }
        if (root == null) // tree is empty
            root = new IntBSTNode(el);
        else if (prev.key < el)
            prev.right = new IntBSTNode(el);
        else
            prev.left = new IntBSTNode(el);
    }

    public void deleteByMerging(int el) {
        // Implement delete by merging logic here
    }

    public void deleteByCopying(int el) {
        // Implement delete by copying logic here
    }

    public void balance(int[] data, int first, int last) {
        // Implement balance logic here
    }


}
