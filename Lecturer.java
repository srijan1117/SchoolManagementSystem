 public class Lecturer extends Teacher //child class of Teacher
{
   private String department;   //INSTANCE VARIABLES
   private int yearsofexperience;
   private int gradedscore;
   private boolean hasgraded;
   
   public Lecturer(int gradedscore,String department,int yearsofexperience,int teacherid,String teachername,String workingtype,String employmentstatus,String address,int workinghour)//CONSTRUCTOR for initializing instane varibales
   {
       super(teacherid,teachername,workingtype,employmentstatus,address);
       this.setworkinghour(workinghour);
       this.department=department;
       this.yearsofexperience=yearsofexperience;
       this.gradedscore=gradedscore;
       this.hasgraded=false;
   }
   
   public String getdepartment()//accessor method for department
   {
       return this.department;
   }
   
   public int getyearsofexperience()//accessor method for yearsofexperience
   {
       return this.yearsofexperience;
   }
   
   public boolean gethasgraded()
   {
       return this.hasgraded;//accessor method for hasgraded
   }
   
   public void setgradedscore(int gradedscore)//mutator method for gradedscore
   {
       this.gradedscore=gradedscore;
   }
   
      public int getgradedscore()//accesor method for gradedscore
   {
       return this.gradedscore;
   }
   
   public String gradeassignment(int gradedscore,String department,int yearsofexperience)
   {
       if((yearsofexperience>=5) && (department.equals(this.department) ))//checking given condition
       {
           this.setgradedscore(gradedscore);
           this.hasgraded=true;
           if(gradedscore>=70)
           {
               return "Grade obtained is A";
           }
           else if(gradedscore>=60)
           {
               return "Grade obtained is B";
           }
           else if(gradedscore>=50)
           {
               return "Grade obtained is C";
           }
           else if(gradedscore>=40)
           {
               return "Grade obtained is D";
           }
           else
           {
               return "Grade obtained is E";
           }
             
        }
        else if(yearsofexperience<=5)
        { 
            return "Years of experience is not liable";
        }
        else
        {
            return "Departments do not match";
        }
       

    }
   public String display()//method overriding 
       {
           String details="";
           
           details += super.display();//displays values 
           details += ("Department is "+this.department+"\n");
           details += ("Years of experience is "+this.yearsofexperience+"\n");
           details += ("Graded Score is "+this.gradedscore+"\n");
           if(!hasgraded)
           {
               details+=("Not yet graded\n");
           }
           return details;
       }
}
   

