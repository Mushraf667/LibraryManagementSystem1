import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryDAO dao = new LibraryDAO();
        int choice;
        do {
            System.out.println("1 Insert Book");
            System.out.println("2 Display All Books");
            System.out.println("3 Register Student");
            System.out.println("4 Register Faculty");
            System.out.println("5 Search Book");
            System.out.println("6 Issue Book");
            System.out.println("7 Return Book");
            System.out.println("8 Display Available Books");
            System.out.println("9 Exit");
            System.out.print("Enter your choice: ");
            choice = readInt(sc);
            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = readInt(sc);
                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Available Copies: ");
                    int copies = readInt(sc);
                    Book b = new Book(id, name, author, copies);
                    dao.insertBook(b);
                    break;
                case 2:
                    dao.displayBooks();
                    break;
                case 3:
                    System.out.print("Enter Member ID: ");
                    int sid = readInt(sc);
                    System.out.print("Enter Student Name: ");
                    String sname = sc.nextLine();
                    StudentMember student =
                            new StudentMember(sid, sname);
                    dao.registerMember(student);
                    student.displayMember();
                    break;
                case 4:
                    System.out.print("Enter Member ID: ");
                    int fid = readInt(sc);
                    System.out.print("Enter Faculty Name: ");
                    String fname = sc.nextLine();
                    FacultyMember faculty =
                            new FacultyMember(fid, fname);
                    dao.registerMember(faculty);
                    faculty.displayMember();
                    break;
                case 5:
                    System.out.print("Enter Book ID: ");
                    dao.searchBook(readInt(sc));
                    break;
                case 6:
                    System.out.print("Enter Book ID: ");
                    dao.issueBook(readInt(sc));
                    break;
                case 7:
                    System.out.print("Enter Book ID: ");
                    dao.returnBook(readInt(sc));
                    break;
                case 8:
                    dao.displayAvailableBooks();
                    break;
                case 9:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 9);
        sc.close();
    }

    private static int readInt(Scanner sc) {
        while (true) {
            try {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            } catch (Exception e) {
                sc.nextLine();
                System.out.print("Invalid input. Enter a number: ");
            }
        }
    }
}