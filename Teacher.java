
public class Teacher //Creating a parent class with 6 attributes
{ 
    private int teacherid;
    private String teachername;
    private String address;                 //INSTANCE VARIABLES
    private String employmentstatus;
    private String workingtype;
    private int workinghour;
    
    public Teacher(int teacherid,String teachername,String address,String employmentstatus,String workingtype)//CONSTRUCTOR
    {
        this.teacherid=teacherid;
        this.teachername=teachername;
        this.address=address;
        this.employmentstatus=employmentstatus;
        this.workingtype=workingtype;  
    }//Using this to distinguish between instance and local variables
    
    public int getteacherid() //accessor method of teacherid
    {
        return this.teacherid;
    }
    
    public String getteachername() //accessor method for name
    {
        return this.teachername;
    }
    
    public String getaddress()//accessor method for address
    {
        return this.address;
    }
    
    public String getemploymentstatus()//accessor method for employmentstatus
    {
        return this.employmentstatus;
    }
    
    public String getworkingtype()//accessor method for workinghour
    {
        return this.workingtype;
    }
    
    public void setworkinghour(int workinghour)//setter method for workinghour
    {
        this.workinghour=workinghour;
    }
    
     public int getworkinghour()//accessor method for workinghour
    {
        return this.workinghour;
    }
    
    public String display() //Display method for printing values
    {
        String details="";
        details+=("Teacher name is "+ this.getteachername()+"\n");
        details+=("Teacher id is "+ this.getteacherid()+"\n");
        details+=("Address is "+ this.getaddress()+"\n");
        details+=("Working type is "+ this.getworkingtype()+"\n");
        details+=("Employment status is "+ this.getemploymentstatus()+"\n");
        
        if(this.getworkinghour()>=0)
        {
            details+=("Working hour is "+ this.getworkinghour()+"\n");
        }
        else
        {
            details+=("Working hour is not assigned\n"); 
        }
        return details;
    }
}
