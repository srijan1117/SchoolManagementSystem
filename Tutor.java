
public class Tutor extends Teacher //creating child class with 5 attributes
{ 
    private double salary;
    private String specialization;
    private String academicqualification;
    private int performanceindex;
    private boolean iscertified;

    public Tutor(int workinghour,String workingtype,int teacherid,String teachername,String address,String employmentstatus,double salary,String specialization,String academicqualification,int performanceindex)//creating a constructor
    {
        super(teacherid,teachername,address,employmentstatus,workingtype);
        this.setworkinghour(workinghour);
        this.salary=salary;
        this.specialization=specialization;
        this.academicqualification=academicqualification;
        this.performanceindex=performanceindex;
    }

    public double getsalary() //accessor method for salary
    {
        return this.salary;
    }

    public String getspecialization()//accessor method for specialization
    {
        return this.specialization;
    }

    public String getacademicqualification()//accessor method for academic qualification
    {
        return this.academicqualification;
    }

    public int getperformanceindex()//accessor method for performanceindex
    {
        return this.performanceindex;
    }

    public boolean getiscertified()//accessor method for is certified
    {
        return this.iscertified;
    }

    public String setsalary(double salary, int performanceindex)//Setter method for setting salary according to given conditions
    {
        if(performanceindex > 5 && this.getworkinghour() > 20)
        {
            if(performanceindex <= 7)
            {
                this.salary= salary + (0.05*salary);
            }
            else if(performanceindex<=9)
            {
                this.salary=salary+(0.10*salary);
            }
            else
            {
                this.salary=salary+(0.20*salary);
            }
            this.iscertified=true;
            return ("Salary set successfully");
        }
        else if(performanceindex<=5)
        {
            return ("Performance index is not liabale");
        }
        else
        {
            return("working hour is not liable");
        }

    }

    public void removeTutor()//Method to remove tutor of conditions do not match
    {
        if(!iscertified)
        {
            this.salary=0;
            this.specialization="0";
            this.academicqualification="0";
            this.performanceindex=0;
            this.iscertified=false;
        }
    }

    public String display()//Display method to print out values
    {
        String details="";
        details+=super.display();
        
        details+=("Salary is "+this.getsalary());
        details+=("Specialization is "+this.getspecialization());
        details+=("Acaedmic qualification is "+this.getacademicqualification());
        details+=("Performance index is "+this.getperformanceindex());
        
        return details;
    }

  
}

