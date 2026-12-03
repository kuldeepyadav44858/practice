// class Demo{
// 	public static void main(String[] args) {
// 		String s = "hello hi how are you?";

		// String s1 = s.substring(0,7);// ye string me se hame kaha se kaha tk part print karna h uske liye.
		// System.out.println(s1);

        //ek or hota h indexOf(); karke usko padna h 
		// char ch[] = s.toCharArray(); string ko array me convert karta h . 
		// string is a immutable object.immutable means (not changable).

		// char ch = s.charAt(10);// ye kisi specific character ko print karwane liye h.
		// System.out.print(ch);

		// convert string to array 
		// char ch[] = s.toCharArray();
		// ch[1] = 'a';
		// s = new String
//}
//------------------------   --------------------------------------------------------
//Q Print reverse every word of a string 
/*
 public class Demo{
     public static void main(String[] args) {
     	
     	String s = "Hello hi how are you?";
     	String s1 = "";
     	for(int i = 0;i<s.length();i++){
     		s1 = s.charAt(i)+""+s1;
     	}
     	System.out.println(s1);
     }
 }	
	*/
//---------------------------------------------------------------------------------
//Q print Reverse  word of string 
//example :- Hello hi how are you?
//           you? are how hi Hello
/*
 public class Demo{
     public static void main(String[] args) {
     	
     	String s = "Hello hi how are you?";  
     	System.out.println(s);
     	s = revWord(s);
     	System.out.println(s);
     }
     public static String revWord(String str){
     	String s[] = str.split(" ");

     	int si = 0,li = s.length-1;
     	//reverse string 
     	//agar reverse nahi bhi kare to bhi chal jayega pr niche change karna padega 
     	while (si<li) {
     		String t = s[si];
     		s[si] = s[li];
     		s[li] = t;

     		si++;
     		li--;
     	}
     	String s1 = "";
     	for (int i = 0;i<s.length;i++) {
     		// agar upar reverse kar diya to ye aagega 
     		s1 = s1+s[i]+" ";
     		// agar upar reverse nahi kiya to yaha ese hogi.
     		//s1 = s[i]+" "+s1;
     	}
     	return s1;
     }
 }	
*/
//--------------------------------------------------------------------------------------
// Print only vowels consonents and symbols.
/*
public class Test{
	public static void main(String[] args) {
		int v = 0,c = 0,s = 0;
		String str = "Hello How are you?";
		String s1 = str.toLowerCase();
		System.out.println(str);
		for(int i = 0;i<s1.length();i++){
     	if (s1.charAt(i) == 'a'||s1.charAt(i) == 'e' ||s1.charAt(i) == 'i' ||s1.charAt(i) == 'o'||s1.charAt(i) == 'u') {
     		v++;
     	}
        else if(s1.charAt(i)>= 97 && s1.charAt(i)<=122){
        	c++;
        }
        else{
        	s++;
        }
     }
   System.out.println("vowels: "+v); 
   System.out.println("consonents: "+c);
   System.out.println("Symbols: "+s);
}
}
*/
//-----------------------------------------------------------------
// Compare two Strings with the help of equals method
/*
 class Emp{
		 String name;
		 String id ;
		 String city ;
		 String mobile ;
          int salary ;
	
        public Emp(String nme,String ids,String cty,String mob,int sal){
        	name = nme;
        	id = ids;
        	city = cty;
        	mobile = mob;
        	salary = sal;
        }
          

          public boolean equals(Object ob){
		Emp e = (Emp)ob;
		return e.name.equals(this.name) && e.id.equals(this.id) && e.city.equals(this.city) && e.mobile.equals(this.mobile) && e.salary == this.salary; 
	}
}
public class Demo{
	public static void main(String[] args) {
		 Emp emp1 = new Emp("kuldeep","d101","Indore","9667484758",12000);
		 Emp emp2 = new Emp("kuldeep","d101","Indore","9667484758",12000);

		System.out.println(emp1.equals(emp2));
	}
}
*/
//------------------------------------------------------------------------------------------------------------------------------

// Inheritence concepts 

