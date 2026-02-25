/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.area;

/**
 *
 * @author luten
 */
public class Area {


    public static void main(String[] args) {
     Calculate on=new Calculate();
     on.add(1,2);
     on.subtract(1,2);
    }
}

 class Calculate{
    public int add(int a,int b){
        return a+b;
    }
    public int subtract(int a,int b){
        return a-b;
    }
}



