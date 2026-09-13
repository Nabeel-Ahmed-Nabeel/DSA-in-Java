package com.Nabeel_Ahmed_Nabeel.Linked_Lists;


import java.util.Scanner;

public class SinglyLinkedList {

    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    //private int size;
    private Node head;
    private int data;
   
    public void get(){
        var sc = new Scanner(System.in);
        System.out.println("Enter your choice");
        System.out.println("1. Add element at front");
        System.out.println("2. Add element at last");
        System.out.println("3. Remove an element");
        System.out.println("4. Search an element for presence");
        System.out.println("5. Print the List");
        byte ch = sc.nextByte();
        if(ch<6 && ch==5){
            this.Print();
        }
        else if(ch<6 && ch!=5){
            System.out.println("Enter the data to be operated on");
            int d = sc.nextInt();
            this.data = d;
            switch(ch){
                case 1:
                    this.addFirst();
                    break;
                case 2:
                    this.addLast();
                    break;
                case 3:
                    this.Remove();
                    break;
                case 4:
                    if(this.isPresent()){
                        System.out.println("Element present");
                    }
                    else{
                        System.out.println("Element not present");
                    }
                    break;
                default:
                    break;
            }
        }
        System.out.println("Do you want to continue (Y/N)");
        String s = sc.next();
        if(s.equalsIgnoreCase("y")){
            this.get();
        }
        sc.close();
    }
    public SinglyLinkedList (){
        //this.size = 0;
        this.data = 0;
    }
    
    public void addLast(){
        if(this.isPresent()){
            System.out.println("Element already exists in list");
            return;
        }
        Node newNode = new Node(data);
        
        if(head==null){
            head = newNode;
            //size++;
            return;
        }

        Node currNode = head;
        while(currNode.next != null){
            currNode = currNode.next;
        }
        currNode.next = newNode;
        //size++;
    }
    public void addFirst(){
        if(this.isPresent()){
            System.out.println("Element already exists in list");
            return;
        }
        Node newNode = new Node(data);

        newNode.next  = head;
        head = newNode;
    }
    public void Remove(){
        if(!(this.isPresent())){
            System.out.println("Element doesn't exist in list");
            return;
        }
        if(head != null && head.data == this.data){
            head = head.next;
            return;
        }
        Node currNode = head;
        while(currNode != null && currNode.next!=null){
            if(currNode.next.data == this.data){
                currNode.next = currNode.next.next;
                break;
            }
            currNode = currNode.next;
        }
    }
    public void Print(){
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }
        System.out.println("null");
    }
    public boolean isPresent(){
        boolean pres = false;
        Node currNode = head;
        while(currNode != null){
            if(currNode.data == this.data){
                pres = true;
                break;
            }
            currNode = currNode.next;
        }
        return pres;
    }
    public static void main(String[] args){
        SinglyLinkedList  obj = new SinglyLinkedList ();
        obj.get();
    }
}
