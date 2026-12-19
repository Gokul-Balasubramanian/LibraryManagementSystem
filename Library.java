
public class Library {

	private Book[] books = new Book[100]; // stores no.of books
	private Member[] members = new Member[100]; // stores the no.of members
	private Member[] issuedToMembers = new Member[100]; // // Stores the actual member who borrowed each book

	private int count = 0; // Initial Stage book is 0
	private int memberCount = 0; // Initial Stage Member count is 0

	public void addBook(Book book) {

		if (count >= books.length) {
			System.out.println("Library capacity is full!");
			return;
		}

		if (findBook(book.getBookId()) != null) {
			System.out.println("Book ID already exists!");
			return;
		}

		books[count] = book;
		count++;

		System.out.println("Book added successfully!");
	}

	public Book findBook(int id) {

		for (int i = 0; i < count; i++) {

			if (books[i].getBookId() == id) {
				return books[i];
			}
		}

		return null;
	}

	public void displayAllBooks() {

		if (count == 0) {
			System.out.println("No books available!");
			return;
		}

		System.out.println("\n===== ALL BOOK DETAILS =====");

		for (int i = 0; i < count; i++) {
			books[i].displayBook();
		}
	}

	public void displayIssuedBooks() {

		boolean found = false;

		System.out.println("\n===== ISSUED BOOK DETAILS =====");

		for (int i = 0; i < count; i++) {

			if (!books[i].isAvailable()) {

				books[i].displayBook();

				System.out.println("Borrowed By : " + issuedToMembers[i].getMemberName());

				System.out.println("Member ID   : " + issuedToMembers[i].getRegId());

				System.out.println("--------------------------------");

				found = true;
			}
		}

		if (!found) {
			System.out.println("No books have been issued!");
		}
	}

	// Register Member
	public void registerMember(Member member) {

		if (memberCount >= members.length) {
			System.out.println("Member capacity is full!");
			return;
		}

		if (findMember(member.getRegId()) != null) {
			System.out.println("Member ID already exists!");
			return;
		}

		members[memberCount] = member;
		memberCount++;

		System.out.println("Member registered successfully!");
	}

	// Find Member
	public Member findMember(int id) {

		for (int i = 0; i < memberCount; i++) {

			if (members[i].getRegId() == id) {
				return members[i];
			}
		}

		return null;
	}

	// Issue Book
	public void issueBook(int bookId, int memberId) {

		Book book = findBook(bookId);
		Member member = findMember(memberId);

		if (book == null) {
			System.out.println("Book not found!");
			return;
		}

		if (member == null) {
			System.out.println("Member not found!");
			return;
		}

		if (!book.isAvailable()) {
			System.out.println("Book is already issued!");
			return;
		}

		for (int i = 0; i < count; i++) {

			if (books[i].getBookId() == bookId) {

				book.setAvailable(false);

				// Store Member Object
				issuedToMembers[i] = member;

				member.increaseCount();

				System.out.println("Book issued successfully!");
				System.out.println("Book Name : " + book.getBookName());
				System.out.println("Borrowed By : " + member.getMemberName());

				return;
			}
		}
	}

	// Return Book
	public void returnBook(int bookId, int memberId) {

		Book book = findBook(bookId);
		Member member = findMember(memberId);

		if (book == null) {
			System.out.println("Book not found!");
			return;
		}

		if (member == null) {
			System.out.println("Member not found!");
			return;
		}

		if (book.isAvailable()) {
			System.out.println("Book is not currently issued!");
			return;
		}

		for (int i = 0; i < count; i++) {

			if (books[i].getBookId() == bookId) {

				// Verify Actual Borrower
				if (issuedToMembers[i] != member) {

					System.out.println("This book was not borrowed by this member!");

					return;
				}

				book.setAvailable(true);

				// Clear Member Reference
				issuedToMembers[i] = null;

				member.decreaseCount();

				System.out.println("Book returned successfully!");
				System.out.println("Book Name : " + book.getBookName());
				System.out.println("Returned By : " + member.getMemberName());

				return;
			}
		}
	}
}
