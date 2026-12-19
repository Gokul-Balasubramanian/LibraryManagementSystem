
public class Member {

	private int regId;
	private String memberName;
	private int booksBorrowed;

	// Constructor
	public Member(int regId, String memberName) {
		this.regId = regId;
		this.memberName = memberName;
		this.booksBorrowed = 0;
	}

	// Getters
	public int getRegId() {
		return regId;
	}

	public String getMemberName() {
		return memberName;
	}

	public int getBooksBorrowed() {
		return booksBorrowed;
	}

	// Increase Borrowed Book Count
	public void increaseCount() {
		booksBorrowed++;
	}

	// Decrease Borrowed Book Count
	public void decreaseCount() {
		if (booksBorrowed > 0) {
			booksBorrowed--;
		}
	}

	// Display Member Details
	public void displayMember() {
		System.out.println("Registration ID : " + regId);
		System.out.println("Member Name     : " + memberName);
		System.out.println("Books Borrowed  : " + booksBorrowed);
		System.out.println("--------------------------------");
	}
}
