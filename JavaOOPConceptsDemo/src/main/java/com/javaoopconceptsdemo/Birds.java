package com.javaoopconceptsdemo;

//Parent class
class Birds {
 public  void fly() {
     System.out.println("birds can fly");
 }
 
 public void describe() {
     System.out.println("I am a bird");
 }
}


class Pigeon extends Birds {
 @Override
 public void fly() {
     System.out.println("Pigeon is regular bird");
 }
 
 @Override
 public void describe() {
     System.out.println("I am a pigeon");
 }
}


class Kite extends Birds {
 @Override
 public void fly() {
     System.out.println("Kite is high flying bird");
 }
 
 @Override
 public void describe() {
     System.out.println("I am a kite");
 }
}


class Kiwi extends Birds {
 @Override
 public void fly() {
     System.out.println("Kiwi is nonflying bird");
 }
 
 @Override
 public void describe() {
     System.out.println("I am a kiwi");
 }
}


