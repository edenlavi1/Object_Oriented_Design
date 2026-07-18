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
                while(true) {
                System.out.println("In all inputs write 0 to exit");
                int lecturerId;
                String lecturerName = "";
                double wage = 0;
                DegreeLevel dgLvl = null;
                int numberOfEssays = 0;
                String degreeName;
                boolean wantsExit = false;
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
                lecturerId = scanner.nextInt();
                if(lecturerId == 0)
                    break;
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
                if(lecturerId == 0) break;
                System.out.println("Enter the degree's name:");
                degreeName = scanner.nextLine();
                if(degreeName.equals("0")) break;
                System.out.println("Enter the lecturer's wage: (> 0)");
                wage = scanner.nextDouble();
                if(wage == 0) break;
                HashSet<String> essays = null;
                String tagProfessorPlace = "";
                if(dgLvl.name().equals("DOCTOR") || dgLvl.name().equals("PROFESSOR"))
                {
                    System.out.println("Enter number of essays: (>0) ");
                    numberOfEssays = scanner.nextInt();
                    if(numberOfEssays == 0)
                        break;
                }
                essays = new HashSet<>();
                scanner.nextLine();
                for(int i =0; i< numberOfEssays; i++)
                {
                    System.out.print("Enter the name of the " + (i + 1) + " essay : ");
                    String essayName = scanner.nextLine();
                    if(essayName.equals("0"))
                    {
                        wantsExit =true;
                        break;
                    }
                    essays.add(essayName);
                }
                if(wantsExit)
                    break;
                if (dgLvl.name().equals("PROFESSOR")) {
                    System.out.print("Enter the name of the college that gave the degree : ");
                    tagProfessorPlace = scanner.nextLine();
                }
                try {
                    facade.createNewLecturer(lecturerName, lecturerId, dgLvl, degreeName, wage, essays, tagProfessorPlace);
                    System.out.println("\nLecturer " + lecturerName + " added successfully!\n");
                    break;
                } catch(CustomException e) {
                    System.out.println("Error adding lecturer: " + e.getMessage());
                }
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
                boolean requestedExit = false;
                while (true) {
                    System.out.println("In all inputs write 0 to exit");
                    while (true) {
                        System.out.print("Enter committee name: ");
                        committeeName = scanner.nextLine();
                        if (committeeName.equals("0"))
                        {
                            requestedExit = true;
                            break;
                        }
                        try {
                            facade.checkCommitteeExists(committeeName);
                            break;
                        } catch (CommitteeNotFoundException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    if(requestedExit)
                        break;
                    while (true) {
                        System.out.print("Enter lecturer name: ");
                        lecturerName = scanner.nextLine();
                        if (lecturerName.equals("0"))
                        {
                            requestedExit = true;
                            break;
                        }
                        try {
                            facade.validateLecturerForCommittee(committeeName, lecturerName);
                            break;
                        } catch (CustomException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    if(requestedExit)
                        break;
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
                        scanner.nextLine();
            } else if (option.equals("6")) {
                while (true) {
                    System.out.println("In all inputs write 0 to exit");
                    String departmentName;
                    int numberOfStudents;
                    while (true) {
                        System.out.print("Enter the name of the department: ");
                        departmentName = scanner.nextLine();
                        if (departmentName.equals("0")) break;
                        try {
                            facade.checkDepartmentName(departmentName);
                            break;
                        } catch (CustomException e) {
                            System.out.println(e.getMessage());
                        } }
                    if (departmentName.equals("0")) break;
                    System.out.print("Enter the number of students (>0): ");
                    numberOfStudents = scanner.nextInt();
                    if(numberOfStudents == 0) break;
                    scanner.nextLine();
                    try {
                        facade.createNewDepartment(departmentName, numberOfStudents);
                        System.out.println("Department " + departmentName + " added successfully!");
                        break;
                    } catch (CustomException e) {
                        System.out.println("Error adding department: " + e.getMessage());
                    }
                }
            } else if (option.equals("7")) {
                double avg = facade.getAverageWageOfCollege();
                System.out.println("The Average salaries of the college is: " + avg);
            } else if (option.equals("8")) {
                while(true) {
                    System.out.println("In all inputs write 0 to exit");
                    System.out.print("Enter the name of the department: ");
                    String departmentName = scanner.nextLine();
                    if (departmentName.equals("0")) break;
                    try {
                        facade.checkDepartmentExists(departmentName);
                        double avg = facade.getAverageWageOfDepartment(departmentName);
                        System.out.println("Department " + departmentName + " average salary is: " + avg);
                        break;
                        }
                    catch (CustomException e) {
                        System.out.println("Error: " + e.getMessage());
                        System.out.print("If you want to exit to the menu enter 0, else enter any key to try again: ");
                        if (scanner.nextLine().equals("0")) break;
                    }
                }
            }
            else if (option.equals("9")) {
                while(true) {
                System.out.println("Select the desired sort: 1-Name, 2-ID, 3-Degree, 4-Degree Name, 5-Wage");
                System.out.print("Enter choice (or 0 to exit): ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                if(choice == 0)
                    break;
                if (choice >= 1 && choice <= 5) {
                    System.out.println(facade.getAllLecturersDetails(choice));
                    break;
                } else
                    System.out.println("Invalid input! Choose again:");
                }
            } else if (option.equals("10")) {
                while(true) {
                    System.out.println("Select the desired sort: 1-Name, 2-ID, 3-Degree, 4-Degree Name, 5-Wage");
                    System.out.print("Enter choice (or 0 to exit): ");
                    int choice = scanner.nextInt();
                    scanner.nextLine();
                    if (choice == 0) break;
                    if (choice >= 1 && choice <= 3) {
                        System.out.println(facade.getAllCommitteesDetails(choice));
                        break;
                    } else
                        System.out.println("Input invalid! Please choose again.\n");
                }
            } else if (option.equals("11")) {
                while(true) {
                    System.out.println("In all inputs write 0 to exit");
                    String departmentName = "";
                    String lecturerName = "";
                    while(true ) {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        if (lecturerName.equals("0")) break;
                        try {
                            facade.checkLecturerExists(lecturerName);
                            break;
                        } catch (LecturerNotFoundException e) {
                            System.out.println(e.getMessage());
                        }}
                    if(lecturerName.equals("0")) break;
                    while(true) {
                        System.out.println("Enter the name of the Department");
                        departmentName = scanner.nextLine();
                        if(departmentName.equals("0"))
                            break;
                        try {
                            facade.checkDepartmentExists(departmentName);
                            break;
                        } catch(CustomException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    if(departmentName.equals("0")) break;
                    try {
                        facade.addLecturerToDept(departmentName, lecturerName);
                        System.out.println("The lecturer " + lecturerName + " added to the " + departmentName + " department!");
                        break;
                    } catch(CustomException e) {
                        System.out.println(e.getMessage());
                        break;
                    }
                    }
            }else if (option.equals("12")) {
                System.out.println("In all inputs write 0 to exit");
                String n1 = "", n2 = "";
                while (true) {
                    System.out.print("Enter the name of the first lecturer: ");
                    n1 = scanner.nextLine();
                    if (n1.equals("0")) break;
                    try {
                        facade.validateResearcher(n1);
                        break;
                    } catch (CustomException e) {
                        System.out.println(e.getMessage());
                    }
                }
                if (!n1.equals("0")) {
                    while (true) {
                        System.out.print("Enter the name of the second lecturer: ");
                        n2 = scanner.nextLine();
                        if (n2.equals("0")) break;
                        try {
                            facade.validateResearcher(n2);
                            break;
                        } catch (CustomException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                }
                if (!n1.equals("0") && !n2.equals("0")) {
                    try {
                        int res = facade.compareLecturerArticles(n1, n2);
                        if (res > 0) System.out.println("The lecturer " + n1 + " has more essays.");
                        else if (res < 0) System.out.println("The lecturer " + n2 + " has more essays.");
                        else System.out.println("Equal number of essays.");
                    } catch (CustomException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
            }
            else if (option.equals("13")) {
                while (true) {
                    System.out.println("In all inputs write 0 to exit");
                    System.out.print("Enter the name of the first department: ");
                    String d1 = scanner.nextLine();
                    if (d1.equals("0")) break;
                    System.out.print("Enter the name of the second department: ");
                    String d2 = scanner.nextLine();
                    if (d2.equals("0")) break;
                    try {
                        System.out.println(facade.compareDepts(d1, d2));
                        break;
                    } catch (CustomException e) {
                        System.out.println("Error: " + e.getMessage());
                    }}}
            else if (option.equals("14")) {
                while (true) {
                    System.out.println("In all inputs write 0 to exit");
                    System.out.print("Enter the name of the committee to clone: ");
                    String committeeName = scanner.nextLine();
                    if (committeeName.equals("0")) break;
                    try {
                        facade.cloneCommittee(committeeName);
                        System.out.println("Committee " + committeeName + " cloned successfully.");
                        break;
                    } catch (CustomException e) {
                        System.out.println("Error: " + e.getMessage());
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