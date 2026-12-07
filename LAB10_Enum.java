import java.util.Scanner;

enum result {PASS,ABSENT,FAIL}

class student{
   String name,USN;
   Integer marks;
   result status;
   
   void CalculateResult(){
    if(marks==-1){
    status =result.ABSENT;
    }else if(marks > 40){
    status =result.PASS;
    }else {
    status =result.FAIL;
    }
  }    
  
  void display(){
   System.out.println("NAME:"+name);
   System.out.println("USN:"+USN);
   System.out.println("MARKS:"+marks);
   System.out.println("RESULT :"+status);
   System.out.println();
   }
 }
 
 public class LAB10_Enum{
   public static void main(String[] args){
     Scanner sc= new Scanner(System.in);
     
     student s =new student();
     
      System.out.print("Enter your name:");
      s.name=sc.nextLine();
      
      System.out.print("Enter your USN:");
      s.USN=sc.nextLine();
      
      System.out.print("Enter your marks:");
      int m=sc.nextInt();
      
      s.marks=m;
      
      int marks=s.marks;
      
      System.out.println("CALCULATED MARKS:"+marks);
      s.CalculateResult();
      s.display();
      sc.close();
      
      }
    }
      
    
      
      

     
     
     
   
   