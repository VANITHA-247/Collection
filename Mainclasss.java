package com.jspiders.collections;
import java.util.ArrayList;
import java.util.LinkedList;

public class Mainclasss {


        public static void main(String[] args) {
            System.out.println("Program start...");

            LinkedList a1 = new LinkedList();
            a1.add(10);
            a1.add(20);
            a1.add(30);//dupicate value allowed
            a1.add(30);
            a1.add(null);//multiple null value suported
            a1.add(40);
            a1.add(null);//null value support
            a1.add(50);

            System.out.println("a1 contain:"+a1.size());

            System.out.println(a1.get(0));

            int ub = a1.size();

            for(int i=0; i < ub; i++){
                System.out.println(a1.get(i));

            }

            System.out.println("program ends..");
        }
    }