//------------------------------------------------------------------------------------------------------------------------------
// parent and child class code 
/*
class Parent{
	public void m1(){
		System.out.println("Parent m1");
	}
	public void m2(){
		System.out.println("Parent m2");
	}
}

class Child extends Parent{
	public void m3(){
		System.out.println("Child m3");
	}
	public void m4(){
		System.out.println("Child m4");
	}
}

class Demo{
	public static void main(String args[]){
		// Parent p = new Parent();
		// Child c = new Child();

// yaha ham child ke objects ko call kar rahe h jisme already parent class ke object aa gaye h 
	/*
		Child p = new Child ();
		p.m1();
		p.m2();
		p.m3();
		p.m4();
		*/

		// yaha pr ek concept h 
          // pehle variable ka type check karega execution time pe or uske bad run time pe object ke basis pr child class me jayega or check karega agar object dono mil gaye child me hi to return kar dega nahi to uske bad vo parent class me jayega .
          /*
          Parent p = new Child();
          p.m1();
          p.m2();
          
    
		   Parent p = new Parent();
         // yaha pr ham print karenge to className@hashcode aayega 
          System.out.println(p);
          // toString ka use ham className@hashcode se bachne ke liye use karte h ye directly jesse println me by default call kar sakte h ya isse ham kisi variable me store kar ke bhi use kar sakte h .
          System.out.println(p.toString());
//	}
//}
*/

//---------------------------------------------------------------------------------------------
 // Interface concepts 
/*
interface Demo{
	int a=10,b=20;
 static{// Interface me ham static ka direct use nahi kar sakte.

 }
}

class Test {
	public static void main(String[] args) {
		
	}
}
*/

//---------------------------------------______________-----------------------------------------
// CONSTRUCTOR

// object ke data member ko initilize karne ke liye ham use karte h . 
// constructor call kab hoga :- jitni bar object banayenge utni bar call hoga or ye automatic hi call hoga . 
// non static or constructor dono jitni bar banenge utni bar call honge. 
// ye niche 0 argument constuctor ka example h . 
// agar hamne ek bhi contructor bana diya to default connstuctor call nahi hota .
// kisi bhi class me ham 1 se jayda constuctor bana sakte h .
// Same constructor ke andar re ke ham dusre constructor ko call karte h to usse chainning constructor kahte h.

/*
 class Demo{
 	int a,b;// ye non-static type ke h . to iske jitne bar object banayenge to utni copy banegi.
 	static int c; // ye static h to iski copy sirf ek hi banegi heap me  // static block sabse pehle store hote h top to bottom approach use karta h or uske bad vo main me jata h . 
 	Demo(){
 		System.out.println("constructor");
 	}
 	{
 		System.out.println("non static block");
 	}
 } 
 class Test{
 	public static void main(String[] args) {
 		Demo d1 = new Demo();
 		Demo d2 = new Demo();
 		Demo d3 = new Demo();
 	}
 }
*/
 
// -----------------------------------------------------------------------------------------------
// copy constuctor :- essa constuctor jo kisi another object ki value ko copy kare .
/*
class Demo{
 	int a,b;
 	static int c;   
 	Demo(int a,int b){
 		this.a = a;
 		this.b = b;
 	}
 	public Demo(Demo d){ 
           this.a = d.a;
           this.b = d.b;
 	}
 }
 class Test{
 	public static void main(String[] args) {
 		Demo d1 = new Demo(10,20);
 		System.out.println(d1.a);
 		System.out.println(d1.b);

 		Demo d2 = new Demo(d1);
 		System.out.println(d2.a);
 		System.out.println(d2.b);
 	}
 }
 */

//--------------------------------------------------------------------------------------------------------

// non final method adstract bhi ho sakti h or nahi bhi ho sakti. 
// normal method ko ham non final method bhi bol sakte h . 
// class me jitne bhi non static members hote h ex non static block, non - static method ,constuctor , data member - instance member - object member // ye object ke andar hote h .
// Static member :- Static Variable , static method ,static bloack
//: static member never participate in object  
// 

// ye sirf practice kari thi 
/*
class Car{
	String color;
	int model;	
}
class Demo{
	public static void main(String[] args) {
		// Car car1 = new Car();
		// car1.color="red";
		// car1.model=2023;

		// Car car2 = new Car();
		// car2.color="yekllo";
		// car2.model=2024;

		// System.out.println(car1.color);
		// System.out.println(car1.model);
		// System.out.println(car2.color);
		// System.out.println(car2.model);

		Child e = new Child();
		System.out.println(e.x);
		e.Method();
		System.out.println(e.y);
	    Parent p = new Child();
	    System.out.println(p.x);

	}
}
class Parent{
	int x = 10;
	public void Method(){
		System.out.println("Hello");
	}
}

class Child extends Parent{
      int y = 20;
}
*/


/*
Super and this Keyword 

class Parent{
       Parent(){
       	System.out.println("Zero args");
       }
       Parent(int a){
       	System.out.println("params");
       }
}

class Child extends Parent{
      Child(){
      	System.out.println("Child constructor 0 args");
      }
      Child(int a){
      	System.out.println("Child constructor : int");
      }
}

class Demo{
	public static void main(String[] args) {
		Parent d = new Child(10);
	}
}
*/


public class Demo{
	public void doit(){
	}
	public String doit(){
		return "a";
	}
	public double doit(int x){
		return 1.0;
	}
}