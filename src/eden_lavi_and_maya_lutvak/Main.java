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
        College college = College.getInstance(collegeName);
        CollegeFacade facade = new CollegeFacade(college);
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
                System.out.println("In all inputs write 0 to exit");
                String degreeLevelName = "";
                String lecturerName = "";
                double wage = 0;
                DegreeLevel dgLvl = null;
                int numberOfEssays = 0;
                String degreeName;
                while(true)
                {
                    System.out.println("Enter lecturer name: ");
                    lecturerName = scanner.nextLine();
                    if(lecturerName.equals("0"))
                        break;
                    try {
                        facade.checkLecturerName(lecturerName);
                        break;
                    } catch(LecturerExists e) {
                        System.out.println(e.getMessage());
                    }
                }
                if(lecturerName.equals("0")) break;
                System.out.println("Enter the ID of the lecturer:");
                int lecturerId = scanner.nextInt();
                scanner.nextLine();
                while(true) {
                    System.out.println("Enter lecturer's degree level: (1. first diploma, 2. second diploma, 3. doctor, 4. professor):");
                    String degreeLvl = scanner.nextLine();
                    if(degreeLvl.equals("0")) break;
                    try {
                        dgLvl = facade.validateDegree(degreeLvl);
                        break;
                    } catch(InvalidDegreeException e) {
                        System.out.println(e.getMessage());
                    } }
                System.out.println("Enter the degree's name:");
                degreeName = scanner.nextLine();
                System.out.println("Enter the lecturer's wage:");
                wage = scanner.nextDouble();
                HashSet<String> essays = null;
                String tagProfessorPlace = "";
                if(dgLvl.name().equals("DOCTOR") || dgLvl.name().equals("PROFESSOR"))
                {
                    System.out.println("Enter number of essays: ");
                    numberOfEssays = scanner.nextInt();
                }
                essays = new HashSet<>();
                scanner.nextLine();
                for(int i =0; i< numberOfEssays; i++)
                {
                    System.out.print("Enter the name of the " + (i + 1) + " essay : ");
                    essays.add(scanner.nextLine());
                }
                if (dgLvl.name().equals("PROFESSOR")) {
                    System.out.print("Enter the name of the college that gave the degree : ");
                    tagProfessorPlace = scanner.nextLine();
                }
                try {
                    facade.createNewLecturer(lecturerName, lecturerId, dgLvl, degreeName, wage, essays, tagProfessorPlace);
                    System.out.println("\nLecturer " + lecturerName + " added successfully!\n");
                } catch(CustomException e) {
                    System.out.println("Error adding lecturer: " + e.getMessage());
                }
            } else if (option.equals("2")) {
                while (true) {
                    System.out.println("In all inputs write 0 to exit");
                    String committeeName;
                    String headName;
                    String inputDL;
                    while (true) {
                        System.out.print("Enter committee name: ");
                        committeeName = scanner.nextLine();
                        if (committeeName.equals("0")) break;
                        try {
                            facade.checkCommitteeName(committeeName);
                            break;
                        } catch (DuplicateNameException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    if (committeeName.equals("0")) break;
                    DegreeLevel degreeLevel = null;
                    while (true) {
                        System.out.print("Enter degree level (1. first diploma, 2. second diploma, 3. doctor, 4. professor): ");
                        inputDL = scanner.nextLine();
                        if (inputDL.equals("0")) break;
                        try {
                            degreeLevel = facade.validateDegree(inputDL);
                            break;
                        } catch (InvalidDegreeException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    if (inputDL.equals("0")) break;
                    Lecturer lecturer = null;
                    while (true) {
                        System.out.print("Enter head name: ");
                        headName = scanner.nextLine();
                        if (headName.equals("0")) break;
                        try {
                            lecturer = facade.validateHead(headName, degreeLevel);
                            break;
                        } catch (UnreachedCriteria | LecturerNotFoundException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    try {
                        facade.createNewCommittee(committeeName, lecturer, degreeLevel);
                    } catch (CustomException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("Committee added successfully!");
                    break;
                }
            }else if (option.equals("3")) {
                String committeeName;
                String lecturerName;
                while (true) {
                    System.out.println("In all inputs write 0 to exit");
                    while (true) {
                        System.out.print("Enter committee name: ");
                        committeeName = scanner.nextLine();
                        if (committeeName.equals("0"))
                            break;
                        try {
                            facade.checkCommitteeExists(committeeName);
                            break;
                        } catch (CommitteeNotFoundException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    while (true) {
                        System.out.print("Enter lecturer name: ");
                        lecturerName = scanner.nextLine();
                        if (lecturerName.equals("0"))
                            break;
                        try {
                            facade.validateLecturerForCommittee(committeeName, lecturerName);
                            break;
                        } catch (CustomException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    try {
                        facade.addLecturerToCommittee(committeeName, lecturerName);
                        System.out.println("Lecturer added successfully!");
                        break;
                    } catch (CustomException e) {
                        System.out.println(e.getMessage());
                    }
                }
            } else if (option.equals("4")) {
                while (true) {
                    System.out.println("In all inputs write 0 to exit");
                    String committeeName = "";
                    while (true) {
                        System.out.print("Enter the name of the committee: ");
                        committeeName = scanner.nextLine();
                        if (committeeName.equals("0")) break;
                        try {
                            facade.checkCommitteeExists(committeeName);
                            break;
                        } catch (CommitteeNotFoundException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    if (committeeName.equals("0")) break;
                    String lecturerName = "";
                    while (true) {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        if (lecturerName.equals("0")) break;
                        try {
                            facade.replaceCommitteeHead(committeeName, lecturerName);
                            System.out.println("lecturer " + lecturerName + " is now the head of committee " + committeeName);
                            break;
                        } catch (LecturerNotFoundException e) {
                            System.out.println(e.getMessage());
                        } catch (CustomException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    break;
                }
            } else if (option.equals("5")) {
                System.out.println("In all inputs write 0 to exit");
                String committeeName = "";
                String lecturerName = "";
                while (true) {
                    while (true) {
                        System.out.print("Enter the name of the committee: ");
                        committeeName = scanner.nextLine();
                        if (committeeName.equals("0")) break;
                        try {
                            facade.checkCommitteeExists(committeeName);
                            break;
                        } catch (CommitteeNotFoundException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    if (committeeName.equals("0")) break;
                    while (true) {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        if (lecturerName.equals("0")) break;
                        try {
                            facade.removeLecturerFromCommittee(committeeName, lecturerName);
                            System.out.println("The lecturer " + lecturerName + " removed from " + committeeName + " committee!");
                            break;
                        } catch (LecturerNotFoundException e) {
                            System.out.println(e.getMessage());
                        } catch (CustomException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    break;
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