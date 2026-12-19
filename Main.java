
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Library lib = new Library();
		int choice;
		do {
			System.out.println("\n================================");
			System.out.println("     LIBRARY MANAGEMENT SYSTEM");
			System.out.println("================================");
			System.out.println("1. Add Book");
			System.out.println("2. Display All Books");
			System.out.println("3. Register Member");
			System.out.println("4. Display Member Details");
			System.out.println("5. Issue Book");
			System.out.println("6. Return Book");
			System.out.println("7. Display Issued Books");
			System.out.println("8. Exit");
			System.out.print("\nEnter Your Choice: ");
			choice = sc.nextInt();
			switch (choice) {
			case 1: // Add Book

				System.out.print("Enter Book ID: ");
				int bookId = sc.nextInt();
				sc.nextLine(); // to catch the cursor arrow
				System.out.print("Enter Book Name: ");
				String bookName = sc.nextLine();
				System.out.print("Enter Author Name: ");
				String authorName = sc.nextLine();
				Book book = new Book(bookId, bookName, authorName); // created the object & value have been passed
				lib.addBook(book);
				break;

			case 2: // Display All Books

				lib.displayAllBooks();
				break;

			case 3: // Register Member

				System.out.print("Enter Registration ID: ");
				int regId = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter Member Name: ");
				String memberName = sc.nextLine();

				Member member = new Member(regId, memberName);

				lib.registerMember(member);
				break;

			case 4: // Display Member Details

				System.out.print("Enter Member ID: ");
				int searchId = sc.nextInt();

				Member m = lib.findMember(searchId);

				if (m != null) {
					m.displayMember();
				} else {
					System.out.println("Member not found!");
				}

				break;

			case 5: // Issue Book

				System.out.print("Enter Book ID: ");
				int issueId = sc.nextInt();

				System.out.print("Enter Member ID: ");
				int issueMemberId = sc.nextInt();

				lib.issueBook(issueId, issueMemberId);
				break;

			case 6: // Return Book

				System.out.print("Enter Book ID: ");
				int returnId = sc.nextInt();

				System.out.print("Enter Member ID: ");
				int returnMemberId = sc.nextInt();

				lib.returnBook(returnId, returnMemberId);
				break;

			case 7: // Display Issued Books

				lib.displayIssuedBooks();
				break;

			case 8: // Exit

				System.out.println("Thank You for Using Library Management System!");
				break;

			default:

				System.out.println("Invalid Choice! Try Again.");
			}

		} while (choice != 8);

		sc.close();
	}
}
