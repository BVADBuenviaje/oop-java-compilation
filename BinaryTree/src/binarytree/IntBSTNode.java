/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package binarytree;

public class IntBSTNode {
    protected int key;
    protected IntBSTNode left, right;
    public IntBSTNode() {
        left = right = null;
    }
    public IntBSTNode(int el) {
        this(el,null,null);
    }
    public IntBSTNode(int el, IntBSTNode lt, IntBSTNode rt) {
        key = el; left = lt; right = rt;
    }
}
 /*
 public class IntBST {
    protected IntBSTNode root;
    public IntBST() {
        root = null;
    }
 protected void visit(IntBSTNode p) {
 System.out.print(p.key + " ");
 }
 public IntBSTNode search(IntBSTNode p, int el) {
 return search(p, root);
 }
 public IntBSTNode search(IntBSTNode p, int el) { . . . } // Figure 6.9
 public void breadthFirst() { . . . }                      // Figure 6.10
 public void preorder() {
 preorder(root);
 }
 protected void preorder(IntBSTNode p) { . . . }      // Figure 6.11
 public void inorder() |
  inorder(root);
 }
 protected void inorder(IntBSTNode p) { . . . }           //  Figure 6.11
 public void postorder() {
 postorder(root);
 }
   protected void postorder(IntBSTNode p) { }         //  Figure 6.11
   public void iterativePreorder() { }           
   public void iterativeInorder() { }              
   public void iterativePostorder() { . . . }             
   public void MorrisInorder() { . . . }                  
   public void insert(int el) { . . . }                  
   public void deleteByMerging(int el) { . . . }         
   public void deleteByCopying(int el) { . . . }         
   public void balance (int date[], int first, int last)   

 }*/


