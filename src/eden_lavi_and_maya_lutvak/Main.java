//עדן לביא 216113621, מאיה לוטואק 328203112
package eden_lavi_and_maya_lutvak;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter college name : ");
        String collegeName = scanner.nextLine();
        College college = College.GetCollege(collegeName);
        System.out.println();
        String menu="0-exit \n" +
                "1-Add lecturer \n"+
                "2-Add committee \n"+
                "3-Assigning a lecturer to a committee \n"+
                "4-Update head of committee\n"+
                "5-Remove a Lecturer from a committee\n"+
                "6-Add study department \n"+
                "7-Showing the average salaries of all lecturers at the college \n"+
                "8-Displaying the average salaries of all lecturers belonging to a specific department\n"+
                "9-View the full details of all lecturers\n"+
                "10-View full details of all committees\n"+
                "11-Assigning a lecturer to a department\n"+
                "12-Comparison between Dr./Professors based on the number of their articles\n"+
                "13-Comparison between Departments\n"+
                "14-Committee data duplication";


        System.out.println(menu);
        System.out.println();
        System.out.print("Choose an option from the following menu: ");
        String option = scanner.next();
        scanner.nextLine();
        while (!option.equals("0")) {
            if (option.equals("1")) {
                Lecturer lecturer=null;
                String degreeLevelName="";
                String lecturerName="";
                boolean success=false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        while (college.getLecturersOfCollege().containsKey(lecturerName)) {
                            System.out.println();
                            System.out.println("This name is already taken, please choose another one. ");
                            System.out.print("If you want to exit to the menu- enter 0. else enter name of lecturer: ");
                            lecturerName = scanner.nextLine();
                        }
                        if (lecturerName.equals("0")) {
                            break;
                        }
                        System.out.print("Enter the id of the lecturer: ");
                        int lecturerId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter the lecturer's degree level (1. first diploma, 2. second diploma, 3. doctor, 4. professor): ");
                        String degree = scanner.nextLine();
                        while (true) {
                            try{
                                degreeLevelName = college.isValidDLInput(degree);
                                break;

                            }
                            catch(CustomException e) {
                                System.out.println(e.getMessage());
                                System.out.println("**If you want to exit to the menu- enter 0. else enter the degree.**");
                                System.out.print("Enter the lecturer's degree level (1. first diploma, 2. second diploma, 3. doctor, 4. professor): ");
                                degree = scanner.nextLine();
                                if (degree.equals("0")) {
                                    break;
                                }
                            }
                        }
                        if (degree.equals("0")) {
                            break;
                        }
                        eden_lavi_and_maya_lutvak.DegreeLevel degreeLevel = eden_lavi_and_maya_lutvak.DegreeLevel.valueOf(degreeLevelName);
                        System.out.print("Enter the lecturer's degree name : ");
                        String degreeName = scanner.nextLine();
                        System.out.print("Enter the lecturer's wage : ");
                        double wage = scanner.nextDouble();
                        scanner.nextLine();
                        int numberOfEssays;
                        HashSet<String> essays = null;
                        String Namecollege = "";
                        if (degreeLevel.name().equals("DOCTOR") || degreeLevel.name().equals("PROFESSOR")) {
                            System.out.print("Enter number of essays : ");
                            numberOfEssays = scanner.nextInt();
                            scanner.nextLine();
                            essays = new HashSet<>();
                            for (int i = 0; i < numberOfEssays; i++) {
                                System.out.print("Enter the name of the " + (i + 1) + " essay : ");
                                String essay = scanner.nextLine();
                                essays.add(essay);
                            }
                            if (degreeLevel.name().equals("PROFESSOR")) {
                                System.out.print("Enter the name of the college that gave the degree : ");
                                Namecollege = scanner.nextLine();
                            }
                        }
                        college.createLecturer(lecturerName,lecturerId,degreeLevel,degreeName,wage, essays, Namecollege);
                        success=true;
                        break;
                    }
                    catch (CustomException e) {
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success){
                    System.out.println();
                    System.out.println("Lecturer " + lecturerName + " added to the college!");
                }
            } else if (option.equals("2")) {
                String degreeLevelName="";
                String headName = "";
                Committee committee=null;
                String committeeName="";
                boolean success=false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the committee: ");
                        committeeName = scanner.nextLine();
                        while (college.getCommitteesOfCollege().containsKey(committeeName)) {
                            System.out.println();
                            System.out.println("This name is already taken, please choose another one. ");
                            System.out.print("If you want to exit to the menu- enter 0. else enter name of committee: ");
                            committeeName = scanner.nextLine();
                        }
                        if (committeeName.equals("0")) {
                            break;
                        }
                        System.out.print("Enter the name of the head of the committee: ");
                        headName = scanner.nextLine();
                        System.out.print("Enter the committee's degree level (1. first diploma, 2. second diploma, 3. doctor, 4. professor): ");
                        while (true) {
                            try{
                                degreeLevelName = college.isValidDLInput(scanner.nextLine());
                                break;

                            }
                            catch(CustomException e) {
                                System.out.println(e.getMessage());
                                System.out.print("Enter the committee's degree level (1. first diploma, 2. second diploma, 3. doctor, 4. professor): ");
                            }
                        }
                        eden_lavi_and_maya_lutvak.DegreeLevel degreeLevel = eden_lavi_and_maya_lutvak.DegreeLevel.valueOf(degreeLevelName);
                        committee = college.createCommittee(committeeName, headName, degreeLevel);
                        //committee = new Committee(committeeName, college.getLecturersOfCollege().get(headName),degreeLevel);
                        System.out.println();
                        college.addCommittee(committee);
                        success=true;
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success) {
                    System.out.println("Committee " + committeeName + " added to the college!");
                }
            } else if (option.equals("3")) {
                String lecturerName = "";
                String committeeName="";
                boolean success = false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        System.out.print("Enter the name of the committee: ");
                        committeeName = scanner.nextLine();
                        college.addLecturerToCommittee(committeeName, lecturerName);
                        success = true;
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success) {
                    System.out.println();
                    System.out.println("The lecturer " + lecturerName + " added to "+committeeName+" committee!");
                }

            } else if (option.equals("4")) {
                String lecturerName = "";
                String committeeName="";
                boolean success = false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the committee: ");
                        committeeName = scanner.nextLine();
                        System.out.print("Enter the name of the Lecturer: ");
                        lecturerName = scanner.nextLine();
                        System.out.println();
                        college.replaceHeadOfCommittee(committeeName, lecturerName);
                        success = true;
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success) {
                    System.out.println(lecturerName+" is now the head of committee "+committeeName+"!");
                }
            } else if (option.equals("5")) {
                String lecturerName = "";
                String committeeName="";
                boolean success = false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        System.out.print("Enter the name of the committee: ");
                        committeeName = scanner.nextLine();
                        college.removeLecturerFromCommittee(committeeName, lecturerName);
                        success = true;
                        break;
                    }
                    catch ( CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success) {
                    System.out.println("The lecturer " + lecturerName + " removed from "+committeeName+" committee!");
                }
            } else if (option.equals("6")) {
                String departmentName = "";
                int numberOfLecturers = 0;
                Department department=null;
                boolean success = false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the department: ");
                        departmentName = scanner.nextLine();
                        while (college.getDepartmentsOfCollege().containsKey(departmentName)) {
                            System.out.println();
                            System.out.println("This name is already taken, please choose another one. ");
                            System.out.print("If you want to exit to the menu- enter 0. else enter name of department: ");
                            departmentName = scanner.nextLine();
                        }
                        if (departmentName.equals("0")) {
                            break;
                        }
                        System.out.print("Enter the number of students: ");
                        numberOfLecturers = scanner.nextInt();
                        scanner.nextLine();
                        department = new Department(departmentName, numberOfLecturers);
                        college.addDepartment(department);
                        success = true;
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success) {
                    System.out.println("Department " + departmentName + " added to the college!");
                }
            } else if (option.equals("7")) {
                System.out.print("The Average salaries of the college is: ");
                System.out.println(college.getAverageWageOfLecturersInCollege());
            } else if (option.equals("8")) {
                String departmentName = "";
                double averageSalary = 0;
                boolean success = false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the department: ");
                        departmentName = scanner.nextLine();
                        averageSalary = college.getAverageWageOfLecturersInSpecificDepartment(departmentName);
                        success = true;
                        break;
                    }
                    catch ( CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success) {
                    System.out.println("Department " + departmentName + " average salary is: " + averageSalary);
                }
            }
            else if (option.equals("9")) {
                System.out.println("Select the desired sort you would like to display:");
                System.out.println(" 1- Name of lecturer\n 2 - ID of lecturer\n 3- Degree of lecturer\n 4- Name of degree \n 5- Wage of lecturer");
                System.out.print("Enter here: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                System.out.println();
                while (!(choice <= 5 && choice >= 1)) {
                    System.out.println("Input invalid! Please choose again.");
                    System.out.println(" 1- Name of lecturer\n 2 - ID of lecturer\n 3- Degree of lecturer\n 4- Name of degree \n 5- Wage of lecturer");
                    System.out.println("**If you want to exit to the menu- enter 0**");
                    System.out.print("Enter here: ");
                    choice = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println();
                    if (choice == 0)
                        break;
                }
                if (choice != 0) {
                    String msgToPrint = college.printAllLecturers(choice);
                    System.out.println(msgToPrint);
                }
            }
            else if (option.equals("10")) {
                System.out.println("Select the desired sort you would like to display:");
                System.out.println(" 1- Name of committee\n 2- Name of head of committee\n 3- The degree level of the committee");
                System.out.print("Enter here: ");
                int choiceToSortBy = scanner.nextInt();
                scanner.nextLine();
                System.out.println();
                while (!(choiceToSortBy <= 3 && choiceToSortBy >= 1)) {
                    System.out.println("Input invalid! Please choose again.");
                    System.out.println(" 1- Name of committee\n 2- Name of head of committee\n 3- The degree level of the committee");
                    System.out.println("**If you want to exit to the menu- enter 0**");
                    System.out.print("Enter here: ");
                    choiceToSortBy = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println();
                    if (choiceToSortBy == 0)
                        break;
                }
                if (choiceToSortBy != 0) {
                    String msgToPrint = college.printAllCommittees(choiceToSortBy);
                    System.out.println(msgToPrint);
                }

            } else if (option.equals("11")) {
                String departmentName = "";
                String lecturerName = "";
                boolean success = false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        System.out.print("Enter the name of the Department: ");
                        departmentName = scanner.nextLine();
                        college.addLecturerToDepartment(departmentName, lecturerName);
                        success = true;
                        break;
                    }
                    catch ( CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success) {
                    System.out.println("The lecturer " + lecturerName + " added to the "+departmentName+" department!");
                }
            } else if (option.equals("12")) {
                while (true){
                    try{
                        System.out.print("Enter the name of the first lecturer: ");
                        String firstLecturerName = scanner.nextLine();
                        System.out.println();
                        System.out.print("Enter the name of the second lecturer: ");
                        String secondLecturerName = scanner.nextLine();
                        int CompareAnswer=college.compareBetweenHigherLectures(firstLecturerName, secondLecturerName);
                        switch (CompareAnswer){
                            case 1:
                                System.out.println("The first lecturer has more essays then the second lecturer.");
                                break;
                            case 0:
                                System.out.println("Equal number of essays.");
                                break;
                            case (-1):
                                System.out.println("The second lecturer has more essays then the first lecturer.");
                                break;
                        }
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                    }
                }
            }
            else if (option.equals("13")) {
                while (true) {
                    try {
                        System.out.print("Enter the name of the first department: ");
                        String firstDepartment = scanner.nextLine();
                        System.out.println();
                        System.out.print("Enter the name of the second department: ");
                        String secondDepartment = scanner.nextLine();
                        String CompareAnswer = college.compareBetweenDepartments(firstDepartment, secondDepartment);
                        System.out.println(CompareAnswer);
                        break;
                    } catch (CustomException e) {
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck = scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                    }
                }
            }
            else if (option.equals("14")) {
                while (true) {
                    try {
                        System.out.print("Enter the name of the committee to clone: ");
                        String committeeName = scanner.nextLine();
                        System.out.println();
                        college.cloneCommittee(committeeName);
                        System.out.println("committee " + committeeName + " cloned.");
                        break;
                    } catch (CustomException e) {
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck = scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                    }
                }
            }
            else {
                System.out.println("Invalid Option.");
            }
            System.out.println();
            System.out.println(menu);
            System.out.println();
            System.out.print("Choose an option from the following menu: ");
            option = scanner.next();
            scanner.nextLine();
        }
        try {
            File folder = new File("src/eden_lavi_and_maya_lutvak/College_Files");
            folder.mkdir();
            File file = new File(folder, collegeName);
            FileOutputStream fos = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(college);
            oos.close();
        }
        catch (Exception e){
            System.out.println("Error not found");
        }
        System.out.println("Good bye!!");
        scanner.close();
    }
}