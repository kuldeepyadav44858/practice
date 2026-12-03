// Hello printing
/*
// class Test{
// 	public static void main(String[] args){
// 	System.out.println("hello");
// 	}
// }
*/
//--------------------------------------------------------------------------------------------------------------------------------
// Print the sum of a and b 
/*
public class Test {
    public static void main(String[] args) {
        int a = 10,b = 20;
        int sum = a + b ;
        System.out.println("the sum of a and b is :- " +sum);
            }
}
*/
//-----------------------------------------------------------------------------------------------------------------------------
// Print the average of 5 numbers 
/*
public class Test {
	 public static void main(String[] args) {
		int a = 3, b = 6, c = 4, d = 3, e  = 6;
		int avg = (a+b+c+d+e)/5;
		System.out.println("The average is = " +avg); 
	} 
}
*/
//--------------------------------------------------------------------------------------------------------------------------
// print Grater in 2 no. 
/*
public class Test {
	public static void main(String[] args) {
		int a = 7 ,b = 8;
	     if (a>b) {
	      	System.out.print("a is greater");
	      } 
	      else{
	      	System.out.print("b is greater");
	      }
	}
}
*/
//-----------------------------------------------------------------------------------
//print number is odd or even.
/*
public class Test {
	public static void main(String[] args){
		int a = 8;
		if (a%2 == 0) {
			System.out.print("even");
		}
		else{
			System.out.print("odd");
		}
	}
}
*/
//-----------------------------------------------------------------------------------
//Percentage calculation based on marks
/*
public class Test {
	public static void main(String[] args){
		float phy = 32, che = 28, mat = 59;
		float sum, per, eng = 87, hin = 76;
		sum = (phy + che + mat + eng + hin)/500;
        per = sum * 100;
        System.out.println("Your percentage is = " +per);
	}
}
*/
//------------------------------------------------------------------------------------------------------
// print fail if any of sub marks is less than 33 otherwise calculate criteria based on the percentage 
/*
public class Test {
	public static void main(String[] args) {
		int S1=70,S2=56,S3=52,S4=35,S5=60;
         int sum, per;
            if(S1>=33 && S2>=33 && S3>=33 && S4>=33 && S5>=33){
                sum = S1 + S2 + S3 + S4 + S5;
                per = sum/5;
               if(per >= 80){
                System.out.print("Grade A+ ");
            	}
        		else if(per<=60 && per >= 40){
            	System.out.print("Grade B+ ");
        		}
        		else{
            	System.out.print("Grade C+ ");
       			 }
    		}
    			else{
       			 System.out.print("You Are FAIL");
    	}
	}
}
*/
//--------------------------------------------------------------------------------------
// check wheater the number is positive or not  
/*
public class Test {
   public static void main(String[] args) {
   	       int num = 5;
            if (num == 0) {
              System.out.print("Zero");
            }
             else if (num >0 ) {
             System.out.print("positive");
         }
           else{
            System.out.print("negative");
        }
      }
   }
*/
//------------------------------------------------------------------------------------------
// Check Eligibility of a person for voting
/*
public class Test{
	public static void main(String[] args) {
    int i = 28;
    if(i>=18){
      System.out.print("You Are Eligible to Vote");
    }
        else{
            System.out.print("You Are Not Eligible to Vote");
        }
	}
}
*/
//-------------------------------------------------------------------------------------
// Cheak wheater the year is leap or not 
/* 
public class Test {
	public static void main(String[] args) {
        int num = 2024;
    		if(num%400 == 0 ||(num%100 != 0 && num%4 == 0)){
        		System.out.print("Leap Year");
    		}
    		else{
       		    System.out.print("Not a Leap Year");
    		}
		}
	}
*/
//--------------------------------------------------------------------------------------
//
/*
 class Real{
	String name;
	String city;
	String mobile;
	String address;
	int pincode;

 public Real(String n,String c,String m,String a,int p){ // ye constructor h   
	name = n;
	city = c;
	mobile = m;
	address = a;
	pincode = p;

    } 

 public boolean equals(Object ob){
    	Real e = (Real)ob;
    	return e.name.equals(this.name)&&e.city.equals(this.city)&&e.mobile.equals(this.mobile)&&e.address.equals(this.address)&&e.pincode  == this.pincode;
    }
}

public class Test{
public static void main(String[] args) {
	Real r1 = new Real("kuldeep","Khargone","9009491533","Segaon",451442);
	Real r2 = new Real("kuldeep","Khargone","9009491533","Segaon",451442);

	   System.out.println(r1.equals(r2));
	}

    }
    // ye to string method ke liye .
     // Child ch =new  Child();
     //   System.out.println(ch.toString());
//   }
//}



class Child
{
	String name ="Arjun";
	String mob="65687678657";
	public String toString()
	{
		return  name+" "+mob;
	}
}
*/

//-----------------------------------------------------------------------------------------------------------------------
/*
class Std{
	String name,city;
	int roll;
	Std(String name,String city,int roll){
		this.name = name;
		this.city = city;
		this.roll = roll;
	}

	public boolean equals(Object ob){
		//return this.hashCode()==ob.hashCode();

		if(ob instanceof Std){
			Std s = (Std)ovb;
			return s.name.equals(this.name) && s.city.equals(this.city) && s.roll==this.roll;
		}
		else
			return false; 
	}

	public int hashCode(){
		return this.toString().hashCode();
	}
	public String toString(){
		return name+","+city+","+roll;
	}
}

class Test {
	public static void main(String[] args) {
		Std s1 = new Std ("abcd","indore",100);
		Std s2 = new Std ("abcd","indore",100);

		// System.out.println(s1.hashCode());
		// System.out.println(s1.hashCode());

		System.out.println(s1.equals(s2));
	}
	
}

*/
//-----------------------------------------------------------------------------------------------
