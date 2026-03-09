package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
         Reverse c= new Reverse();
         String str="Java";
         String reversedStr=c.reversedString(str);
         System.out.println("Reversed String:"+reversedStr);
    }
}