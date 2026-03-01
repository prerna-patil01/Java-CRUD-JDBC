import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc=new Scanner(System.in);
        BookDAO dao=new BookDAO();

        while(true){

            System.out.println("\n1.Insert 2.View 3.Delete 4.Exit");
            int ch=sc.nextInt();
            sc.nextLine();

            switch(ch){

                case 1:
                    System.out.print("Title: ");
                    String t=sc.nextLine();

                    System.out.print("Author: ");
                    String a=sc.nextLine();

                    System.out.print("Price: ");
                    double p=sc.nextDouble();

                    dao.insertBook(t,a,p);
                    break;

                case 2:
                    dao.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int id=sc.nextInt();

                    dao.deleteBook(id);
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}