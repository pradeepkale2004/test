package com.abstraction;

abstract class Subject {
	 Subject() { 
	   System.out.println("Learning in department"); 
	 }
	   abstract void department();
	   abstract void syllabus();

	   void Learn(){
	       System.out.println("Preparing Right Now!");
	 }
	}

	class IT extends Subject {
	void syllabus(){
	 System.out.println("C , Java , C++");
	}
	void department() {
		System.out.println("Information Technoogy");
	}
	}
	class ECE extends Subject {
		void department() {
			System.out.println("Electronics and computer");
		}
		void syllabus() {
			System.out.println("python, DBMS, OS");
			
	}
}

public class Mycourse {
	 public static void main(String[] args) {
	     IT i1=new IT();
	       i1.department();
	       i1.syllabus();
	       i1.Learn();
	     
	     ECE e1= new ECE();
	     e1.department();
	     e1.syllabus();
	     e1.Learn();
	 }
}


