import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class TeacherGUI{
    private JFrame homeFrame,addTeacherFrame,gradeAFrame,setSalaryFrame,removeTutorFrame;
    private JPanel homePanel,addLecturerPanel,addTutorPanel,gradeAPanel;
    private JLabel teacherGUI,addLecturerTitle,lecturerID,lecturerName,lecturerAddress,lecturerWT,lemployST,lecGradedSc,lYearsoe,tutorID,tutorName,tutorAddress,tutorWT,temploySt,tworkinghour,tutorSalary,tutorSpec,tutorQuali,tutorPerfIn,gradeTeachId,gradeGradedSc,gradeDepart,yearOfExp,gradeTitle,setSalaryTitle,setSalaryTeachID,setSalNewSal,setPerformance,removeTeacherTitle,removeTeacherId,departmentLec,workHourLec;
    private JTextField lecturerIdTxt,lecturerNameTxt,lecturerAddressTxt,lecturerWTtxt,lemploySTtxt,lecGradedScTxt,lYearsoeTxt,tutorIdTxt,tutorNameTxt,tutorAddTxt,tutorWtTxt,temployStTxt,tworkinghourTxt,tutorSalaryTxt,tutorSpecTxt,tutorQualiTxt,tutorPerfInTxt,gradeTeachIdTxt,gradeGradedScTxt,gradeDepartTxt,yearOfExpTxt,setSalTeachIDTxt,setSalNewSalTxt,setPerformanceTxt,removeTeacherIdTxt,departmentLecTxt,workHourLecTxt;
    private JButton addTeacher,grade,editTutor,addLecturer,addTutor,setSalary,removeTutor,uAddLecturer,uAddTutor,displayTutor,clearTutor,clearLecturer,displayLecturer,gradeBtn,SetNewSalary,remBtn,addInfoLec,addInfoTut;
    private JTextPane textpane;
    private JScrollPane scrollpane;

    ArrayList<Teacher> TeacherArray = new ArrayList<Teacher>();
    public TeacherGUI(){
        homeFrame = new JFrame("Home Frame");//Home frame with all the buttons
        homeFrame.setTitle("Teacher GUI");
        homeFrame.setSize(420,420);

        homePanel = new JPanel(new GridBagLayout());//home panel with gridbag layout
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.insets = new Insets(10, 10, 10, 10);//padding of 10 top bottom left right

        teacherGUI = new JLabel("Teacher GUI");//Title of home frame

        constraints.gridx = 0;
        constraints.gridy = 0;
        homePanel.add(teacherGUI,constraints);

        addTeacher = new JButton("Add teacher");//Add teacher button

        constraints.gridx=0;
        constraints.gridy=1;
        homePanel.add(addTeacher,constraints);

        grade = new JButton("Grade Assignment");//Grade button

        constraints.gridx=0;
        constraints.gridy=2;
        homePanel.add(grade,constraints);

        editTutor = new JButton("Edit Tutor");//Edit Tutor Button

        constraints.gridx=0;
        constraints.gridy=3;
        homePanel.add(editTutor,constraints);

        setSalary=new JButton("Set salary");//Set Salary Button
        constraints.gridx=0;
        constraints.gridy=4;
        homePanel.add(setSalary,constraints);

        removeTutor=new JButton("Remove Tutor");//Remove Tutor Button

        constraints.gridx=0;
        constraints.gridy=5;
        homePanel.add(removeTutor,constraints);

        homeFrame.add(homePanel,BorderLayout.CENTER);//Adding home panel to the home frame

        addTeacherFrame = new JFrame("Add Frame");//new frame for adding tutor or lecturer
        addTeacherFrame.setTitle("Add Teacher");
        addTeacherFrame.setSize(700,500);
        addTeacherFrame.setLayout(null);

        addLecturerPanel= new JPanel(null);//lecturer panel with null layout 
        addLecturerPanel.setBounds(0,80,700,420);

        uAddLecturer=new JButton("Add a Lecturer");//Add lecturer button;
        uAddLecturer.setBounds(150,30,140,30);
        addTeacherFrame.add(uAddLecturer);

        uAddTutor= new JButton("Add a Tutor");//add tutor button
        uAddTutor.setBounds(400,30,140,30);
        addTeacherFrame.add(uAddTutor);

        lecturerID = new JLabel("Teacher ID");//TeacherId label
        lecturerID.setBounds(20,20,100,30);
        lecturerIdTxt = new JTextField();//TextField of Teacher IF
        lecturerIdTxt.setBounds(110,20,200,30);

        addLecturerPanel.add(lecturerID);
        addLecturerPanel.add(lecturerIdTxt);

        lecturerName = new JLabel("Teacher Name");//Teacher name Label
        lecturerName.setBounds(20,70,100,30);
        lecturerNameTxt = new JTextField();//TextField of Teacher Name
        lecturerNameTxt.setBounds(110,70,200,30);

        addLecturerPanel.add(lecturerName);
        addLecturerPanel.add(lecturerNameTxt);

        lecturerAddress = new JLabel("Address");//Address Label 
        lecturerAddress.setBounds(20,120,200,30);
        lecturerAddressTxt=new JTextField();//TextField of Address
        lecturerAddressTxt.setBounds(110,120,200,30);

        addLecturerPanel.add(lecturerAddress);
        addLecturerPanel.add(lecturerAddressTxt);

        lecturerWT= new JLabel("Working Type");//workingttype LAbel
        lecturerWT.setBounds(20,170,200,30);
        lecturerWTtxt=new JTextField();//WorkingType Textfield
        lecturerWTtxt.setBounds(110,170,200,30);

        addLecturerPanel.add(lecturerWT);
        addLecturerPanel.add(lecturerWTtxt);

        lemployST=new JLabel("Employment Status");//employment Status label
        lemployST.setBounds(350,20,200,30);
        lemploySTtxt=new JTextField();//TextField of employment status
        lemploySTtxt.setBounds(480,20,200,30);

        addLecturerPanel.add(lemployST);
        addLecturerPanel.add(lemploySTtxt); 

        lecGradedSc= new JLabel("Graded Score");//graded score Label
        lecGradedSc.setBounds(350,70,200,30);
        lecGradedScTxt=new JTextField();//gradedscore TextField
        lecGradedScTxt.setBounds(480,70,200,30);

        addLecturerPanel.add(lecGradedSc);
        addLecturerPanel.add(lecGradedScTxt);

        lYearsoe= new JLabel("Years Experience");//years of experience label
        lYearsoe.setBounds(350,120,200,30);
        lYearsoeTxt= new JTextField();//textfield of years of experience
        lYearsoeTxt.setBounds(480,120,200,30);

        addLecturerPanel.add(lYearsoe);
        addLecturerPanel.add(lYearsoeTxt);

        departmentLec= new JLabel("Department");//years of department label
        departmentLec.setBounds(350,170,200,30);
        departmentLecTxt = new JTextField();//textfield of department
        departmentLecTxt.setBounds(480,170,200,30);

        addLecturerPanel.add(departmentLec);
        addLecturerPanel.add(departmentLecTxt);

        workHourLec = new JLabel("Working Hour");//workinghour label
        workHourLec.setBounds(20,220,200,30);
        workHourLecTxt= new JTextField();//workinghour textfield
        workHourLecTxt.setBounds(110,220,200,30);

        addLecturerPanel.add(workHourLec);
        addLecturerPanel.add(workHourLecTxt);

        clearLecturer= new JButton("Clear");//clear button which clears all the text field
        clearLecturer.setBounds(150,300,120,30);

        addLecturerPanel.add(clearLecturer);

        displayLecturer= new JButton("Display");//Displays the information
        displayLecturer.setBounds(290,300,120,30);

        addLecturerPanel.add(displayLecturer);

        addInfoLec= new JButton("Add");//Adding the information to the arraylist
        addInfoLec.setBounds(430,300,120,30);

        addLecturerPanel.add(addInfoLec);// All the textfields of Lecturer Panel ends Here

        clearLecturer.addActionListener(new ActionListener() //This Action Listener Clears the input value that is typed for add a lecturer
            {
                public void actionPerformed(ActionEvent clearlecturer)
                {
                    JOptionPane.showMessageDialog(addLecturerPanel, "Your data will be removed!!", "Clear", JOptionPane.WARNING_MESSAGE);//Display a warning message diagouge when clear button is clicked

                    //Clears the text field 
                    lecturerIdTxt.setText("");
                    lecturerNameTxt.setText("");
                    lecturerAddressTxt.setText("");
                    lecturerWTtxt.setText("");
                    lemploySTtxt.setText("");
                    lecGradedScTxt.setText("");
                    lYearsoeTxt.setText("");
                    departmentLecTxt.setText("");
                    workHourLecTxt.setText("");
                }
            });

        addInfoLec.addActionListener(new ActionListener() //This Action Listener adds the input value of lecturer or detects error and shows appropriate according to the value given
            {
                public void actionPerformed(ActionEvent addlec)
                {
                    try{
                        //Check if any textfields are empty
                        if(lecturerIdTxt.getText().equals("") || lecturerNameTxt.getText().equals("") || lecturerAddressTxt.getText().equals("") || lecturerWTtxt.getText().equals("") || lemploySTtxt.getText().equals("") || lecGradedScTxt.getText().equals("") ||lYearsoeTxt.getText().equals("") ||departmentLecTxt.getText().equals("") ||workHourLecTxt.getText().equals("")){
                            JOptionPane.showMessageDialog(addLecturerPanel, "Empty fields detected!!", "Error", JOptionPane.WARNING_MESSAGE);//run if any found empty
                        }
                        else{
                            int LecCheck=(int)Double.parseDouble(lecturerIdTxt.getText());//Parse into int values
                            boolean idFound=false;

                            for(Teacher lecturer:TeacherArray){//Check if the lecturerID already exists
                                if((lecturer.getteacherid()==LecCheck) && (lecturer instanceof Lecturer)){
                                    JOptionPane.showMessageDialog(addLecturerPanel, "Lecturer Id already exists!!", "Error", JOptionPane.WARNING_MESSAGE);    
                                    idFound=true;
                                    break;
                                } 
                            }
                            if(idFound==false){
                                //Extract value to create an object                                                               
                                int no1= (int)(Double.parseDouble(lecturerIdTxt.getText()));
                                int no2= (int)(Double.parseDouble(lecGradedScTxt.getText()));
                                int no3= (int)(Double.parseDouble(lYearsoeTxt.getText()));
                                int no4= (int)(Double.parseDouble(workHourLecTxt.getText()));
                                String no5=lecturerNameTxt.getText();
                                String no6=lecturerAddressTxt.getText();
                                String no7=lecturerWTtxt.getText();
                                String no8=lemploySTtxt.getText();
                                String no9=departmentLecTxt.getText();

                                TeacherArray.add(new Lecturer(no2,no9,no3,no1,no5,no7,no8,no6,no4));

                                JOptionPane.showMessageDialog(addLecturerPanel, "Added Successfully");//ADDING SUCCESSFULLY MESSAGE SHOWN AFTER ADDING
                                //clearing the textfields
                                lecturerIdTxt.setText("");
                                lecturerNameTxt.setText("");
                                lecturerAddressTxt.setText("");
                                lecturerWTtxt.setText("");
                                lemploySTtxt.setText("");
                                lecGradedScTxt.setText("");
                                lYearsoeTxt.setText("");
                                departmentLecTxt.setText("");
                                workHourLecTxt.setText("");
                            }
                        }
                    }catch(NumberFormatException numEx){
                        //Handle number format exception
                        JOptionPane.showMessageDialog(addLecturerPanel, "Number Format Exeption");//NUMBER FORMAT EXCEPTION IS CARRIED OUT WHEN DATATYPE IS ALTERED
                    }                

                }
            });

        displayLecturer.addActionListener(new ActionListener()
            {
                public void actionPerformed(ActionEvent displayLecturer){
                    String details="";
                    for (Teacher lecturer:TeacherArray){
                        if(lecturer instanceof Lecturer){
                            details+=lecturer.display()+"\n\n";
                        }
                    }
                    JOptionPane.showMessageDialog(addTeacherFrame,details);
                }
            } );            

        addTutorPanel= new JPanel(null);//Panel for adding tutor with Null Layout
        addTutorPanel.setBounds(0,80,700,420);

        tutorID=new JLabel("Teacher ID");
        tutorID.setBounds(20,20,100,30);
        tutorIdTxt=new JTextField();
        tutorIdTxt.setBounds(110,20,200,30);

        addTutorPanel.add(tutorID);
        addTutorPanel.add(tutorIdTxt);

        tutorName=new JLabel("Teacher Name");
        tutorName.setBounds(20,70,100,30);
        tutorNameTxt=new JTextField();
        tutorNameTxt.setBounds(110,70,200,30);

        addTutorPanel.add(tutorName);
        addTutorPanel.add(tutorNameTxt);

        tutorAddress= new JLabel("Address");
        tutorAddress.setBounds(20,120,100,30);
        tutorAddTxt=new JTextField();
        tutorAddTxt.setBounds(110,120,200,30);

        addTutorPanel.add(tutorAddress);
        addTutorPanel.add(tutorAddTxt);

        tutorWT= new JLabel("Working Type");
        tutorWT.setBounds(20,170,200,30);
        tutorWtTxt= new JTextField();
        tutorWtTxt.setBounds(110,170,200,30);

        addTutorPanel.add(tutorWT);
        addTutorPanel.add(tutorWtTxt);

        temploySt=new JLabel("Employment Status");
        temploySt.setBounds(350,20,200,30);
        temployStTxt= new JTextField();
        temployStTxt.setBounds(480,20,200,30);

        addTutorPanel.add(temploySt);
        addTutorPanel.add(temployStTxt);

        tworkinghour= new JLabel("Working Hour");
        tworkinghour.setBounds(350,70,200,30);
        tworkinghourTxt= new JTextField();
        tworkinghourTxt.setBounds(480,70,200,30);

        addTutorPanel.add(tworkinghour);
        addTutorPanel.add(tworkinghourTxt);

        tutorSalary=new JLabel("Salary");
        tutorSalary.setBounds(350,120,200,30);
        tutorSalaryTxt=new JTextField();
        tutorSalaryTxt.setBounds(480,120,200,30);

        addTutorPanel.add(tutorSalary);
        addTutorPanel.add(tutorSalaryTxt);

        tutorSpec= new JLabel("Specialization");
        tutorSpec.setBounds(350,170,200,30);
        tutorSpecTxt= new JTextField();
        tutorSpecTxt.setBounds(480,170,200,30);

        addTutorPanel.add(tutorSpec);
        addTutorPanel.add(tutorSpecTxt);

        tutorQuali= new JLabel("Qualification");
        tutorQuali.setBounds(350,220,200,30);
        tutorQualiTxt= new JTextField();
        tutorQualiTxt.setBounds(480,220,200,30);

        addTutorPanel.add(tutorQuali);
        addTutorPanel.add(tutorQualiTxt);

        tutorPerfIn= new JLabel("Performance Index");
        tutorPerfIn.setBounds(20,220,200,30);
        tutorPerfInTxt=new JTextField();
        tutorPerfInTxt.setBounds(160,220,150,30);

        addTutorPanel.add(tutorPerfIn);
        addTutorPanel.add(tutorPerfInTxt);

        clearTutor= new JButton("Clear");//CLEARS THE TEXTFIELD WHEN CLICKED
        clearTutor.setBounds(150,300,120,30);

        addTutorPanel.add(clearTutor);

        displayTutor=new JButton("Display");//WHILE CLICKING IT DISPLAYS THE INFORMATION INPUT IN THE TEXTFIELS
        displayTutor.setBounds(290,300,120,30);

        addTutorPanel.add(displayTutor);

        addInfoTut= new JButton("Add");//ADDS THE INFORMATION FROM THE TEXTFIELDS TO THE ARRAYLIST
        addInfoTut.setBounds(430,300,120,30);

        addTutorPanel.add(addInfoTut);

        addTeacherFrame.add(addTutorPanel);
        addTeacherFrame.add(addLecturerPanel); // Add tutor panel ends and Add Teacher Frame ends here

        clearTutor.addActionListener(new ActionListener() //This Action Listener Clears the input value that is typed to add a tutor
            {
                public void actionPerformed(ActionEvent cleartutor)
                {
                    JOptionPane.showMessageDialog(addTutorPanel, "Your data will be removed!!", "Clear", JOptionPane.WARNING_MESSAGE);//WHEN CLICKED ON THE CLEAR BUTTON THE ACTION LISTERNER IS CALLED AND ACTION PERFORMED TAKES PLACE
                    //Clear all textfields
                    tutorIdTxt.setText("");
                    tutorNameTxt.setText("");
                    tutorAddTxt.setText("");
                    tutorWtTxt.setText("");
                    temployStTxt.setText("");
                    tworkinghourTxt.setText("");
                    tutorSalaryTxt.setText("");
                    tutorSpecTxt.setText("");
                    tutorQualiTxt.setText("");
                    tutorPerfInTxt.setText("");
                }
            });

        addInfoTut.addActionListener(new ActionListener() //This Action Listener adds the input value of Tutor or detects error and shows appropriate according to the value given
            {
                public void actionPerformed(ActionEvent addtut)
                {
                    try{
                        //Check if any of the fields are empty
                        if(tutorIdTxt.getText().equals("") || tutorNameTxt.getText().equals("") || tutorAddTxt.getText().equals("") || tutorWtTxt.getText().equals("") || temployStTxt.getText().equals("") || tworkinghourTxt.getText().equals("") ||tutorSalaryTxt.getText().equals("") ||tutorSpecTxt.getText().equals("") ||tutorQualiTxt.getText().equals("") ||tutorPerfInTxt.getText().equals("")){
                            JOptionPane.showMessageDialog(addTutorPanel, "Empty fields detected!!", "Error", JOptionPane.WARNING_MESSAGE);//IF ANY OF THE TEXT FIELDS ARE EMPTY THE DIALOGBOX IS SHOWN
                        }
                        else{
                            int TutCheck=(int)Double.parseDouble(tutorIdTxt.getText());//Parse the values into int
                            boolean idTutFound=false;

                            for(Teacher tutor:TeacherArray){//Check if tutorID laready exists
                                if((tutor.getteacherid()==TutCheck) && (tutor instanceof Tutor)){
                                    JOptionPane.showMessageDialog(addTutorPanel, "Tutor Id already exists!!", "Error", JOptionPane.WARNING_MESSAGE);    
                                    idTutFound=true;
                                    break;
                                } 
                            }
                            if(idTutFound==false){
                                //Extract values to create a tutor object
                                int no1= (int)(Double.parseDouble(tutorIdTxt.getText()));
                                int no2= (int)(Double.parseDouble(tworkinghourTxt.getText()));
                                double no3= (Double.parseDouble(tutorSalaryTxt.getText()));
                                int no4= (int)(Double.parseDouble(tutorPerfInTxt.getText()));
                                String no5=tutorNameTxt.getText();
                                String no6=tutorAddTxt.getText();
                                String no7=tutorWtTxt.getText();
                                String no8=temployStTxt.getText();
                                String no9=tutorSpecTxt.getText();
                                String no10=tutorQualiTxt.getText();

                                TeacherArray.add(new Tutor(no2,no7,no1,no5,no6,no8,no3,no9,no10,no4));//Add newteacher object to the arraylist

                                JOptionPane.showMessageDialog(addTutorPanel, "Added Successfully");//IF NOT EMPTY THE INPUTS ARE ADDED TO THE ARRAYLIST AND SHOWS A SUCCESSFULL DIALOG BOSX AND ALL THE TEXT FIELDS ARE CLEARED
                                //Clears all the textfield
                                tutorIdTxt.setText("");
                                tutorNameTxt.setText("");
                                tutorAddTxt.setText("");
                                tutorWtTxt.setText("");
                                temployStTxt.setText("");
                                tworkinghourTxt.setText("");
                                tutorSalaryTxt.setText("");
                                tutorSpecTxt.setText("");
                                tutorQualiTxt.setText("");
                                tutorPerfInTxt.setText("");
                            }
                        }
                    }catch(NumberFormatException numEx){
                        JOptionPane.showMessageDialog(addTutorPanel, "Number Format Exeption");//THE CATCH HOLDS NUMBER FORMAT EXEPTION WHICH VALIDATES THE DATATYPE
                    }                

                }
            });

        displayTutor.addActionListener(new ActionListener()
            {
                public void actionPerformed(ActionEvent displayTutor){
                    String details="";
                    for (Teacher tutor:TeacherArray){
                        if(tutor instanceof Tutor){
                            details+=tutor.display()+"\n\n";
                        }
                    }
                    JOptionPane.showMessageDialog(addTeacherFrame,details);
                }
            } );  

        gradeAFrame = new JFrame("Grade Assignment");//Grade Assignment frame opens when clicked in home page Button
        // gradeAFrame.setTitle("Grade Assignment");
        gradeAFrame.setSize(400,400);
        gradeAFrame.setLayout(null);

        gradeTitle=new JLabel("Grade Assignment");
        gradeTitle.setBounds(135,20,150,30);

        gradeAFrame.add(gradeTitle);

        gradeTeachId= new JLabel("Teacher ID");
        gradeTeachId.setBounds(20,80,100,30);
        gradeTeachIdTxt=new JTextField();
        gradeTeachIdTxt.setBounds(110,80,200,30);

        gradeAFrame.add(gradeTeachId);
        gradeAFrame.add(gradeTeachIdTxt);

        gradeGradedSc= new JLabel("Graded Score");
        gradeGradedSc.setBounds(20,130,100,30);
        gradeGradedScTxt=new JTextField();
        gradeGradedScTxt.setBounds(110,130,200,30);

        gradeAFrame.add(gradeGradedSc);
        gradeAFrame.add(gradeGradedScTxt);

        gradeDepart= new JLabel("Department");
        gradeDepart.setBounds(20,180,100,30);
        gradeDepartTxt= new JTextField();
        gradeDepartTxt.setBounds(110,180,200,30);

        gradeAFrame.add(gradeDepart);
        gradeAFrame.add(gradeDepartTxt);

        yearOfExp= new JLabel("Years of Experience");
        yearOfExp.setBounds(20,230,120,30);
        yearOfExpTxt= new JTextField();
        yearOfExpTxt.setBounds(150,230,160,30);

        gradeBtn=new JButton("Grade");//when Clicked Grades the assignment
        gradeBtn.setBounds(140,300,100,30);

        gradeAFrame.add(gradeBtn);

        gradeAFrame.add(yearOfExp);
        gradeAFrame.add(yearOfExpTxt);//Grade asssignment frame ends here

        gradeBtn.addActionListener(new ActionListener()
            {
                public void actionPerformed(ActionEvent grade)
                {
                    try {
                        //Checks for emptyfields 
                        if(gradeTeachIdTxt.getText().equals("") || gradeGradedScTxt.getText().equals("") || gradeDepartTxt.getText().equals("") || yearOfExpTxt.getText().equals("") ){
                            JOptionPane.showMessageDialog(gradeAFrame, "Empty fields detected!!", "Error", JOptionPane.WARNING_MESSAGE);//IF ANY OF THE TEXT FIELDS ARE EMPTY THE DIALOGBOX IS SHOWN
                        }
                        else{
                            int input1= (int)(Double.parseDouble(gradeTeachIdTxt.getText()));
                            int input2= (int)(Double.parseDouble(gradeGradedScTxt.getText()));
                            int input3= (int)(Double.parseDouble(yearOfExpTxt.getText()));
                            String input4=(gradeDepartTxt.getText());

                            Teacher T1 = null;
                            for(Teacher lec1:TeacherArray){
                                if((lec1.getteacherid()==input1) && (lec1 instanceof Lecturer)){    
                                    T1=lec1;
                                    break;
                                } 
                            }

                            if(T1 != null){
                                String msg = ((Lecturer)T1).gradeassignment(input2,input4,input3);
                                JOptionPane.showMessageDialog(gradeAFrame, msg,"Message" , JOptionPane.INFORMATION_MESSAGE);

                                gradeTeachIdTxt.setText("");
                                gradeGradedScTxt.setText("");
                                yearOfExpTxt.setText("");
                                gradeDepartTxt.setText("");
                            }
                            else{
                                JOptionPane.showMessageDialog(gradeAFrame,"ID not found","error" , JOptionPane.WARNING_MESSAGE);
                            }
                        }
                    }catch(NumberFormatException numEx) {
                        JOptionPane.showMessageDialog(gradeAFrame, "Number Format Exeption");//THE CATCH HOLDS NUMBER FORMAT EXEPTION WHICH VALIDATES THE DATATYPE

                    }
                }
            });    

        setSalaryFrame = new JFrame("Set salary");// frame of set salary opens when clicked in home 
        setSalaryFrame.setSize(400,380);
        setSalaryFrame.setLayout(null);

        setSalaryTitle= new JLabel("Set salary of Tutor");//Title of the frame
        setSalaryTitle.setBounds(135,20,150,30);

        setSalaryFrame.add(setSalaryTitle);

        setSalaryTeachID = new JLabel("Teacher ID");
        setSalaryTeachID.setBounds(20,80,100,30);
        setSalTeachIDTxt = new JTextField();
        setSalTeachIDTxt.setBounds(110,80,200,30);

        setSalaryFrame.add(setSalTeachIDTxt);
        setSalaryFrame.add(setSalaryTeachID);

        setSalNewSal=  new JLabel("New Salary");
        setSalNewSal.setBounds(20,130,100,30);
        setSalNewSalTxt= new JTextField();
        setSalNewSalTxt.setBounds(110,130,200,30);

        setSalaryFrame.add(setSalNewSal);
        setSalaryFrame.add(setSalNewSalTxt);

        setPerformance = new JLabel("Performance Index");
        setPerformance.setBounds(20,180,120,30);
        setPerformanceTxt = new JTextField();
        setPerformanceTxt.setBounds(150,180,160,30);

        setSalaryFrame.add(setPerformance);
        setSalaryFrame.add(setPerformanceTxt);

        SetNewSalary = new JButton("Set new Salary");
        SetNewSalary.setBounds(135,270,120,30);

        setSalaryFrame.add(SetNewSalary);//Set salary Frame ends here

        SetNewSalary.addActionListener(new ActionListener() //ACTION LISTENER IS CALLED WHEN SET SALARY BUTTON IS PRESSED 
            {
                public void actionPerformed(ActionEvent setsal)
                {
                    try{
                        if(setSalTeachIDTxt.getText().equals("") || setSalNewSalTxt.getText().equals("") ||setPerformanceTxt.getText().equals("") ){//CHECKS IF THE FIELDS ARE EMPTY OR NOT
                            JOptionPane.showMessageDialog(setSalaryFrame, "Empty fields detected!!", "Error", JOptionPane.WARNING_MESSAGE);//IF ANY OF THE TEXT FIELDS ARE EMPTY THE DIALOGBOX IS SHOWN
                        }
                        else{
                            int no1= (int)(Double.parseDouble(setSalTeachIDTxt.getText()));
                            double no2= (Double.parseDouble(setSalNewSalTxt.getText()));
                            int no3= (int)(Double.parseDouble(setPerformanceTxt.getText()));

                            boolean idFound=false;
                            Teacher T1 = null;
                            for(Teacher tutor:TeacherArray){
                                if((tutor.getteacherid()==no1) && (tutor instanceof Tutor)){    
                                    idFound=true;
                                    T1=tutor;
                                    break;
                                } 
                            }

                            if(idFound && T1 != null){
                                String msg = ((Tutor)T1).setsalary(no2,no3);
                                JOptionPane.showMessageDialog(setSalaryFrame, msg,"message" , JOptionPane.INFORMATION_MESSAGE);

                                setSalTeachIDTxt.setText("");
                                setSalNewSalTxt.setText("");
                                setPerformanceTxt.setText("");

                            }
                            else{
                                JOptionPane.showMessageDialog(setSalaryFrame,"ID not found","error" , JOptionPane.WARNING_MESSAGE);
                            }
                        }
                    }catch(NumberFormatException numEx){
                        JOptionPane.showMessageDialog(setSalaryFrame, "Number Format Exeption");//THE CATCH HOLDS NUMBER FORMAT EXEPTION WHICH VALIDATES THE DATATYPE
                    } 
                }
            });    
        removeTutorFrame= new JFrame("Remove Tutor");//remove Tutor frame starts
        removeTutorFrame.setSize(400,280);
        removeTutorFrame.setLayout(null);

        removeTeacherTitle= new JLabel("Remove Tutor");
        removeTeacherTitle.setBounds(135,20,150,30);

        removeTutorFrame.add(removeTeacherTitle);

        removeTeacherId= new JLabel("Teacher ID");
        removeTeacherId.setBounds(20,80,100,30);
        removeTeacherIdTxt = new JTextField();
        removeTeacherIdTxt.setBounds(110,80,200,30);

        removeTutorFrame.add(removeTeacherId);
        removeTutorFrame.add(removeTeacherIdTxt);

        remBtn= new JButton("Remove");
        remBtn.setBounds(135,150,120,30);

        removeTutorFrame.add(remBtn);  

        remBtn.addActionListener(new ActionListener()
            {
                public void actionPerformed(ActionEvent removetut)
                {
                    try {
                        if(removeTeacherIdTxt.getText().equals("") ){//CHECKS IF THE FIELDS ARE EMPTY OR NOT
                            JOptionPane.showMessageDialog(removeTutorFrame, "Empty fields detected!!", "Error", JOptionPane.WARNING_MESSAGE);//IF ANY OF THE TEXT FIELDS ARE EMPTY THE DIALOGBOX IS SHOWN
                        }
                        else{
                            int NO1= (int)(Double.parseDouble(removeTeacherIdTxt.getText()));
                            boolean isRemoved=false;
                            for(Teacher tutor2:TeacherArray){
                                if((tutor2.getteacherid()==NO1) && (tutor2 instanceof Tutor)){    
                                    TeacherArray.remove(tutor2);
                                    JOptionPane.showMessageDialog(removeTutorFrame, "Tutor removed successfully");
                                    removeTeacherIdTxt.setText("");
                                    isRemoved=true;
                                    break;
                                } 
                            }
                            if(isRemoved==false){
                                JOptionPane.showMessageDialog(removeTutorFrame, "Id not found", "Error", JOptionPane.WARNING_MESSAGE);
                            }
                        }
                    }catch(NumberFormatException numEx) {
                        JOptionPane.showMessageDialog(removeTutorFrame, "Number Format Exeption");//THE CATCH HOLDS NUMBER FORMAT EXEPTION WHICH VALIDATES THE DATATYPE

                    }
                }
            }); 

        removeTutorFrame.setVisible(false);
        addTeacherFrame.setVisible(false);
        addTeacherFrame.setVisible(false);
        setSalaryFrame.setVisible(false);
        addTutorPanel.setVisible(false);
        gradeAFrame.setVisible(false);
        setSalary.setVisible(false);
        removeTutor.setVisible(false);
        homeFrame.setVisible(true);

        addTeacher.addActionListener(new ActionListener(){  //OPENS ADD TEACHER FRAME WHEN CLICKED THE ADD TEACHER BUTTON
                public void actionPerformed(ActionEvent addTeacher){
                    addTeacherFrame.setVisible(true);
                }
            } );

        grade.addActionListener(new ActionListener(){   //OPENS ADD GRADE ASSIGNMENT FRAME WHEN CLICKED THE GRADE ASSIGNMENT BUTTON
                public void actionPerformed(ActionEvent gradea){
                    gradeAFrame.setVisible(true);
                }
            } );

        editTutor.addActionListener(new ActionListener(){  //OPENS SET SALARY AND REMOVE TUTOR BUTTON
                public void actionPerformed(ActionEvent editTutor){
                    if(setSalary.isVisible()==false){
                        setSalary.setVisible(true);
                        removeTutor.setVisible(true); 
                    }
                    else{
                        setSalary.setVisible(false);
                        removeTutor.setVisible(false); 
                    }
                }
            } );        

        uAddTutor.addActionListener(new ActionListener(){  //ADD TUTOR PANEL IS OPENED
                public void actionPerformed(ActionEvent AddTutorPanel){
                    addTutorPanel.setVisible(true); 
                    addLecturerPanel.setVisible(false);
                }
            } );

        uAddLecturer.addActionListener(new ActionListener(){//OPENS LECTURER PANEL AND HIDES TUTOR PANEL
                public void actionPerformed(ActionEvent AddLecturerPanel){
                    addTutorPanel.setVisible(false); 
                    addLecturerPanel.setVisible(true);
                }
            } );

        setSalary.addActionListener(new ActionListener(){//SET SALARY FRAME IS OPENED
                public void actionPerformed(ActionEvent setSalary){
                    setSalaryFrame.setVisible(true); 
                }
            } );

        removeTutor.addActionListener(new ActionListener(){//REMOVE TUTOR FRAME IS OPENED
                public void actionPerformed(ActionEvent removeTutor){
                    removeTutorFrame.setVisible(true); 
                }
            } );
    }

    public static void main(String[]args){
        new TeacherGUI();
    }
}