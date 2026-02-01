package com.swapnil.xyz;

public class test extends testtt {
    public static void main(String[] args) {

     test obj = new test();
     obj.me();
    }
    @Override
    void me()
    {
        System.out.println("hello");
    }
}

abstract class testtt{
    abstract void me();
}
interface abc{
    void mmmm();
}
